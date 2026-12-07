# Guide d'exécution — objectif 2 heures

## 0–25 min — Préparer et compiler
- Créer le dépôt GitHub privé **`nom-prenom-examen-sd-enset`**. Ne pas créer le compte / le dépôt depuis le ZIP automatiquement.
- `docker compose up -d axon-server`
- `./mvnw.cmd clean install` (PowerShell ` .\mvnw.cmd clean install`).
- Screenshot: `Q1_build_success.png` (terminal), `Q2_architecture.png` déjà fourni.
- Commit: `git add .; git commit -m "Q1-Q2: initialisation Maven et architecture"; git push -u origin main`

## 25–55 min — Bénéficiaires et virements (Q3-Q4)
- Démarrer services via `scripts/start-local.ps1 -SkipBuild` ; puis `scripts/run-tests.ps1`.
- Screens: `Q3_beneficiary_post.png` (ID + 201), `Q3_beneficiary_get.png` (JSON); `Q3_invalid_rib.png` (400), `Q4_transfer_post.png`, `Q4_invalid_amount.png`, `Q4_insufficient_balance.png`, `Q4_status_transition.png`, `Q4_transfer_get.png`.
- Axon Server: Search → event type `BeneficiaryCreatedEvent`, `TransferCreatedEvent`, `TransferStatusChangedEvent`: `Q3_Q4_axon_events.png`.
- Commit: `git commit --allow-empty -m "Q3-Q4: tests CQRS Axon beneficiaries and transfers"; git push`

## 55–80 min — MCP + infrastructure Q5-Q6
- `http://localhost:8761` : instances enregistrées UP -> `Q6_eureka.png`
- `http://localhost:8888/gateway-service/default` -> `Q6_config.png`
- `http://localhost:8090/api/beneficiary-query/beneficiaries` -> `Q6_gateway.png`
- `http://localhost:8087/actuator/health` -> MCP; exécuter `scripts/test-chat-mcp.ps1` -> `Q5_mcp_chat.png`.
- Commit: `git commit --allow-empty -m "Q5-Q6: validation MCP Discovery Gateway Config"; git push`

## 80–100 min — Frontend Q7
- `cd frontend; npm install; npm run dev`
- `http://localhost:5173`: remplir bénéficiaire/virement, voir données, chatbot -> `Q7_frontend.png`
- Commit: `git commit --allow-empty -m "Q7: validation interface React"; git push`

## 100–120 min — Q8, rapport et remise
- Capture: `docker compose ps` -> `Q8_docker_services.png` (si **Docker intégral** lancé; sinon capture du fichier Compose et du pipeline CI, sans prétendre que containers Java sont actifs).
- Capture: `docs/ci-workflow.png` à remplacer par screenshot de `.github/workflows/ci.yml` dans IDE -> `Q8_pipeline.png`.
- `git status`, `git log --oneline`, `git push origin main`.
- Terminer le rapport PDF en ajoutant les screenshots réels dans `rapport/` ; ne pas inventer de tests.
- Passer le dépôt en **public** puis remettre code + rapport PDF sur Classroom.

**Ne pas fabriquer de fausses captures de validation.** Les PNG d'architecture et de classes fournis sont des figures de conception, pas des preuves d'exécution.

> Conseil : les commits toutes les 15 minutes sont une exigence réelle du sujet. Les messages proposés ici ne dispensent pas de commiter à cette fréquence ; ne pas antidater / inventer les commits.
