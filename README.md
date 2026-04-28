# actually-here

Monorepo para solução educacional de chamada e frequência usando Flutter, React, Spring Boot, Kafka e PostgreSQL.

## Estrutura

- `.github/workflows/` - pipelines CI/CD
- `docker-compose.yml` - Kafka, ZooKeeper, PostgreSQL
- `mobile/` - app Flutter para aluno e professor
- `web/` - painel React para professor/admin
- `backend/` - serviços Spring Boot (`api-service` e `presence-processor`)
- `infra/` - configurações de infraestrutura e exemplos

## Como usar

1. Iniciar infraestrutura:
   ```bash
docker-compose up -d
```
2. Abrir `mobile/` no Flutter.
3. Abrir `web/` com `npm install` e `npm run dev`.
4. Importar projetos Spring Boot em uma IDE Java.
