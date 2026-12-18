# AI Backend Engineering Study Notes: Index & Coverage Checklist

Welcome to your beginner-friendly study notes on AI backend engineering, tailored specifically for a final-year CS student with a strong Java and Spring Boot background.

## Table of Contents
1. [`01 Career Advice`](ai-backend-notes/01-career-advice.md)
2. [`02 Spring Boot AI Integration`](ai-backend-notes/02-spring-boot-ai-integration.md)
3. [`03 RAG Real-World Use Cases`](ai-backend-notes/03-rag-real-world-use-cases.md)
4. [`04 Vector Databases`](ai-backend-notes/04-vector-databases.md)
5. [`05 LangChain`](ai-backend-notes/05-langchain.md)
6. [`06 AI Agents`](ai-backend-notes/06-ai-agents.md)
7. [`07 Model Deployment`](ai-backend-notes/07-model-deployment.md)
8. [`08 Agentic AI and Gaps`](ai-backend-notes/08-agentic-ai-and-gaps.md)
9. [`09 Roadmap`](ai-backend-notes/09-roadmap.md)
10. [`99 Revision Cheatsheet`](ai-backend-notes/99-revision-cheatsheet.md)

---

## Coverage Checklist

| Topic / Checklist Item | Status | File Location |
| :--- | :---: | :--- |
| **01 Career Advice:** Why learn AI API integration in Spring Boot instead of deep AI right now | [x] | [`01-career-advice.md`](ai-backend-notes/01-career-advice.md:5) |
| **01 Career Advice:** What NOT to learn now (Blockchain, Web3, Rust, Go, deep learning research) and why | [x] | [`01-career-advice.md`](ai-backend-notes/01-career-advice.md:15) |
| **02 Spring Boot AI Integration:** Text generation (WebClient config bean, DTO records, AiService, controller, curl test, flow diagram, .block(), records, snake_case vs camelCase, API key in application.properties) | [x] | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:10) |
| **02 Spring Boot AI Integration:** Chatbot (stateless idea, ChatMessage entity, sessionId, repository, ChatService, controller, token-limit problem and fixes) | [x] | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:60) |
| **02 Spring Boot AI Integration:** Embeddings (what they are, request/response shape, DTOs, DocumentChunk entity with pgvector, EmbeddingService, findSimilar query using <-> operator) | [x] | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:110) |
| **02 Spring Boot AI Integration:** RAG (chunking TextChunker, IngestionService, RagService embed question, find top-K, build prompt, call model, "answer using ONLY the context" prompt trick, controllers, full pipeline flow) | [x] | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:170) |
| **03 RAG Real-World Use Cases:** All six use cases (internal knowledge bots, customer support, legal, codebase Q&A, research over PDFs, e-commerce search) and portfolio project idea | [x] | [`03-rag-real-world-use-cases.md`](ai-backend-notes/03-rag-real-world-use-cases.md:10) |
| **04 Vector Databases:** Why normal databases are not enough, similarity search, cosine similarity vs Euclidean distance, why brute force is slow, HNSW indexing | [x] | [`04-vector-databases.md`](ai-backend-notes/04-vector-databases.md:10) |
| **04 Vector Databases:** pgvector, Pinecone, Weaviate, Chroma, Milvus/Qdrant: when to use which, plus decision table | [x] | [`04-vector-databases.md`](ai-backend-notes/04-vector-databases.md:50) |
| **05 LangChain:** What LangChain is, PromptTemplate, LCEL pipe syntax, model object, StrOutputParser, first full chain | [x] | [`05-langchain.md`](ai-backend-notes/05-langchain.md:10) |
| **05 LangChain:** Retrievers (Chroma setup, add_texts, as_retriever with k, using retriever directly) | [x] | [`05-langchain.md`](ai-backend-notes/05-langchain.md:60) |
| **05 LangChain:** Full RAG chain (format_docs, RunnablePassthrough, dictionary line piece by piece) | [x] | [`05-langchain.md`](ai-backend-notes/05-langchain.md:100) |
| **05 LangChain:** Memory (manual chat history, InMemoryChatMessageHistory, session store, RunnableWithMessageHistory, why in-memory is temporary, trim_messages) | [x] | [`05-langchain.md`](ai-backend-notes/05-langchain.md:140) |
| **05 LangChain:** Agents (@tool, docstring importance, bind_tools, tool_calls, create_react_agent, step-by-step agent loop, RAG as hardcoded one-tool agent) | [x] | [`05-langchain.md`](ai-backend-notes/05-langchain.md:190) |
| **06 AI Agents:** Definition, ReAct loop (think, act, observe, repeat, answer) with weather + 10 degrees example, three things every agent needs, fixed chain vs agent table, rule of thumb on when to use agent | [x] | [`06-ai-agents.md`](ai-backend-notes/06-ai-agents.md:10) |
| **07 Model Deployment:** Path A (provider API, deploy app with Docker + Kubernetes) and Path B (host own model with Ollama, vLLM, Hugging Face), payment-gateway analogy, final architecture diagram | [x] | [`07-model-deployment.md`](ai-backend-notes/07-model-deployment.md:10) |
| **08 Agentic AI and Gaps:** What agentic AI means, multi-agent systems (planner, researcher, writer, reviewer), planning ahead, persistent state, human-in-the-loop, LangGraph, CrewAI, AutoGen | [x] | [`08-agentic-ai-and-gaps.md`](ai-backend-notes/08-agentic-ai-and-gaps.md:10) |
| **08 Agentic AI and Gaps:** Missing skills (fine-tuning LoRA/QLoRA, evaluation RAGAS/faithfulness, formal prompt engineering, LLM observability LangSmith, multi-agent systems) | [x] | [`08-agentic-ai-and-gaps.md`](ai-backend-notes/08-agentic-ai-and-gaps.md:50) |
| **09 Roadmap:** The 5 stages in order with "why", full skill-stack diagram (done vs next), learning order discussed (vector databases, LangChain, then PyTorch) | [x] | [`09-roadmap.md`](ai-backend-notes/09-roadmap.md:10) |
| **99 Revision Cheatsheet:** One-page table (concept, one-line meaning, where it is used) | [x] | [`99-revision-cheatsheet.md`](ai-backend-notes/99-revision-cheatsheet.md:10) |
