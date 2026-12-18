# 05 LangChain

## 1. What it is
A Python development framework that provides pre-built plumbing blocks (prompts, models, chains, retrievers, memory, agents) to connect Large Language Models to external data and tools without writing raw boilerplate HTTP code.

## 2. Analogy
LangChain is like a modular Lego kit for AI applications. Instead of forging your own plastic bricks (writing manual HTTP request builders and response parsers), LangChain gives you pre-made connectors, pipes, and blocks that snap together.

## 3. How it works, step by step
1. **Prompt Templates:** Define reusable prompts with variable placeholders.
2. **LCEL Pipe Syntax (`|`):** Connect components functionally (`prompt | model | parser`) where output flows directly into input.
3. **Retrievers & Vector Stores:** Automatically handle document embedding, vector database interactions, and similarity chunk retrieval.
4. **Memory & Agents:** Manage conversational turns and autonomous tool execution loops.

---

## 4. Core Code & Architecture Pieces (Exact from Chat)

### PromptTemplate, LCEL Pipe Syntax, & First Full Chain
```python
from langchain_core.prompts import PromptTemplate
from langchain_anthropic import ChatAnthropic
from langchain_core.output_parsers import StrOutputParser

template = PromptTemplate.from_template("Explain {topic} in one simple sentence.")
model = ChatAnthropic(model="model-name-here", api_key="your-key")
output_parser = StrOutputParser()

chain = template | model | output_parser

result = chain.invoke({"topic": "recursion"})
print(result)
```
*Explanation:* Uses [`PromptTemplate`](ai-backend-notes/05-langchain.md:15) to format input, passes it to the model [`ChatAnthropic`](ai-backend-notes/05-langchain.md:16), and extracts clean text via [`StrOutputParser`](ai-backend-notes/05-langchain.md:17) using Unix-like pipe (`|`) syntax.

### Retrievers & Chroma Setup
```python
from langchain_chroma import Chroma
from langchain_anthropic import ChatAnthropic
from langchain_core.embeddings import Embeddings

vectorstore = Chroma(
    collection_name="my_docs",
    embedding_function=embedding_model,   # converts text to vectors automatically
    persist_directory="./chroma_db"       # saves data to disk
)

vectorstore.add_texts([
    "Spring Boot is a Java framework for building backend applications.",
    "Vector databases store embeddings for similarity search.",
    "RAG combines retrieval with text generation."
])

retriever = vectorstore.as_retriever(search_kwargs={"k": 5})
results = retriever.invoke("What is Spring Boot?")
```
*Explanation:* Sets up a local [`Chroma`](ai-backend-notes/05-langchain.md:65) vector database, adds texts (auto-embedded), and creates a retriever fetching top-$k=5$ matching chunks.

### Full RAG Chain & Dictionary Line Explanation
```python
from langchain_core.prompts import PromptTemplate
from langchain_core.output_parsers import StrOutputParser
from langchain_core.runnables import RunnablePassthrough

template = PromptTemplate.from_template("""
Answer the question using ONLY the context below.
If the answer isn't in the context, say you don't know.

Context:
{context}

Question: {question}
""")

def format_docs(docs):
    return "\n\n".join(doc.page_content for doc in docs)

rag_chain = (
    {"context": retriever | format_docs, "question": RunnablePassthrough()}
    | template
    | model
    | output_parser
)

answer = rag_chain.invoke("What is Spring Boot?")
```
*Explanation of the dictionary line `{"context": retriever | format_docs, "question": RunnablePassthrough()}`:*
- **`{"context": ..., "question": ...}`:** Constructs a dictionary providing both placeholder values required by the [`PromptTemplate`](ai-backend-notes/05-langchain.md:15).
- **`retriever | format_docs`:** Retrieves document chunks and pipes them into [`format_docs`](ai-backend-notes/05-langchain.md:115) to join them into a single context string.
- **`RunnablePassthrough()`:** Passes the original question string straight through unchanged to the `{question}` slot.

### Memory: Chat History & RunnableWithMessageHistory
```python
from langchain_core.chat_history import InMemoryChatMessageHistory
from langchain_core.runnables.history import RunnableWithMessageHistory

store = {}  # sessionId -> history

def get_session_history(session_id):
    if session_id not in store:
        store[session_id] = InMemoryChatMessageHistory()
    return store[session_id]

chain_with_memory = RunnableWithMessageHistory(
    model,
    get_session_history
)

response = chain_with_memory.invoke(
    {"input": "My name is Gulshan"},
    config={"configurable": {"session_id": "session123"}}
)
```
*Explanation:* Manages multi-user chat sessions using [`InMemoryChatMessageHistory`](ai-backend-notes/05-langchain.md:145) mapped by `sessionId` and wraps the model with [`RunnableWithMessageHistory`](ai-backend-notes/05-langchain.md:150) to auto-track history.

### Agents: `@tool`, bind_tools, & create_react_agent
```python
from langchain_core.tools import tool

@tool
def get_weather(city: str) -> str:
    """Get the current weather for a given city."""
    return f"It is sunny in {city}"

tools = [get_weather]
model_with_tools = model.bind_tools(tools)
```
*Explanation:* Defines a Python function as an AI tool using the [`@tool`](ai-backend-notes/05-langchain.md:190) decorator (where the docstring guides the model's tool selection) and binds it to the model.

```python
from langgraph.prebuilt import create_react_agent

agent = create_react_agent(model, tools)
result = agent.invoke({"messages": [("user", "What's the weather in Delhi?")]})
```
*Explanation:* Creates a ReAct agent executor [`create_react_agent`](ai-backend-notes/05-langchain.md:200) that automatically executes the thought-action-observation loop.

---

## 5. Java/Spring Boot vs Python comparison
- **Spring Boot:** Requires explicit boilerplate (DTOs, repositories, service methods, explicit HTTP calls).
- **Python / LangChain:** Declarative, high-level abstractions (`|` pipes, pre-built retrievers, agent executors) that reduce boilerplate code drastically.

## 6. Common mistakes / things to remember
- **Mistake:** Confusing tool docstrings with human comments; AI models actively read docstrings to decide when and how to call tools.
- **Remember:** LCEL pipe syntax (`|`) relies on standard input/output compatibility between connected runnables.
- **In-Memory Store:** [`InMemoryChatMessageHistory`](ai-backend-notes/05-langchain.md:145) loses state on restart; production apps require database-backed chat history stores.

## 7. Quick recap
- LangChain simplifies AI development with reusable components and LCEL pipe (`|`) syntax.
- Retrievers and vector stores (like [`Chroma`](ai-backend-notes/05-langchain.md:65)) automate RAG chunk retrieval.
- Agents use decorated tools (`@tool`) and executors (`create_react_agent`) to dynamically choose actions.

## 8. Interview questions and short answers
1. **Q: What does the LCEL pipe operator (`|`) do in LangChain?**
   - A: It performs function composition, piping the output of the component on the left directly as input into the component on the right.
2. **Q: Why are docstrings important when defining tools with `@tool` in LangChain?**
   - A: Because the LLM reads the function docstring and type hints to understand what the tool does and when it should be selected during reasoning.
3. **Q: How does [`RunnableWithMessageHistory`](ai-backend-notes/05-langchain.md:150) manage conversation history?**
   - A: It automatically fetches past messages for a given session ID, appends them to the prompt context, invokes the model, and persists the new turn.
