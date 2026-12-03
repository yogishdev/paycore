
# PayCore

A distributed payment infrastructure platform built using Java 21, Spring Boot and Gradle.

## PayCore Edge

- **Swagger UI:** http://localhost:8081/paycore-edge/swagger-ui/index.html
- **Docker Image:** `ghcr.io/yogishdev/paycore-edge:latest`

### Environment Variables

| Environment Variable | Default Value |
|---|---|
| `SERVER_PORT` | `8081` |
| `SERVER_SERVLET_CONTEXTPATH` | `/paycore-edge` |
| `SPRING_APPLICATION_NAME` | `paycore-edge` |
| `SPRINGDOC_SWAGGERUI_ENABLED` | `true` |
| `SPRINGDOC_APIDOCS_ENABLED` | `true` |

### Docker Commands

```bash
# Pull image
docker pull ghcr.io/yogishdev/paycore-edge:latest

# Create and run container
docker run --name paycore-edge -p 8081:8081 ghcr.io/yogishdev/paycore-edge:latest

# Start existing container
docker start paycore-edge

# Stop container
docker stop paycore-edge

# View logs
docker logs -f paycore-edge
```
