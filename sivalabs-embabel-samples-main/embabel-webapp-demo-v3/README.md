# Embabel Webapp Demo V3

This is a Spring Boot web application demonstrating the Embabel Agent Framework version 0.3.0 with Gemini integration.

## Prerequisites

* JDK 21
* Maven 3.6+
* Gemini API Key

## Configuration

1. Set your Gemini API key as an environment variable:
   ```bash
   # Windows PowerShell
   $env:GEMINI_API_KEY="your-api-key-here"
   
   # Windows CMD
   set GEMINI_API_KEY=your-api-key-here
   
   # Linux/Mac
   export GEMINI_API_KEY=your-api-key-here
   ```

2. Or update `application.yml` to use your API key directly (not recommended for production).

## Running the Application

```shell
$ cd embabel-webapp-demo-v3
$ mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

The application provides 4 REST endpoints for testing different agent invocation patterns:

- `POST /api/chat-1` - Simple agent invocation
- `POST /api/chat-2` - Agent invocation with pre-processing
- `POST /api/chat-3` - Agent invocation with verbose logging
- `POST /api/chat-4` - Direct agent process management

## Example Request

```json
{
  "request": "Give me the details of the movie Pulp Fiction"
}
```

## Differences from embabel-webapp-demo

This version (v3) is compatible with embabel-agent 0.3.0 and uses:
- Spring AI's native Gemini support (`spring-ai-google-genai-spring-boot-starter`)
- Automatic LLM registration from Spring AI ChatClient beans
- No need for custom `OpenAiCompatibleModelFactory` configuration

