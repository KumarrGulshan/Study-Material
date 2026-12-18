# 06 AI Agents

## 1. What it is
An AI system that operates with autonomy, dynamically deciding its own sequence of steps, tool calls, and actions based on user input rather than following a rigid, pre-determined execution pipeline.

## 2. Analogy
A fixed RAG chain is like a strict assembly line where every item passes through the exact same stations in order. An AI agent is like a smart assistant standing in a room full of tools, looking at incoming requests and deciding on the spot which tool to pick up next.

## 3. How it works, step by step (The ReAct Loop)
1. **THINK:** Analyze the user request and determine what information or action is needed.
2. **ACT:** Invoke a specific tool (API, database search, calculator).
3. **OBSERVE:** Inspect the output returned by the tool.
4. **REPEAT:** Loop through THINK $\rightarrow$ ACT $\rightarrow$ OBSERVE until sufficient information is gathered.
5. **ANSWER:** Formulate and return the final response to the user.

*Example (Weather + 10 Degrees):*
- **THINK:** *"I need to check the weather first."*
- **ACT:** Call [`get_weather("Delhi")`](ai-backend-notes/05-langchain.md:195).
- **OBSERVE:** Returns `"32°C"`.
- **THINK:** *"Now I need to add 10 to 32."*
- **ACT:** Call [`calculator(32 + 10)`](ai-backend-notes/06-ai-agents.md:15).
- **OBSERVE:** Returns `"42"`.
- **ANSWER:** `"The answer is 42°C."`

---

## 4. Architecture & Core Requirements

### The Three Things Every Agent Needs
1. **An LLM Brain:** Capable of reasoning and deciding whether a tool is needed and which one to pick.
2. **Tools:** Functions/APIs made available to the model with clear docstrings.
3. **An Execution Loop:** A runner [`create_react_agent`](ai-backend-notes/05-langchain.md:200) that feeds tool results back to the model iteratively.

### Fixed Chain vs. Agent Comparison
| Feature | Fixed Chain (e.g., RAG) | AI Agent |
| :--- | :--- | :--- |
| **Execution Steps** | Always static and identical | Decided dynamically per question |
| **Tools** | Usually single purpose (retriever) | Multiple tools, chosen on the fly |
| **Use Case** | `"Answer using my docs"` | `"Do whatever it takes to solve this problem"` |

### Rule of Thumb on When to Use an Agent
- Use a **fixed chain** when steps are predictable and invariant (cheaper, faster, more reliable).
- Use an **agent** only when tasks require dynamic, multi-step problem-solving where the exact path cannot be predicted in advance.

---

## 5. Java/Spring Boot vs Python comparison
- **Spring Boot:** Traditional backend flows are deterministic and fixed. Implementing agents in Java requires explicit state machines or orchestrators.
- **Python / LangGraph:** Native ecosystem (`create_react_agent` [`create_react_agent`](ai-backend-notes/05-langchain.md:200), [`LangGraph`](AI-Notes/Langchain-Langraph.md:30)) built specifically for cyclic agentic loops and state management.

## 6. Common mistakes / things to remember
- **Mistake:** Using agents for simple Q&A tasks where a standard RAG chain is faster and cheaper.
- **Remember:** Agents can enter infinite loops or pick wrong tools if prompts and tool descriptions are vague.
- **Cost & Latency:** Multi-step agent loops trigger multiple LLM API calls, increasing latency and cost.

## 7. Quick recap
- Agents operate autonomously using the ReAct (Reason, Act, Observe) loop.
- Every agent requires an LLM brain, tools with clear docstrings, and an execution loop.
- Use agents only when execution steps vary dynamically per question.

## 8. Interview questions and short answers
1. **Q: What does the ReAct framework stand for in AI agents?**
   - A: Reason and Act—describing the iterative loop where an agent reasons about a task, takes an action using a tool, observes the result, and repeats.
2. **Q: When should you avoid using an AI agent in favor of a traditional RAG chain?**
   - A: When the workflow steps are fixed and predictable (e.g., standard document Q&A), because fixed chains are faster, cheaper, and less prone to looping errors.
3. **Q: Why are clear function docstrings essential when giving tools to an agent?**
   - A: Because the LLM reads those docstrings to determine whether a tool is relevant to the user's prompt and how arguments should be formatted.
