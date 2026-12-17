# Amazon Route 53 Master Notes

---

## 1. The Story: The Internet Post Office
Imagine your friend lives in another city. Instead of giving them a complex GPS coordinate or IP address like `13.48.125.100`, you simply send a letter to `www.syncforge.com`. 
- **Route 53** = The postal system/address book that translates human-readable domain names into machine-readable IP addresses.
- *Fun Fact*: Named after Port 53, which DNS services use.

---

## 2. Core Concepts
- **Domain Name**: Your website's human address (e.g., `syncforge.com`).
- **Hosted Zone**: A container file holding all DNS records for your domain.
- **DNS Records**:
  - **A Record**: Maps domain to an IPv4 address (`syncforge.com` → `13.48.125.100`).
  - **AAAA Record**: Maps domain to an IPv6 address.
  - **CNAME**: Maps one domain name to another domain name (`www.syncforge.com` → `syncforge.com`).
  - **Alias Record**: AWS-specific record that points directly to AWS resources like Application Load Balancers or S3 buckets without needing a static IP.
  - **MX Record**: Routes email traffic for the domain.
  - **TXT Record**: Stores verification and security records (SPF, Google Search Console).
- **TTL (Time To Live)**: How long clients cache DNS query results before asking Route 53 again.

---

## 3. Advanced Routing Policies
Route 53 can route traffic intelligently:
- **Simple Routing**: One domain points to one server.
- **Weighted Routing**: Split traffic across servers by percentage (e.g., 80% to v1, 20% to v2).
- **Latency Routing**: Route users to the AWS Region with the lowest latency.
- **Failover Routing**: Automatically redirect traffic to a backup server if the primary health check fails.
- **Geolocation Routing**: Route users based on their geographic country/continent.
