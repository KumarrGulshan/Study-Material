# Dual-GPU Setup and Local AI Guide (Basic Notes & Deep Dive)

## Overview & Context
This document captures both the foundational fundamentals and advanced technical deep-dives regarding dual-GPU setups for local Large Language Models (LLMs), quantization, VRAM budgeting, and hardware considerations.

---

## Part 1: Basic Notes (Conversation Summary)

### Step 6: How AI Software Uses Two GPUs
There are three main approaches to using dual GPUs in a local AI setup:
1. **Run two separate AI models:** 
   * Assign different jobs to different GPUs. 
   * For example, use an RTX 5070 Ti (16GB VRAM) to generate LLM answers and an RTX 3060 (12GB VRAM) to calculate text embeddings for RAG applications. 
   * Each GPU handles an independent workload without needing to split the same model.
2. **Split one large AI model across both GPUs (Model Parallelism):** 
   * Model layers are distributed across two GPUs. 
   * The GPUs exchange intermediate data during processing. 
   * While useful for models exceeding single-GPU VRAM, slower secondary GPUs or runtime overhead can limit overall speed.
3. **Use only a single GPU (RTX 5070 Ti):** 
   * Load the model onto the primary GPU and let it handle the workload. 
   * Simplifies troubleshooting for learning tools like Ollama, `llama.cpp`, and image generation.

### Step 7: What AI Models Fit in 12GB, 16GB, and 24GB VRAM?
* **Parameters (B):** 7B = 7 billion parameters, 14B = 14 billion, 32B = 32 billion.
* **Quantization:** Storing model weights using fewer bits per value (e.g., FP16, 8-bit, 4-bit) drastically reduces memory requirements. A 7B model at 4-bit needs roughly 3.5GB for weights alone.
* **VRAM Tier Comparison:**
  * **12GB (RTX 3060):** Comfortable with 7B–8B models (quantized); tight fit for 14B; 30B+ requires heavy offloading.
  * **16GB (RTX 5070 Ti):** Balanced starting range for 7B–14B models; some 20B–24B quantized versions fit.
  * **24GB (RTX 3090):** Ample room for 30B–32B 4-bit models and larger configurations.
* **VRAM Allocation Beyond Weights:** Memory usage also includes:
  * **Model Weights:** The learned parameters.
  * **KV Cache:** Retained state for efficient token generation.
  * **Runtime Overhead:** Temporary buffers and inference operations.
  * **Context Window:** Longer prompts and conversations.

---

## Part 2: Technical Deep Dive & Advanced Architecture

### 1. Dual-GPU Execution Models & Topology
* **Asynchronous Multi-Service (Recommended for Learning/RAG):**
  * Isolated runtime instances assigned via environment variables (e.g., `CUDA_VISIBLE_DEVICES=0` and `CUDA_VISIBLE_DEVICES=1`).
  * Service A (LLM generation) runs entirely on GPU 0; Service B (Embeddings or Vector search) runs entirely on GPU 1.
  * Eliminates cross-GPU PCIe transfer latency entirely.
* **Model Layer Sharding (GGML / `llama.cpp` / Tensor Parallelism):**
  * Sequential transformer layers are partitioned across devices (`--split-mode layer`).
  * Activations are passed across the PCIe bus between layers during inference.
  * Asymmetric GPUs (e.g., RTX 5070 Ti with PCIe 5.0 / GDDR6X + RTX 3060 with PCIe 4.0 / GDDR6) create performance imbalances because generation speed is constrained by the slowest link and bus transfer bandwidth.

### 2. Hardware Bottlenecks & Motherboard Constraints
* **PCIe Lane Bandwidth & Chipset Routing:**
  * Consumer motherboards share CPU PCIe lanes between slots (e.g., x16/x0 dropping to x8/x8). 
  * Running sharded models across chipset-routed x4/x2 slots introduces severe latency during token generation.
* **Power Supply Unit (PSU) & Transients:**
  * High transient power spikes require independent power cables per GPU (no daisy-chaining) and a robust PSU to prevent Over-Current Protection (OCP) shutdowns.

### 3. Comprehensive VRAM Breakdown
* **Weights:** Static memory footprint determined by parameter count and quantization bit depth.
* **KV Cache:** Grows dynamically with context length and concurrent requests.
* **Runtime Buffers:** CUDA execution graphs and scratchpads.
