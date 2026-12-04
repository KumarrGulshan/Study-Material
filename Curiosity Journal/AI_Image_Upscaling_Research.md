# AI Image Upscaling, Generative Restoration & Infrastructure Notes

Derived from and refactored from research in [`AI_Image_Upscaling_Research.md`](Software-solution/AI_Image_Upscaling_Research.md:1).

---

## 1. Executive Summary & Infrastructure Foundation

Building a 24/7 self-hosted or cloud-hybrid AI image processing and homelab pipeline requires harmonizing compute hardware, high-speed storage pools, secure edge firewalls, and deep learning tensor processing.

### Hardware Specifications & Workload Distribution
* **Processor:** [`Ryzen 7 5700G (8C/16T)`](Software-solution/AI_Image_Upscaling_Research.md:12) as primary virtualization and orchestration engine.
* **Memory:** [`64 GB DDR4 RAM`](Software-solution/AI_Image_Upscaling_Research.md:13) allocated for ZFS ARC, container runtimes, and local model caching.
* **Storage Pools:**
  * [`256 GB NVMe SSD`](Software-solution/AI_Image_Upscaling_Research.md:15) dedicated to host OS boot pool.
  * [`2x Samsung 990 Pro NVMe SSDs`](Software-solution/AI_Image_Upscaling_Research.md:16) in a mirrored fast pool for active databases, AI model weights, VM disks, and workspace caching.
* **Primary Services:** Nextcloud, Immich, SMB shares, Time Machine backups, Cloudflare Tunnel, and containerized workloads.

---

## 2. Storage Architecture: HDD vs. SSD Pools in [`TrueNAS`](Software-solution/AI_Image_Upscaling_Research.md:21)

When designing bulk data storage (expanding at ~35 GB/year from an initial 700 GB footprint on a 1 TB RAID 1 baseline):

### Comparative Analysis
* **Option 1: 2x 4 TB CMR NAS HDDs (WD Red Plus / Seagate IronWolf)**
  * *Pros:* High cost-per-terabyte ratio; durable for sequential reads/writes; economical for massive media archives.
  * *Cons:* Mechanical noise, higher active power draw, moving parts wear.
* **Option 2: 2x 2 TB or 4 TB SATA SSDs / Enterprise SSDs**
  * *Pros:* Silent, low idle power, high random IOPS.
  * *Cons:* Higher initial capital expenditure per terabyte; finite write endurance (TBW).
* **ZFS Mirroring:** Provides redundancy against drive failure, but mirroring is not a backup (accidental deletion or corruption replicates instantly).

---

## 3. Network Security & VPN: [`OPNsense`](Software-solution/AI_Image_Upscaling_Research.md:38) & [`WireGuard`](Software-solution/AI_Image_Upscaling_Research.md:38)

Accessing distributed AI nodes and secure storage remotely requires a high-performance firewall routing 1 Gbps encrypted traffic on bare-metal hardware.

### Hardware Selection & Firewall Benchmarking
* **Intel N100 / N150 (6W TDP):** Popular fanless firewall boxes. Theoretical benchmarks indicate 1 Gbps [`WireGuard`](Software-solution/AI_Image_Upscaling_Research.md:38) throughput is possible, but packet sizes and auxiliary firewall rules (IDS/IPS) can create bottlenecks.
* **Intel Core i3-N305:** Provides superior thermal and processing headroom for 1 Gbps encrypted VPN workloads without sacrificing energy efficiency.
* **NIC Selection:** Must integrate genuine [`Intel i226-V 2.5GbE`](Software-solution/AI_Image_Upscaling_Research.md:45) network interface controllers for native FreeBSD/[`OPNsense`](Software-solution/AI_Image_Upscaling_Research.md:38) driver stability.

---

## 4. Edge Protection: [`Cloudflare`](Software-solution/AI_Image_Upscaling_Research.md:49) Workers & Automated Bot Mitigation

Hosting web applications exposes infrastructure to credential stuffing, card testing, SQL injection, and PDP scraping floods.

### Automated Worker Architecture
1. **Cron Trigger:** A [`Cloudflare Worker`](Software-solution/AI_Image_Upscaling_Research.md:54) executes on a 5-minute schedule.
2. **GraphQL Analytics Query:** Pulls recent traffic telemetry [`GraphQL analytics API`](Software-solution/AI_Image_Upscaling_Research.md:56) to detect request spikes by ASN, User Agent, or query parameters.
3. **Rulesets API Enforcement:** Automatically updates catch-all block rules [`Rulesets API`](Software-solution/AI_Image_Upscaling_Research.md:57) without hitting custom rule limits.
4. **KV Expiry (TTL):** Stores blocked signatures in [`Cloudflare KV`](Software-solution/AI_Image_Upscaling_Research.md:58) with automated expiration to prevent permanent false-positive lockouts.

---

## 5. GPU Rendering & AI Upscaling: [`RTX 5070`](Software-solution/AI_Image_Upscaling_Research.md:62) & [`Real-ESRGAN`](Software-solution/AI_Image_Upscaling_Research.md:62)

### Gaming & Ray Tracing Benchmarks (`RTX 5070` + [`Ryzen 7 9800X3D`](Software-solution/AI_Image_Upscaling_Research.md:65))
* **Ray Tracing + DLSS Quality:** Highly performant at 1440p.
* **Path Tracing + DLSS Quality:** Demanding; 12 GB VRAM framebuffer serves as a strict boundary, making the 16 GB [`RTX 5070 Ti`](Software-solution/AI_Image_Upscaling_Research.md:67) a safer future-proof alternative.

### AI Upscaling Infrastructure: VPS vs. API vs. Local GPU
* **CPU-Only VPS (e.g., 2 vCPUs, 8 GB RAM):** Running tensor inference without GPU acceleration results in processing times of 55 seconds to 5+ minutes per image, creating severe bottlenecks for bulk workloads (e.g., 500 images/day).
* **Cloud API Alternative:** Commercial APIs (€0.01 – €0.03 per image) eliminate self-hosted CUDA dependency management and hardware bottlenecking at predictable operating costs.

---

## 6. Mathematical Foundations of Super-Resolution

Single Image Super-Resolution (SISR) reconstructs a high-resolution image $I^{HR}$ from a degraded low-resolution input $I^{LR}$:

$$I^{LR} = (I^{HR} \otimes k) \downarrow_s + n$$

Where $\otimes$ is the blur kernel, $\downarrow_s$ is downsampling factor $s$, and $n$ is noise.

### Evaluation Metrics Suite
* [`psnr()`](Software-solution/AI_Image_Upscaling_Research.md:85) — Peak Signal-to-Noise Ratio (Pixel Distortion).
* [`ssim()`](Software-solution/AI_Image_Upscaling_Research.md:86) — Structural Similarity Index.
* [`lpips()`](Software-solution/AI_Image_Upscaling_Research.md:87) — Learned Perceptual Image Patch Similarity.
* [`fid()`](Software-solution/AI_Image_Upscaling_Research.md:88) — Fréchet Inception Distance for distribution realism.
* [`dists()`](Software-solution/AI_Image_Upscaling_Research.md:89) — Deep Image Structure and Texture Similarity.
