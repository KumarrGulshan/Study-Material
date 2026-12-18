# 99 Revision Cheatsheet

## Quick-Reference Summary Table

| Concept | One-Line Meaning | Where It Is Used / File Location |
| :--- | :--- | :--- |
| **Text Generation** | Send a prompt, receive generated text back via HTTP REST. | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:10) |
| **Chatbot Memory** | Store chat messages in DB and resend full transcript every time. | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:60) |
| **Embeddings** | Convert text into a list of numbers representing its semantic meaning. | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:110) |
| **RAG** | Retrieve relevant document chunks, inject into prompt, and generate grounded answers. | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:170) |
| **Vector Database** | Specialized database optimized for lightning-fast vector similarity search. | [`04-vector-databases.md`](ai-backend-notes/04-vector-databases.md:10) |
| **HNSW Indexing** | Multi-layer graph shortcut indexing enabling fast nearest-neighbor searches. | [`04-vector-databases.md`](ai-backend-notes/04-vector-databases.md:30) |
| **pgvector** | PostgreSQL extension adding vector column types and similarity operators (`<->`). | [`02-spring-boot-ai-integration.md`](ai-backend-notes/02-spring-boot-ai-integration.md:230) |
| **LangChain** | Python framework providing pre-built plumbing blocks for LLM applications. | [`05-langchain.md`](ai-backend-notes/05-langchain.md:10) |
| **LCEL Pipe Syntax (`\|`)** | Functional composition syntax piping output of one runnable into the next. | [`05-langchain.md`](ai-backend-notes/05-langchain.md:15) |
| **Retrievers** | LangChain wrappers fetching matching document chunks from vector stores. | [`05-langchain.md`](ai-backend-notes/05-langchain.md:60) |
| **RunnableWithMessageHistory**| Automates session chat history tracking and retrieval in LangChain. | [`05-langchain.md`](ai-backend-notes/05-langchain.md:150) |
| **AI Agents** | Autonomous systems that reason, choose tools, and execute ReAct loops. | [`06-ai-agents.md`](ai-backend-notes/06-ai-agents.md:10) |
| **ReAct Loop** | Think, Act, Observe, Repeat, and Answer loop executed by AI agents. | [`06-ai-agents.md`](ai-backend-notes/06-ai-agents.md:10) |
| **Model Deployment Path A** | Deploying your app via Docker & Kubernetes while calling managed APIs. | [`07-model-deployment.md`](ai-backend-notes/07-model-deployment.md:10) |
| **Model Deployment Path B** | Hosting open-source model weights locally using Ollama or vLLM. | [`07-model-deployment.md`](ai-backend-notes/07-model-deployment.md:15) |
| **Multi-Agent Systems** | Coordinating specialized agent roles (planner, researcher, writer, reviewer). | [`08-agentic-ai-and-gaps.md`](ai-backend-notes/08-agentic-ai-and-gaps.md:10) |
| **LoRA / QLoRA** | Lightweight parameter-efficient fine-tuning techniques for LLMs. | [`08-agentic-ai-and-gaps.md`](ai-backend-notes/08-agentic-ai-and-gaps.md:25) |
| **RAGAS** | Framework for evaluating RAG pipeline faithfulness and context relevance. | [`08-agentic-ai-and-gaps.md`](ai-backend-notes/08-agentic-ai-and-gaps.md:30) |
| **LangSmith** | Tool for LLM observability, latency tracking, and tool-call tracing. | [`08-agentic-ai-and-gaps.md`](ai-backend-notes/08-agentic-ai-and-gaps.md:35) |
| **LangGraph** | Orchestration framework for stateful, cyclic multi-agent workflows. | [`AI-Notes/Langchain-Langraph.md`](AI-Notes/Langchain-Langraph.md:30) |
