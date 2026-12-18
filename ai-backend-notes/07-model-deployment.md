# 07 Model Deployment

## 1. What it is
The process of making your AI backend application and underlying models accessible to users in production, distinguishing between wrapping provider APIs and hosting open-source models locally.

## 2. Analogy
Hosting your own model (Path B) is like setting up your own physical bank credit-card processing mainframe server. Using a provider API (Path A) is like integrating [`Razorpay`](ai-backend-notes/02-spring-boot-ai-integration.md:5)—someone else manages the heavy infrastructure while you just call their API.

## 3. How it works, step by step
1. **Choose Deployment Strategy:** Select Path A (Cloud Provider API) or Path B (Self-Hosted Model).
2. **Containerization:** Package your Spring Boot / Python backend code into a Docker container.
3. **Orchestration:** Deploy containers onto Kubernetes clusters for scaling, health checks, and load balancing.
4. **Endpoint Exposure:** Expose REST endpoints to clients and route AI requests accordingly.

---

## 4. Deployment Paths & Architecture

### Path A: Provider API (Recommended for 90% of Apps)
- **Concept:** You write the wrapper application (Spring Boot / Python), package it in Docker, and deploy it to Kubernetes. The actual AI model lives on OpenAI, Anthropic, or Cohere's servers.
- **Why Choose:** Zero GPU infrastructure management, predictable costs, high availability.

### Path B: Self-Hosted Model (Specialized Needs)
- **Concept:** Hosting open-source models (Llama, Mistral) on your own GPU infrastructure.
- **Tools:** [`Ollama`](ai-backend-notes/07-model-deployment.md:25) (easy local setup), [`vLLM`](ai-backend-notes/07-model-deployment.md:25) (high-performance production serving), or Hugging Face Inference Endpoints.
- **Why Choose:** Data privacy/compliance mandates, strict offline requirements, or extreme scale cost-efficiency.

### Final Architecture Diagram
```text
[Spring Boot / Python Backend App]
         │ (Docker Container on Kubernetes)
         ├──────────────────────────────────┐
         ▼                                  ▼
[AI Provider API (Path A)]        [pgvector / PostgreSQL]
(OpenAI / Anthropic)              (Vector Search & Chat History)
```

---

## 5. Java/Spring Boot vs Python comparison
- **Spring Boot / Kubernetes:** Your existing DevOps skills (Docker, Kubernetes, CI/CD) apply directly to deploying Path A backend applications.
- **Python / vLLM / Ollama:** Frequently used when self-hosting open-source model servers (Path B).

## 6. Common mistakes / things to remember
- **Mistake:** Assuming you need expensive GPUs to deploy an AI application when using Path A (Provider API).
- **Remember:** For Path A, your app is a standard stateless backend service; standard Docker + Kubernetes deployment is all you need.
- **Security:** Never expose AI provider API keys in client-side code; keep them strictly in server environment variables or property files.

## 7. Quick recap
- Path A deploys only your wrapper application via Docker and Kubernetes while calling managed provider APIs.
- Path B hosts open-source models locally using tools like [`Ollama`](ai-backend-notes/07-model-deployment.md:25) or [`vLLM`](ai-backend-notes/07-model-deployment.md:25).
- Standard backend deployment knowledge (Docker, Kubernetes) covers 90% of AI backend engineering needs.

## 8. Interview questions and short answers
1. **Q: What is the primary difference between Path A and Path B deployment models?**
   - A: Path A deploys only application code that calls third-party managed provider APIs, whereas Path B involves hosting and running model weight binaries on self-managed GPU infrastructure.
2. **Q: Do you need specialized AI infrastructure skills to deploy a Path A Spring Boot application?**
   - A: No. Path A applications are standard backend services deployed using conventional containerization and orchestration tools like Docker and Kubernetes.
3. **Q: When would an enterprise choose Path B (self-hosted models) over Path A?**
   - A: When bound by strict data privacy/regulatory compliance rules that forbid sending sensitive corporate data to external third-party API providers.
