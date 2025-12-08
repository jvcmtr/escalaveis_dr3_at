# escalaveis_dr3_at
Assessment da disciplina de Microsserviços e DevOps com Spring Boot e Spring Cloud (DR3) do instituto Infnet
Produzido por João Ramos 2025.

## Rodando a Aplicação localmente
1. Rode o minikube
    ```
    minikube start
    ```
2. Crie os pods. Na raiz do projeto, aplique os seguintes comandos:
    ```
    kubectl apply -f db_service/mysql-config.yaml
    kubectl apply -f db_service/mysql.yaml
    kubectl apply -f issue_service/issue-service.yaml
    kubectl apply -f consumer_service/consumer-service.yaml
    kubectl apply -f api_gateway/api-gateway.yaml
    ```
3. Aguarde os pods serem inicializados
    ```
    kubectl get pods -w
    ```
4. Uma vez que todos os pods estiverem rodando, acesse a aplicação atravéz dos seguintes endpoints:
    - `POST` `/api/issue/issues`
    - `GET` `/api/issue/issues`
    - `GET` `/api/consumer/issue/issues/:id`