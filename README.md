# Bajaj Finserv OA — BFH Webhook SQL Solver
Author: Shivani Vinod  
Reg No: 22BAI1053

## What this repo contains
- Source code: Spring Boot app that:
  - on startup calls the generateWebhook endpoint
  - receives webhook URL and accessToken
  - prepares final SQL solution and posts it to the webhook with Authorization header
- `bfh-solver.jar` — runnable jar (public artifact for download)
- `solution.sql` — final SQL query submitted
- `solution.sql` result expected: highest non-1st-of-month salary and associated employee info

## How to run locally
Prereqs: Java 17, Maven, Git

### From source
1. Build:
   ```cmd
   mvn clean package -DskipTests
