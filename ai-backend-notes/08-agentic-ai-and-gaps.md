# 08 Agentic AI and Skill Gaps

## 1. What it is
Agentic AI represents autonomous systems that plan, coordinate multiple agents, maintain persistent state, and execute long-running tasks. It also encompasses the advanced engineering skills required to transition from basic API wrappers to professional AI systems.

## 2. Analogy
A single basic AI agent is like a solo employee working alone on a task. Multi-agent systems are like a coordinated corporate department—a manager planning, a researcher gathering data, a writer drafting content, and a reviewer checking quality.

## 3. How it works, step by step
1. **Task Decomposition:** A planner agent breaks complex goals into step-by-step subtasks.
2. **Specialized Roles:** Dedicated agents execute research, generation, or code review.
3. **State Management & Checkpoints:** [`LangGraph`](AI-Notes/Langchain-Langraph.md:30) maintains workflow state and human-in-the-loop approval gates before critical actions.
4. **Iterative Refinement:** Agents critique and refine outputs until completion criteria are met.

---

## 4. Key Concepts & Frameworks
- **Multi-Agent Systems:** Specialized roles (Planner, Researcher, Writer, Reviewer) collaborating via frameworks like [`LangGraph`](AI-Notes/Langchain-Langraph.md:30), [`CrewAI`](ai-backend-notes/08-agentic-ai-and-gaps.md:15), or [`AutoGen`](ai-backend-notes/08-agentic-ai-and-gaps.md:15).
- **Persistent State:** Tracking workflow progress across asynchronous runs and handling failures gracefully.
- **Human-in-the-Loop:** Pausing agent execution for human approval before taking irreversible actions (e.g., executing code or sending emails).

---

## 5. Professional Skill Gaps (What separates juniors from AI engineers)

1. **Fine-Tuning:**
   - Adapting models using lightweight techniques (**LoRA** / **QLOやら/QLoRA**) via Hugging Face `transformers` and `peft` libraries without needing massive cluster GPUs.
2. **Evaluation:**
   - Systematically measuring RAG quality using frameworks like **RAGAS** (evaluating faithfulness, answer relevance, and context recall).
3. **Formal Prompt Engineering:**
   - Moving beyond intuition to structured techniques: few-shot learning, chain-of-thought, and reliable structured JSON outputs.
4. **LLM Observability & Production:**
   - Tracking latency, cost per token, and tool traces using tools like [`LangSmith`](AI-Notes/Langchain-Langraph.md:23), alongside managing rate limits and retries.
5. **Multi-Agent Orchestration:**
   - Designing cyclical agent graphs with shared state using [`LangGraph`](AI-Notes/Langchain-Langraph.md:30).

---

## 6. Java/Spring Boot vs Python comparison
- **Spring Boot / Enterprise:** Focuses on transaction safety, relational data persistence, and security ([`RBAC`](AI-Notes/Langchain-Langraph.md:49)).
- **Python / LangGraph:** Dominates advanced agentic workflow orchestration, evaluation, and fine-tuning pipelines.

## 7. Common mistakes / things to remember
- **Mistake:** Assuming a single LLM prompt can solve complex multi-step enterprise workflows without agentic decomposition.
- **Remember:** Always incorporate human-in-the-loop checkpoints before agents execute sensitive or irreversible actions.
- **Observability:** Never deploy LLM applications to production without tracking latency, cost, and failure rates.

## 8. Quick recap
- Agentic AI uses multi-agent coordination, advanced planning, and persistent state.
- Frameworks like [`LangGraph`](AI-Notes/Langchain-Langraph.md:30) and [`CrewAI`](ai-backend-notes/08-agentic-ai-and-gaps.md:15) orchestrate role-based agent teams.
- Professional gaps include fine-tuning (LoRA), RAG evaluation (RAGAS), prompt engineering, and LLM observability ([`LangSmith`](AI-Notes/Langchain-Langraph.md:23)).

## 9. Interview questions and short answers
1. **Q: What is the advantage of a multi-agent system over a single generalist AI agent?**
   - A: Multi-agent systems divide complex problems among specialized roles (planner, researcher, writer, reviewer), resulting in higher accuracy and cleaner separation of concerns.
2. **Q: What does RAGAS measure in RAG evaluation?**
   - A: RAGAS evaluates RAG pipeline quality across metrics like faithfulness (whether the answer is grounded in retrieved context) and context recall.
3. **Q: Why is LoRA (Low-Rank Adaptation) important for fine-tuning LLMs?**
   - A: LoRA freezes the original model weights and trains only a small set of adapter parameters, drastically reducing GPU memory requirements and training costs.
