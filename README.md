# city-bus-auth-token-retriever

A resilient Spring Boot service that automates JWT token retrieval
from [citybus.tha.kz](https://citybus.tha.kz).

The site is unstable and requires complex auth flows — this tool handles
retries, session management, and auth mechanics automatically.

> ⚠️ For educational and personal use only.

## Getting Started

**Prerequisites:** JDK 17+, Maven

```bash
git clone https://github.com/<your-username>/city-bus-auth-token-retriever.git
cd city-bus-auth-token-retriever
mvn spring-boot:run
```

## Why It Exists

CityBus has no public API. Its web interface is unreliable and involves
multi-step auth flows that break easily. This service handles that complexity
so the token is always available when you need it.

## Features

- Automated JWT extraction from a multi-step auth flow
- Retry logic for unstable responses
- Session state management

## License

MIT
