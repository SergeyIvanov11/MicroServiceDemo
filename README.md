Сделать монорепозиторий с 2 бизнес-сервисами и 3 инфра-сервисами:
1) spring-cloud-config вытягивает конфиги из гит-отдельного репозитория и отдает их сервисам
2) spring-cloud-consul служит как service discovery для остальных сервисов
3) spring-cloud-gateway как входная точка для внешних пользователей
4) employees-api предоставляет ручку /api/v1/employees?name= для поиска по сотрудникам модель employee
- id
- name
- workstationId
5) workstations-api предоставляет ручку /api/v1/workstation/{id} для выдачи рабочего места
- id
- address
- type (macos/win)
все данные можно хранить in-memory

Подключить гредл плагин который сделает имейдж из сервисов в конце билда
Сделать docker compose с этим имейджом и имейджом постгреса, сделать так чтобы они работали в одной сети
Сделать k8s deployment с этим образом и запустить его в minikube

Поднять ELK в docker-compose, настроить чтобы логи бизнес-сервисов шли в logstash -> elastic
и их можно было посмотреть в kibana
Поднять prometheus + grafana, настроить в prometheus чтобы скрейпил метрики из бизнес-сервисов.
Загрузить в графана дашборд https://grafana.com/grafana/dashboards/17175-spring-boot-observability/
и сделать так чтобы там появились реальные данные
Заиспользовать open-telemetry или через javaagent или через библиотеку
и сделать так чтобы в логи попадали traceid/spanid


Команды для запуска (для себя):
minikube start --driver=docker --container-runtime=docker

kubectl get nodes
kubectl get ns

./gradlew :services:employees-api:bootJar
./gradlew :services:workstations-api:bootJar
./gradlew :infra:gateway:bootJar
./gradlew :infra:consul:bootJar
./gradlew :infra:config-server:bootJar

docker build -t microservicedemo/employees-api:latest services/employees-api
docker build -t microservicedemo/workstations-api:latest services/workstations-api
docker build -t microservicedemo/gateway:latest infra/gateway
docker build -t microservicedemo/consul:latest infra/consul
docker build -t microservicedemo/config-server:latest infra/config-server

[//]: # (kubectl rollout restart deployment workstations-api -n micro)

[//]: # (kubectl rollout restart deployment employees-api -n micro)

[//]: # (kubectl rollout restart deployment gateway -n micro)

[//]: # (kubectl rollout restart deployment consul -n micro)

[//]: # (kubectl rollout restart deployment config-server -n micro)

kubectl delete pod -l app=workstations-api -n micro

minikube docker-env | Invoke-Expression

kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/monitoring/namespace.yaml

kubectl apply -R -f k8s/
kubectl apply -R -f k8s/monitoring/

kubectl get deployments -n micro
kubectl get pods -n monitoring

kubectl get svc -n micro
kubectl port-forward svc/workstations-api 8081:8080 -n micro

kubectl port-forward svc/gateway 8081:8080 -n micro
curl http://localhost:8081/workstations-api/api/v1/workstations/1
curl http://localhost:8081/actuator/gateway/routes

kubectl port-forward deployment/gateway 9090:8080 -n micro
curl http://localhost:9090/workstations-api/api/v1/workstations/1

kubectl delete namespace micro
kubectl delete namespace monitoring

kubectl port-forward svc/prometheus 9090:9090 -n monitoring
kubectl port-forward svc/grafana 3000:3000 -n monitoring

kubectl get pods -n micro
kubectl logs <pod-name> -n micro
kubectl get svc -n micro

docker compose -f elk/docker-compose.yml up -d
http://localhost:9200
http://localhost:5601
kubectl logs deployment/workstations-api -n micro

kubectl logs service/gateway -n micro
kubectl logs service/consul -n micro

docker logs logstash
