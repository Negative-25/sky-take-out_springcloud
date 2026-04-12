# sky-take-out_springcloud

Spring Cloud version of the Sky Take Out project.

## What is included

- Public-safe development configuration templates
- Hardened admin image upload endpoint with size, suffix, MIME, and image-content validation
- Git ignore rules for logs, local secrets, and certificate files

## Quick start

1. Configure `Nacos`, `MySQL`, `Redis`, `RabbitMQ`, and optional `Seata`.
2. Fill the required environment variables used by each `application-dev.yml`.
3. Start the services you need for local development.

Detailed setup and upload instructions are in [docs/upload-security-guide.md](docs/upload-security-guide.md).
