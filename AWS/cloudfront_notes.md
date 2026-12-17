# AWS CloudFront Notes

## The Story
Imagine you live in India and your friend lives in Germany. You upload a 500 MB video to your EC2 server in Stockholm. Every time someone in India watches the video, the request travels thousands of kilometers from India through the internet to Sweden and back. This is slow.

Now imagine AWS opens thousands of small warehouses around the world (Edge Locations) in Mumbai, Singapore, London, Tokyo, and New York. Instead of going to Sweden every time, users go to the nearest Edge Location. CloudFront manages all these warehouses.

## What is CloudFront?
Amazon CloudFront is AWS's Content Delivery Network (CDN). A CDN is a network of servers distributed around the world that cache copies of your content closer to users.

* **Goal:** Deliver content with lower latency and higher speed.
* **Latency:** The time it takes for data to travel from the server to the user.
  * Without CloudFront (Sweden): ~250 ms
  * With CloudFront (Mumbai Edge): ~30 ms

## Origin
CloudFront doesn't store the original data permanently. The original source is called the **Origin**.
* Origins can be: EC2, S3, Load Balancer, API Gateway, Custom server.

## Edge Locations & Caching
Edge Locations are AWS servers located globally that cache content.
* **Cache Hit:** File already exists in the edge cache. Returned immediately. Very fast.
* **Cache Miss:** File doesn't exist in cache. Edge fetches it from origin, stores a copy, and returns it.
* **TTL (Time To Live):** How long CloudFront keeps a file cached before checking the origin again.
* **Cache Invalidation:** Removes cached content before TTL expires (e.g., when updating `logo.png`).

## Useful AWS CLI Commands for CloudFront

Create a cache invalidation for updated files:
```bash
aws cloudfront create-invalidation --distribution-id E1234567890ABC --paths "/images/logo.png"
```

List all CloudFront distributions:
```bash
aws cloudfront list-distributions
```

Describe a specific distribution:
```bash
aws cloudfront get-distribution --id E1234567890ABC
```

## Static vs Dynamic Content
* **Static Content:** Images, CSS, JavaScript, fonts, videos, PDFs, HTML (works best with CloudFront).
* **Dynamic Content:** Login, shopping cart, bank balance, orders (backend-generated; cacheable only if configured carefully).

## Browser Cache vs CloudFront Cache
* **Browser Cache:** Stored on the user's computer (only helps that specific user).
* **CloudFront Cache:** Stored at AWS Edge Locations (helps every nearby user).

## Common Architecture Combinations
* **CloudFront with S3:** Perfect for React, Angular, Vue, portfolios, static websites.
* **CloudFront with EC2 / ALB:** Frequently requested assets are cached, reducing origin server load.
* **CloudFront with Route 53:** Users visit clean domains (e.g., [`www.syncforge.com`](AWS/cloudfront_notes.md)) resolved by Route 53 to CloudFront.

## Complete Architecture
```
                    User
                      │
                      ▼
                 Route 53
                      │
                      ▼
                 CloudFront
                      │
          ┌───────────┴───────────┐
          ▼                       ▼
      S3 Bucket           Application Load Balancer
                                  │
                                  ▼
                              EC2 Instances
                                  │
                                  ▼
                                 RDS
```

## Revision Table
| Concept | Meaning |
| :--- | :--- |
| **CloudFront** | AWS Content Delivery Network (CDN) |
| **CDN** | Global network that delivers content closer to users |
| **Origin** | Original source of content (S3, EC2, ALB, etc.) |
| **Edge Location** | AWS server that caches content near users |
| **Cache Hit** | Content served directly from the edge cache |
| **Cache Miss** | Edge fetches content from the origin |
| **TTL** | How long content stays in the edge cache |
| **Cache Invalidation** | Removes cached content before TTL expires |

## One Sentence Summary
CloudFront is a global delivery network that stores temporary copies of your website's content at AWS Edge Locations, so users receive data from the nearest location instead of always contacting the original server, resulting in faster load times and lower load on your origin.
