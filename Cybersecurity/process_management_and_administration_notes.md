# Comprehensive Process Management, Security Monitoring, and Administration Notes

This document provides a thorough, structured, and easy-to-read reference covering operating system process management, security threat detection (EDR/XDR), command-line process utilities, advanced text processing (`grep`, `cut`, [`awk`](Cybersecurity/process_management_and_administration_notes.md:1), [`sed`](Cybersecurity/process_management_and_administration_notes.md:1)), and [`bash`](Cybersecurity/process_management_and_administration_notes.md:1) scripting fundamentals.

---

## 1. The Big Picture of Processes

* **Definition**: A process is a program currently loaded and executing in system memory.
* **OS Components**: The operating system allocates a unique Process ID ([`PID`]), dedicated memory space, and execution state.
* **States**: Processes cycle through states such as running, sleeping, or stopped.
* **Scheduler**: The kernel scheduler determines CPU allocation and execution prioritization.

---

## 2. Viewing Processes

Different operating systems provide native tools for monitoring running workloads:

* **Linux**: [`ps`], [`top`], and [`htop`].
* **Windows**: Task Manager and Process Explorer.

---

## 3. Process Status Flags (`ps`)

The [`ps`] command displays process status. Different flag combinations yield different views:

* **[`ps aux`]**:
  * [`a`]: Show processes for all users.
  * [`u`]: Display user-oriented format (owner, CPU%, memory%).
  * [`x`]: Include processes without a controlling terminal (background daemons).
* **[`ps -ef`]**: Displays full-format listing including Parent Process IDs ([`PPID`]).
* **Custom Columns ([`ps -o`])**: Example: [`ps -o pid,ppid,cmd`] extracts specific metrics.

---

## 4. Process Trees & Ancestry

Every process originates from a parent process. 

* **[`PID`] vs [`PPID`]**: [`PID`]identifies the current process ("who am I"), while [`PPID`] identifies its creator ("who made me").
* **Ancestry Chain**: Tracing [`PPID`] upwards always leads to [`PID 1`] (`init` or `systemd`), the granddaddy of all processes.
* **Tree Visualization**: [`ps -ef --forest`]or [`pstree`]renders processes hierarchically like a family tree.

---

## 5. Interactive Live Viewers (`top` & `htop`)

* **[`top`]**:
  * Old-school real-time terminal viewer refreshing every few seconds.
  * Displays CPU usage, memory consumption, load average, and process lists.
  * Hotkeys: [`k`] (kill process), [`M`] (sort by memory), [`q`] (quit).
* **[`htop`]**:
  * Enhanced version of [`top`]featuring color coding, per-core CPU bars, and mouse scrolling.
  * [`F5`]toggles tree view; [`F9`] terminates processes directly without manual PID typing.
  * Installation required on locked-down or minimal servers (unlike built-in [`top`]).

---

## 6. Controlling Processes with Signals

The [`kill`] command sends control signals to processes (named misleadingly, as signals manage rather than always terminate).

* **Common Signals**:
  * **Signal 15 ([`SIGTERM`])**: Default polite request to wrap up and exit cleanly.
  * **Signal 9 ([`SIGKILL`])**: Hard stop executed immediately by the kernel without cleanup; cannot be ignored.
  * **Signal 2 ([`SIGINT`])**: Interrupt signal triggered by [`Ctrl+C`].
* **Commands**:
  * [`kill 1234`] (polite termination)
  * [`kill -9 1234`](forced termination)
  * [`pkill firefox`]/ [`killall`] (terminate processes by name).
* **Best Practice**: Try [`SIGTERM`] first; resort to [`SIGKILL`] only when unresponsive.

---

## 7. Job Control (Background & Foreground Execution)

* **Ampersand ([`&`])**: Appending [`&`] to a command (e.g., [`nc -lvnp 4444 &`]) runs it in the background, freeing the terminal and returning a job number.
* **Control Gestures**:
  * [`Ctrl+Z`]: Freezes/stops the currently running foreground program (note: `Ctrl+J` inserts a newline).
  * [`bg`]: Resumes a stopped job in the background.
  * [`fg`]: Brings a background job back to the foreground (e.g., [`fg %1`]).
  * [`jobs`]: Lists active background jobs.
* **Persistence**: Background jobs terminate when the terminal closes unless kept alive with [`nohup`] or [`disown`].

---

## 8. Text Filtering with Pipes

* **Pipe ([`|`])**: Directs the output of the left-hand command into the input of the right-hand command.
* **Example**: [`ps aux | grep netcat`] filters process lists.
* **Cleaner Alternative**: [`pgrep netcat`]avoids displaying the running [`grep`]process itself.

---

## 9. Advanced Text Manipulation

Linux handles logs, configurations, and process tables as text streams. Key utilities include:

1. **[`grep`]**: Filters lines matching patterns.
2. **[`cut`]**: Extracts specific columns (e.g., [`cut -d' ' -f1`]).
3. **[`awk`]**: Pattern scanning and column-based extraction treating text like a table.
   * Example (Extract PID column): [`ps aux | awk '{print $2}'`]
   * Example (Custom delimiter for `/etc/passwd`): [`awk -F: '{print $1}' /etc/passwd`]
   * Conditional filtering: [`awk '$3 > 1000'`]
4. **[`sed`]**: Stream editor for on-the-fly search and replace without modifying source files directly.
   * Example: [`sed 's/error/ERROR/g' log.txt`]
   * Deleting lines: [`sed '/debug/d'`]
   * In-place editing: [`sed -i`]
5. **Chaining**: [`ps aux | grep python | awk '{print $2}'`] paired with [`sort`] and [`uniq`].

---

## 10. Bash Scripting Fundamentals

* **Structure**: A script is a plain text file containing shell commands.
* **Shebang**: The first line specifies the interpreter: `#!/bin/bash`.
* **Execution Permissions**: Make executable using [`chmod +x how.sh`]and run via [`./how.sh`].
* **Variables**: Assigned without spaces (`name=Gulshan`) and referenced with a dollar sign (`echo $name`).
* **User Input**: Captured using [`read`](e.g., `read -p 'Your name: ' name`).

---

## 11. Security Perspective: Hacker Techniques & Defender Tools

* **Attacker Tactics**:
  * **Process Injection**: Malware hides within legitimate system processes (e.g., `svchost.exe`).
  * **Living off the Land & Masquerading**: Renaming malicious binaries to match system files.
  * **Suspicious Parent-Child Relationships**: Red flags such as a document editor (`winword.exe`) spawning a command shell (`powershell.exe`).
* **Defenders ([`EDR`] / [`XDR`])**:
  * **[`EDR`](Endpoint Detection and Response)**: Kernel-level monitoring agents tracking process creation, memory modification, and network calls across endpoints.
  * **[`XDR`](Extended Detection and Response)**: Broader threat intelligence correlating endpoint, email, network, and cloud telemetry.

---

## 12. Administrator Logging & Auditing

* **Windows**: Event logs such as Event ID 4688 (Process Creation).
* **Linux**: [`auditd`]daemon for security auditing and tracking system calls.
