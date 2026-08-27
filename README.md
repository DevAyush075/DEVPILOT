# DevPilot

DevPilot is a full-stack application that combines a modern Next.js frontend with a Spring Boot backend and PostgreSQL database. The project is designed to support AI-assisted developer workflows with a clean dashboard experience and backend services powered by Spring AI and OpenAI.

## Tech Stack

- Frontend: Next.js 16, React 19, TypeScript, Tailwind CSS
- Backend: Java 17, Spring Boot 4, Spring Security, Spring Data JPA
- AI: Spring AI with OpenAI integration
- Database: PostgreSQL with pgvector extension
- Infrastructure: Docker Compose

## Project Structure

```text
DEVPILOT/
├── backend/
│   └── backend/
│       ├── src/
│       ├── pom.xml
│       └── mvnw
├── client/
│   ├── app/
│   ├── components/
│   ├── lib/
│   ├── package.json
│   └── ...
├── docker/
│   └── postgres/
├── docker-compose.yml
├── README.md
└── .gitignore
```

## Features

- Modern Next.js frontend with app router and component-based UI
- Spring Boot REST API layer
- PostgreSQL persistence with JPA
- pgvector-enabled Postgres setup for AI/vector workloads
- OpenAI integration through Spring AI
- Dockerized database startup for local development

## Prerequisites

Before you begin, make sure you have:

- Node.js 20+ and npm
- Java 17+
- Maven or the included Maven wrapper in the backend
- Docker and Docker Compose
- An OpenAI API key

## Environment Setup

Set your OpenAI API key in your shell before starting the backend:

```bash
export OPENAI_API_KEY="your_api_key_here"
```

On Windows PowerShell:

```powershell
$env:OPENAI_API_KEY="your_api_key_here"
```

## Running the Database

Start the PostgreSQL container:

```bash
docker compose up -d
```

This will create the `devpilot` database and initialize the required PostgreSQL extensions.

## Running the Backend

From the backend directory:

```bash
cd backend/backend
./mvnw spring-boot:run
```

The backend uses the following default datasource configuration:

- URL: `jdbc:postgresql://localhost:5432/devpilot`
- Username: `postgres`
- Password: `postgres`

## Running the Frontend

From the client directory:

```bash
cd client
npm install
npm run dev
```

Then open:

```text
http://localhost:3000
```

## Useful Commands

### Frontend

```bash
cd client
npm run dev
npm run build
npm run lint
```

### Backend

```bash
cd backend/backend
./mvnw clean install
./mvnw test
./mvnw spring-boot:run
```

## Notes

- The backend expects the database to be running before startup.
- The frontend and backend are configured for local development and can be run independently.
- The project is structured so it can be hosted on GitHub and extended with additional AI services or app features.

## License

This project does not currently include a license file. If you plan to publish it publicly on GitHub, consider adding a license such as MIT or Apache 2.0.
