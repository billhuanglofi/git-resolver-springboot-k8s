# Git Resolver Spring Boot

Spring Boot 3 service that compares dependency trees between two Git repository versions and returns JSON for the frontend.

## Features
- POST `/api/dependencies/diff` accepts `{ "repo": "project-name", "versionA": "tag1", "versionB": "tag2" }` and returns merged dependency tree including only `resolver.include-group-prefix` (default `com.xxx.xxx`).
- Clones the repo from the configured `resolver.git-base-url` (https://alm-github.system.uk.xxx/pol/) using optional PAT in `GIT_TOKEN`.
- Runs `mvn dependency:tree` via Maven Invoker for both versions and merges the trees (versionA/versionB per node).
- Distroless runtime image plus k8s Deployment/Service; companion Job manifest for running dependency:tree in a non-distroless Maven image.

## Quickstart
1. Java 21 and Maven installed.
2. Set env vars (or edit `src/main/resources/application.yaml`):
   - `GIT_TOKEN` (optional, PAT for GitHub clone)
   - `resolver.include-group-prefix` if you need a different filter.
3. Build and run locally:
   ```bash
   mvn spring-boot:run
   ```
4. Call the API:
   ```bash
   curl -X POST http://localhost:8080/api/dependencies/diff \
     -H 'Content-Type: application/json' \
     -d '{"repo":"my-repo","versionA":"1.0.0","versionB":"1.1.0"}'
   ```

## Docker
```bash
docker build -t git-resolver:latest .
docker run -p 8080:8080 -e GIT_TOKEN=xxxx git-resolver:latest
```

## Kubernetes
- Deployment/Service: `k8s/deployment.yaml`, `k8s/service.yaml`
- Job template (non-distroless Maven runner): `k8s/job-maven-tree.yaml`

## Notes
- The service expects `mvn` to be available in the container (distroless image bundles only the built jar; dependency resolution happens during build). At runtime, the Maven Invoker uses the embedded Maven distribution. If you need a slimmer runtime, offload dependency:tree to the provided Job.
- For large repos, consider mounting a writable volume for `resolver.workdir` to avoid repeated clones.
- Health endpoints: `/actuator/health`.
