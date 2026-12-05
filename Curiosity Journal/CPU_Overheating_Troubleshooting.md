# CPU Overheating Troubleshooting & Hardware Diagnostic Notes

## 1. Problem Overview & Symptoms
- **Initial Behavior**: PC was working fine for the first 4 months, but after getting it running recently, severe overheating occurs immediately.
- **Temperature Progression**:
  - **82°C**: Reached immediately at BIOS startup (highly concerning).
  - **108°C**: Climbed within roughly 2 minutes under no significant load.
  - **Thermal Shutdown**: PC automatically shuts down to prevent permanent silicon damage.
- **Key Insight**: Rapid temperature spikes upon boot strongly point to a physical heat dissipation/cooling failure rather than software load.

---

## 2. Temperature Reference Guide
- **30°C – 50°C**: Typical idle temperature range (varies by CPU, ambient room temperature, and cooling configuration).
- **82°C**: Abnormal and alarming even before entering the operating system.
- **108°C**: Dangerous condition exceeding maximum safe operating limits for standard processors; triggers hardware thermal protection shutdown.

---

## 3. Potential Root Causes of Rapid Overheating
1. **Improper Cooler Mounting**:
   - The heatsink/cooler has shifted, become loose, or makes uneven contact with the CPU integrated heat spreader (IHS).
2. **Thermal Paste & Protective Film Issues**:
   - **Thermal Paste**: Fills microscopic surface imperfections between the CPU and cooler. Too little, old/dried paste, or poor application prevents heat transfer.
   - **Protective Plastic Film**: Leaving the thin transparent plastic peel on the base of a new CPU cooler blocks heat transfer entirely, causing extreme temperatures even if fans spin.
3. **Cooling Fan / Pump Failure**:
   - Fan is disconnected, blocked, faulty, or plugged into the wrong motherboard header instead of [`CPU_FAN`](Curiosity Journal/CPU_Overheating_Troubleshooting.md).
   - For AIO liquid coolers, the internal water pump may have failed, or coolant circulation may be blocked.
4. **Physical Shifts / Environmental Factors**:
   - Even though the PC worked initially 4 months ago, transport, movement, or settling during storage could have unseated the cooler mounting brackets.

---

## 4. Recommended Step-by-Step Action Plan
1. **Immediate Safety Step**:
   - Power down the PC completely, flip the PSU switch, unplug the power cable, and allow the system to cool down. Avoid repeated BIOS testing at 108°C.
2. **Inspect Fan & Header Connection**:
   - Open the side panel and verify the CPU cooler fan cable is securely plugged into the [`CPU_FAN`](Curiosity Journal/CPU_Overheating_Troubleshooting.md) header on the motherboard. Ensure blades are unobstructed.
3. **Check Cooler Mounting Integrity**:
   - Inspect the mounting mechanism for looseness or uneven pressure.
4. **Inspect Thermal Paste & Protective Film**:
   - If mounting is suspect, remove the cooler, clean old paste with isopropyl alcohol, check for forgotten plastic peel on the contact plate, reapply fresh thermal paste, and remount evenly.
5. **Diagnostic Hardware Assessment**:
   - Determine specific components:
     - CPU model (e.g., Ryzen 5 7600, Core i5-14600K).
     - Cooler type (Air cooler vs. AIO liquid cooler vs. stock cooler).
     - Fan status during operation (spinning vs. stationary).
     - PC history over the last 4 months (stationary, moved/transported, component changes, stored unused).
