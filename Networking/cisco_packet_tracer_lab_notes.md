# Cisco Packet Tracer Lab: Two-Network Setup with Email Server - Clean Notes

## 1. Memory Basics (CPU vs GPU)
   - CPU RAM (DDR4/DDR5) for fast, small lookups
   - GPU VRAM (GDDR6) for high bandwidth on large data
   - PC: Separate memory pools, data copied
   - Xbox: Unified GDDR6 memory pool, split by allocation

## 2. Proxy Server
   - Definition: Sits between clients and outside network
   - Flow: PC -> Proxy -> Outside Network -> Proxy -> PC
   - Uses: Filtering, caching, logging
   - Lab Layout: 4 PCs, 2 Switches, 1 Router, 2 Servers (each switch with 2 PCs and 1 server, switches connect to router)

## 3. Key Networking Terms
   - IP address: Device identity
   - Subnet mask: Splits address into network/host parts
   - Default gateway: Router address for other networks
   - Network address: First address in block, not assignable
   - Broadcast address: Last address in block, not assignable

## 4. Subnetting
   - Example Mask: 255.255.255.240 (11110000 binary in last octet)
   - Host bits: 4
   - Total addresses per block: 2^4 = 16
   - Usable hosts: 2^4 - 2 = 14
   - Gateway uses one, 13 remain for devices
   - Example: 192.168.30.4 with mask 255.255.255.240
     - Block: 192.168.30.0 - 192.168.30.15
     - Network address: .0
     - Broadcast address: .15
     - Usable hosts: .1 - .14
   - Gateway must be in the same block as the device
   - Arithmetic: 255 - 240 = 15 (block's top number), so 16 addresses counting zero.

## 5. Finding the Network Address
   - Method: Bitwise AND of IP and mask
   - Example: IP 192.168.30.4 (00000100), Mask 255.255.255.240 (11110000) -> AND = 00000000 (0)
   - Result: 192.168.30.0

## 6. Classful Addressing
   - Class A: 1-126, default mask 255.0.0.0
   - Class B: 128-191, default mask 255.255.0.0
   - Class C: 192-223, default mask 255.255.255.0
   - 192.168.x.x is Class C; subnetting creates smaller blocks.

## 7. Final Lab Topology and Addressing
   - PC0: IP 192.168.1.2, GW 192.168.1.1
   - PC1: IP 192.168.1.3, GW 192.168.1.1 (Correction: previously 192.168.2.2 with mismatching GW)
   - Switch: Cisco 2960-24TT (Connects PCs to router)
   - Router Gig0/0/0: 192.168.1.1, Mask 255.255.255.0
   - Router Gig0/0/1: 192.168.3.1, Mask 255.255.255.0
   - Server: IP 192.168.3.2, GW 192.168.3.1, Mask 255.255.255.0
   - Rule: PCs on one switch share one network; second network needs own router port/link.

## 8. Verification Done
   - PC0 pings PC1 (192.168.1.3): Reply received
   - PC0 pings server (192.168.3.2): Reply received
   - Server pings both PCs: Replies received
   - Conclusion: Routing works end-to-end.

## 9. Email Server Setup
   - Protocols: SMTP (send), POP3/IMAP (retrieve)
   - Flow: PC0 (SMTP) -> Server -> PC1 Mailbox (POP3)
   - Server Config (Services > Email):
     1. Turn on SMTP and POP3
     2. Set domain name (e.g., mail.com)
     3. Add users (e.g., user1, user2) with passwords
   - PC Config (Email app):
     1. Email address: username@domain (e.g., user1@mail.com)
     2. Incoming/Outgoing Server: Server IP (e.g., 192.168.3.2)
     3. Login: Username and password (not full address)

## 10. Troubleshooting: "Connection reset from server"
    - Meaning: PC reached server, but mail service refused connection.
    - Fixes (in order):
      1. Use server IP (not domain) in server fields (DNS not set up).
      2. Ensure email address domain matches server's domain exactly.
      3. Toggle SMTP/POP3, re-set domain, delete/re-add users on server.
      4. Re-enter mail settings on each PC.
    - Also check router ports (no shutdown) and mask matches.

## 11. Extra Ideas to Explore Next
    - Add DNS service for domain resolution.
    - Test cross-network access with access lists between server groups.