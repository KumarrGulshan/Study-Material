# 02 Spring Boot AI Integration

## 1. What it is
Integrating AI capabilities (Text Generation, Chatbots, Embeddings, and RAG) into a Spring Boot application by making HTTP REST calls to AI providers, exactly like integrating any third-party API.

## 2. Analogy
Calling an AI API is like calling a payment gateway API (like [`Razorpay`](ai-backend-notes/02-spring-boot-ai-integration.md:5)) or SMS service (like [`Twilio`](ai-backend-notes/02-spring-boot-ai-integration.md:5)). You do not need to know how the provider processes transactions internally; you send an HTTP request with JSON and handle the JSON response.

## 3. How it works, step by step
1. **Configuration:** Define a [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20) bean [`aiWebClient()`](ai-backend-notes/02-spring-boot-ai-integration.md:25) injected with base URL and API key headers from [`application.properties`](ai-backend-notes/02-spring-boot-ai-integration.md:35).
2. **DTO Modeling:** Create immutable Java [`record`](ai-backend-notes/02-spring-boot-ai-integration.md:50) classes matching incoming and outgoing JSON payloads.
3. **Service Layer:** Build requests, execute HTTP POST calls via [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20), unmarshal JSON responses, and extract text payloads.
4. **Controller Layer:** Expose standard REST endpoints [`@RestController`](ai-backend-notes/02-spring-boot-ai-integration.md:120) for clients to invoke generation, chat, ingestion, and RAG queries.

---

## 4. Code Pieces (Exact from Chat)

### Text Generation: WebClient Config Bean
```java
@Configuration
public class AiConfig {

    @Value("${ai.api.key}")
    private String apiKey;

    @Value("${ai.api.url}")
    private String baseUrl;

    @Bean
    public WebClient aiWebClient() {
        return WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("x-api-key", apiKey)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
}
```
*Explanation:* Configures a reusable Spring bean for [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20) that automatically attaches API keys and base URLs to every request.

### Text Generation: DTO Records
```java
public record AiRequest(
        String model,
        List<Message> messages,
        int max_tokens
) {}

public record Message(
        String role,
        String content
) {}

public record AiResponse(
        List<ContentBlock> content
) {}

public record ContentBlock(
        String type,
        String text
) {}
```
*Explanation:* Immutable data carrier records modeling the exact JSON request and response structure expected by the AI provider.

### Text Generation: AiService
```java
@Service
public class AiService {

    private final WebClient aiWebClient;

    public AiService(WebClient aiWebClient) {
        this.aiWebClient = aiWebClient;
    }

    public String generateText(String userPrompt) {

        AiRequest request = new AiRequest(
                "model-name-here",
                List.of(new Message("user", userPrompt)),
                1000
        );

        AiResponse response = aiWebClient.post()
                .bodyValue(request)
                .retrieve()
                .bodyToMono(AiResponse.class)
                .block();

        return response.content().get(0).text();
    }
}
```
*Explanation:* Service class that wraps the request payload, invokes the AI API via [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20), and extracts the generated text response using [`block()`](ai-backend-notes/02-spring-boot-ai-integration.md:95).

### Text Generation: Controller & Curl Test
```java
@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/generate")
    public ResponseEntity<String> generate(@RequestBody PromptRequest request) {
        String reply = aiService.generateText(request.prompt());
        return ResponseEntity.ok(reply);
    }
}

public record PromptRequest(String prompt) {}
```
*Explanation:* Exposes a REST POST endpoint [`@PostMapping`](ai-backend-notes/02-spring-boot-ai-integration.md:125) that receives user prompts and returns the generated AI response.

**Curl Test:**
```bash
curl -X POST http://localhost:8080/api/ai/generate \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Explain recursion in one line"}'
```

**Full Flow Diagram:**
```text
Client (curl/Postman/frontend)
      ↓ POST /api/ai/generate
AiController  → parses PromptRequest
      ↓
AiService     → builds AiRequest, calls WebClient
      ↓
WebClient     → sends HTTP request to AI provider (with API key header)
      ↓
AI Provider   → returns JSON
      ↓
AiService     → parses into AiResponse, extracts text
      ↓
Controller    → returns plain text back to client
```

---

### Chatbot: ChatMessage Entity & Repository
```java
@Entity
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionId;   // groups messages into one conversation
    private String role;        // "user" or "assistant"

    @Column(length = 5000)
    private String content;

    private LocalDateTime createdAt;

    // constructors, getters, setters
}
```
*Explanation:* JPA entity [`@Entity`](ai-backend-notes/02-spring-boot-ai-integration.md:150) storing chat transcripts in the database, grouped by [`sessionId`](ai-backend-notes/02-spring-boot-ai-integration.md:155).

```java
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findBySessionIdOrderByCreatedAtAsc(String sessionId);
}
```
*Explanation:* Spring Data JPA repository method to fetch conversation history ordered chronologically.

### Chatbot: ChatService & Controller
```java
@Service
public class ChatService {

    private final WebClient aiWebClient;
    private final ChatMessageRepository repository;

    public ChatService(WebClient aiWebClient, ChatMessageRepository repository) {
        this.aiWebClient = aiWebClient;
        this.repository = repository;
    }

    public String chat(String sessionId, String userMessage) {

        // 1. Save the user's new message
        saveMessage(sessionId, "user", userMessage);

        // 2. Pull the FULL history for this session, oldest first
        List<ChatMessage> history = repository.findBySessionIdOrderByCreatedAtAsc(sessionId);

        // 3. Convert DB rows into the Message record the AI API expects
        List<Message> messages = history.stream()
                .map(m -> new Message(m.getRole(), m.getContent()))
                .toList();

        // 4. Send the ENTIRE history, not just the new message
        AiRequest request = new AiRequest("model-name-here", messages, 1000);

        AiResponse response = aiWebClient.post()
                .bodyValue(request)
                .retrieve()
                .bodyToMono(AiResponse.class)
                .block();

        String aiReply = response.content().get(0).text();

        // 5. Save the AI's reply too, so it's part of history next time
        saveMessage(sessionId, "assistant", aiReply);

        return aiReply;
    }

    private void saveMessage(String sessionId, String role, String content) {
        ChatMessage msg = new ChatMessage();
        msg.setSessionId(sessionId);
        msg.setRole(role);
        msg.setContent(content);
        msg.setCreatedAt(LocalDateTime.now());
        repository.save(msg);
    }
}
```
*Explanation:* Handles chatbot memory by persisting user messages and AI replies, then re-sending the complete transcript on every request.

```java
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ResponseEntity<String> chat(@RequestBody ChatRequest request) {
        String reply = chatService.chat(request.sessionId(), request.message());
        return ResponseEntity.ok(reply);
    }
}

public record ChatRequest(String sessionId, String message) {}
```
*Explanation:* Exposes the chat endpoint accepting a [`sessionId`](ai-backend-notes/02-spring-boot-ai-integration.md:200) and user message.

---

### Embeddings: DTOs & DocumentChunk Entity
```java
public record EmbeddingRequest(
        String model,
        String input
) {}

public record EmbeddingResponse(
        List<Double> embedding
) {}
```
*Explanation:* Request and response DTO records for the embeddings API endpoint.

```java
@Entity
public class DocumentChunk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2000)
    private String content;       // the actual text chunk

    @Column(columnDefinition = "vector(1536)")   // needs pgvector extension
    private float[] embedding;    // the numbers representing its meaning

    // constructors, getters, setters
}
```
*Explanation:* Entity storing text chunks alongside vector embedding arrays [`vector(1536)`](ai-backend-notes/02-spring-boot-ai-integration.md:230) compatible with Postgres [`pgvector`](ai-backend-notes/02-spring-boot-ai-integration.md:230).

### Embeddings: EmbeddingService & Repository Query
```java
@Service
public class EmbeddingService {

    private final WebClient aiWebClient;
    private final DocumentChunkRepository repository;

    public EmbeddingService(WebClient aiWebClient, DocumentChunkRepository repository) {
        this.aiWebClient = aiWebClient;
        this.repository = repository;
    }

    public void storeChunk(String text) {

        EmbeddingRequest request = new EmbeddingRequest("embedding-model-name", text);

        EmbeddingResponse response = aiWebClient.post()
                .uri("/embeddings")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(EmbeddingResponse.class)
                .block();

        float[] vector = toFloatArray(response.embedding());

        DocumentChunk chunk = new DocumentChunk();
        chunk.setContent(text);
        chunk.setEmbedding(vector);
        repository.save(chunk);
    }

    private float[] toFloatArray(List<Double> list) {
        float[] arr = new float[list.size()];
        for (int i = 0; i < list.size(); i++) arr[i] = list.get(i).floatValue();
        return arr;
    }
}
```
*Explanation:* Generates vector embeddings via API call and persists them to the database.

```java
public interface DocumentChunkRepository extends JpaRepository<DocumentChunk, Long> {

    @Query(value = """
        SELECT * FROM document_chunk
        ORDER BY embedding <-> CAST(:queryVector AS vector)
        LIMIT :topK
        """, nativeQuery = true)
    List<DocumentChunk> findSimilar(String queryVector, int topK);
}
```
*Explanation:* Native SQL query leveraging Postgres [`pgvector`](ai-backend-notes/02-spring-boot-ai-integration.md:230) distance operator [`<->`](ai-backend-notes/02-spring-boot-ai-integration.md:275) to perform fast semantic similarity search.

---

### RAG: TextChunker, IngestionService, RagService, & Controllers
```java
public class TextChunker {

    public static List<String> chunk(String fullText, int chunkSize) {
        List<String> chunks = new ArrayList<>();
        String[] words = fullText.split("\\s+");

        StringBuilder current = new StringBuilder();
        int wordCount = 0;

        for (String word : words) {
            current.append(word).append(" ");
            wordCount++;

            if (wordCount >= chunkSize) {
                chunks.add(current.toString().trim());
                current = new StringBuilder();
                wordCount = 0;
            }
        }

        if (!current.isEmpty()) {
            chunks.add(current.toString().trim());
        }

        return chunks;
    }
}
```
*Explanation:* Splits large documents into smaller word-count chunks for precise embedding and search.

```java
@Service
public class IngestionService {

    private final EmbeddingService embeddingService;

    public IngestionService(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    public void ingestDocument(String fullText) {
        List<String> chunks = TextChunker.chunk(fullText, 200); // ~200 words per chunk

        for (String chunk : chunks) {
            embeddingService.storeChunk(chunk);
        }
    }
}
```
*Explanation:* Ingests documents by chunking them and storing their vector embeddings.

```java
@Service
public class RagService {

    private final WebClient aiWebClient;
    private final DocumentChunkRepository chunkRepository;

    public RagService(WebClient aiWebClient, DocumentChunkRepository chunkRepository) {
        this.aiWebClient = aiWebClient;
        this.chunkRepository = chunkRepository;
    }

    public String answer(String question) {

        // 1. Embed the user's question
        EmbeddingRequest embedRequest = new EmbeddingRequest("embedding-model-name", question);

        EmbeddingResponse embedResponse = aiWebClient.post()
                .uri("/embeddings")
                .bodyValue(embedRequest)
                .retrieve()
                .bodyToMono(EmbeddingResponse.class)
                .block();

        String queryVector = embedResponse.embedding().toString();

        // 2. Find the most relevant stored chunks
        List<DocumentChunk> relevantChunks = chunkRepository.findSimilar(queryVector, 5);

        // 3. Build context text from those chunks
        String context = relevantChunks.stream()
                .map(DocumentChunk::getContent)
                .collect(Collectors.joining("\n\n"));

        // 4. Build prompt with context + question (Strict Grounding Trick)
        String prompt = """
                Answer the question using ONLY the context below.
                If the answer isn't in the context, say you don't know.

                Context:
                %s

                Question: %s
                """.formatted(context, question);

        // 5. Call text generation
        AiRequest aiRequest = new AiRequest(
                "model-name-here",
                List.of(new Message("user", prompt)),
                1000
        );

        AiResponse aiResponse = aiWebClient.post()
                .bodyValue(aiRequest)
                .retrieve()
                .bodyToMono(AiResponse.class)
                .block();

        return aiResponse.content().get(0).text();
    }
}
```
*Explanation:* Core RAG service: embeds user questions, retrieves top similar chunks via [`pgvector`](ai-backend-notes/02-spring-boot-ai-integration.md:230), injects them into a grounded prompt template, and generates the final answer.

```java
@RestController
@RequestMapping("/api/rag")
public class RagController {

    private final IngestionService ingestionService;
    private final RagService ragService;

    public RagController(IngestionService ingestionService, RagService ragService) {
        this.ingestionService = ingestionService;
        this.ragService = ragService;
    }

    @PostMapping("/ingest")
    public ResponseEntity<String> ingest(@RequestBody IngestRequest request) {
        ingestionService.ingestDocument(request.text());
        return ResponseEntity.ok("Document ingested");
    }

    @PostMapping("/ask")
    public ResponseEntity<String> ask(@RequestBody AskRequest request) {
        return ResponseEntity.ok(ragService.answer(request.question()));
    }
}

public record IngestRequest(String text) {}
public record AskRequest(String question) {}
```
*Explanation:* Controllers exposing document ingestion [`/api/rag/ingest`](ai-backend-notes/02-spring-boot-ai-integration.md:380) and RAG querying [`/api/rag/ask`](ai-backend-notes/02-spring-boot-ai-integration.md:385).

---

## 5. Java/Spring Boot vs Python comparison
- **Spring Boot:** Uses strongly-typed [`record`](ai-backend-notes/02-spring-boot-ai-integration.md:50) classes, JPA repositories, constructor dependency injection, and [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20) with synchronous blocking [`block()`](ai-backend-notes/02-spring-boot-ai-integration.md:95).
- **Python:** Uses dynamic typing, libraries like LangChain or direct HTTP clients, and native async/await execution without boilerplate entity classes.

## 6. Common mistakes / things to remember
- **Stateless Chatbot:** Remember that AI models have no memory. You must fetch and resend the complete conversation transcript on every request.
- **Token Limits:** Long chat histories exceed model context windows; keep window size managed or trim older turns.
- **Why [`block()`]:** [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20) is reactive (returns [`Mono`](ai-backend-notes/02-spring-boot-ai-integration.md:95)). Using [`block()`](ai-backend-notes/02-spring-boot-ai-integration.md:95) waits synchronously for the response, bridging reactive HTTP calls into traditional blocking Spring MVC controllers.

## 7. Quick recap
- Text generation calls a REST API via [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20) using immutable DTO [`record`](ai-backend-notes/02-spring-boot-ai-integration.md:50) classes.
- Chatbots achieve memory by storing messages in a database and resending the full history array every time.
- RAG combines embeddings stored in Postgres via [`pgvector`](ai-backend-notes/02-spring-boot-ai-integration.md:230) similarity search (`<->`) with text generation prompts to ground answers in private documents.

## 8. Interview questions and short answers
1. **Q: How does a stateless AI model remember previous turns in a chatbot application?**
   - A: It doesn't. The backend application stores the conversation transcript in a database and resends the entire history on every new user message.
2. **Q: Why is [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20) used with [`block()`](ai-backend-notes/02-spring-boot-ai-integration.md:95) in Spring Boot AI services?**
   - A: [`WebClient`](ai-backend-notes/02-spring-boot-ai-integration.md:20) is Spring's modern non-blocking HTTP client. Calling [`block()`](ai-backend-notes/02-spring-boot-ai-integration.md:95) waits for the asynchronous response to complete, allowing synchronous controllers to work seamlessly.
3. **Q: What is the purpose of the prompt trick: "Answer using ONLY the context"?**
   - A: It prevents the model from hallucinating by restricting its knowledge source exclusively to the retrieved document chunks.
4. **Q: How does [`pgvector`](ai-backend-notes/02-spring-boot-ai-integration.md:230) perform similarity search in PostgreSQL?**
   - A: It adds a vector column type and specialized distance operators like [`<->`](ai-backend-notes/02-spring-boot-ai-integration.md:275) (Euclidean/cosine distance) to execute nearest-neighbor searches directly in SQL.
