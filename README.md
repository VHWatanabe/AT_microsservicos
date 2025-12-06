# 🎬 AT – Microsserviços: Recomendações de Filmes

Projeto desenvolvido para a disciplina de Arquitetura de Microsserviços, utilizando:
- **Spring Boot (WebFlux)**
- **MongoDB**
- **Docker**
- **Kubernetes**
- **Minikube**

A aplicação é composta por três partes:

- **MongoDB**: Armazena os filmes
- **Provider Service**: Expõe os filmes do banco
- **Consumer Service**: Requisita ao Provider e fornece recomendações via API

---

## 📘 Organização do Repositório
- Estrutura padronizada por serviço
- Contém Dockerfile de cada serviço
- Contém todos os manifests Kubernetes
- Facilita deploy, reprodução, avaliação e escalabilidade

---

## 🚀 Como Rodar o Projeto

### 1️⃣ Iniciar o Minikube e usar Docker interno
```sh
minikube start
```

### 2️⃣ Configurar Docker do Minikube
```sh
eval $(minikube docker-env)
```

### 3️⃣ Criar as imagens Docker
```sh
cd provider-service
docker build -t filmes-provider-service:1.0 .
cd ..

cd consumer-service
docker build -t filmes-consumer-service:1.0 .
cd ..
```

### 4️⃣ Aplicar os manifests do Kubernetes
```sh
cd k8s

kubectl apply -f mongo-deployment.yaml
kubectl apply -f mongo-service.yaml

kubectl apply -f provider-deployment.yaml
kubectl apply -f provider-service.yaml

kubectl apply -f consumer-deployment.yaml
kubectl apply -f consumer-service.yaml
```

### 5️⃣ Validar pods e serviços
```sh
kubectl get pods
kubectl get services
```

### 6️⃣ Obter o IP do Minikube
```sh
minikube ip
```

### 7️⃣ Expor o Consumer Service
```sh
minikube tunnel
```
---

## 📡 Endpoints Disponíveis

A aplicação expõe endpoints no **Provider Service** e no **Consumer Service**.

### 📌 Provider Service (dados dos filmes)

Base URL: http://<IP_EXTERNO>:8081

- GET /movies (Retorna todos os filmes cadastrados)
- GET /movies/{id} (Busca um filme pelo ID)
- GET /movies/genre/{genre} (Lista filmes filtrados por gênero)
- POST /movies (Cadastra um novo filme no MongoDB)
- PUT /movies/{id} (Atualiza os dados de um filme)
- DELETE /movies/{id} (Remove um filme pelo ID)

Corpo do JSON para o POST e PUT:
```json
{
"title": "Filme Exemplo",
"genre": "Ação",
"year": 2021,
"rating": 8.2
}
```

### 📌 Consumer Service (Recomendações)

- GET /recomendacoes/genero/{genero}?notaMinima={valor}

**Ex:** GET /recomendacoes/genero/Ação?notaMinima=7.5