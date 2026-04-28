# Docker on Red Hat Developer

## Axon Server
```
docker run -d --name axonserver -p 8024:8024 -p 8124:8124 axoniq/axonserver
```
For  Mac M1/M2/M3 (Apple Silicon)
```
docker rm -f axonserver
docker run -d --name axonserver \
  --platform linux/x86_64 \
  -p 8024:8024 -p 8124:8124 \
  -e AXONIQ_AXONSERVER_STANDALONE=true \
  axoniq/axonserver
```
## Post
```
curl -X POST http://localhost:8080/accounts -H "Content-Type: application/json" -d '{"balance": 1000}'
```
## Build
```
docker build -t spring-boot-axon .
```
## Run
```
docker run -p 8080:8080 spring-boot-axon
```
## Tag and push to Docker Hub
```
docker tag spring-boot-axon chriswongatcuhk/spring-boot-axon
docker push chriswongatcuhk/spring-boot-axon
```
## The Fix: Multi-Platform Build
```
docker build --platform linux/amd64 -t chriswongatcuhk/spring-boot-axon .
docker push chriswongatcuhk/spring-boot-axon
```

## Logs
Logs 標籤頁也就不會再消失了
```
oc get ksvc
oc patch ksvc spring-boot-axon --type merge -p '{"spec":{"template":{"metadata":{"annotations":{"autoscaling.knative.dev/minScale":"1"}}}}}'
```