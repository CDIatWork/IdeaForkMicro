# IdeaForkMicro

IdeaFork split into independent services (user, idea, history, notification and config service, plus a JSF UI) — example application of the book [[CDI@Work]:AI](https://cdiatwork.github.io/cdiatwork_ai/), illustrating CDI and Apache DeltaSpike concepts through concrete use cases.

Read the book online: [English](https://cdiatwork.github.io/cdiatwork_ai/book_en.html) · [German](https://cdiatwork.github.io/cdiatwork_ai/book.html)

> **Important:** This application is intentionally simplified and is not intended to represent a reference design of a typical CDI application.
> Aspects such as security, error handling and operations are only covered as far as the respective concept requires.
> The code should therefore not be used 1:1 in production. Use at your own risk.

## Known simplifications

- The JWT secret is part of the build configuration (`pom.xml`) and is shared by all backend services.
- The backend services must not be reachable from outside — only the UI is meant to be public.
- Not every endpoint checks that the requested data belongs to the caller.
- Hazelcast (used for the service discovery) runs with its default configuration.
