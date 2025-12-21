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