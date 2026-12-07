# Rapport — Examen Systèmes Distribués Agentiques

Projet : Banking POC CQRS / Event Sourcing / MCP  
Étudiant(e) : [NOM PRÉNOM]  
Date : [DATE]  
Dépôt GitHub : [URL]

## Q1 — Préparation
Dépôt privé créé : [URL]; feuille complétée : [OUI/NON]; commits réguliers : [CAPTURE git log].

## Q2 — Architecture technique & diagramme de classes
Insérer `docs/architecture.png` puis `docs/classes.png`; sources PlantUML `docs/*.puml`.  
Description : Gateway WebFlux + Eureka + Config, CQRS avec Axon Event Store, H2 pour read models, MCP et chatbot, frontend React.

## Q3 — Bénéficiaires
POST valide, GET projection, rejet RIB invalide. Insérer captures de tests + événement Axon.

## Q4 — Virements
POST valide, montant <=100 rejeté, solde simulé insuffisant rejeté, transitions PENDING -> terminal et refus changement d'état terminal. Capture Axon et H2.

## Q5 — Assistant MCP
Serveur Spring AI MCP avec `list_beneficiaries`, `list_transfers`, `beneficiary_details`, `transfer_details`. Chatbot via JSON-RPC tools/call, Ollama optionnel. Capture POST /chat et résultat.

## Q6 — Services techniques
Eureka liste des instances, Config Server réponse, Gateway routage /api. Capture des trois.

## Q7 — Frontend React
Capture application avec bénéficiaires / virements / chatbot, URLs via Gateway.

## Q8 — DevOps
Dockerfiles + docker-compose.yml + GitHub Actions (`.github/workflows/ci.yml`). Captures source et éventuel `docker compose ps` réel.

## Limites
Simulation du RIB via modulo97 et du solde fixé à 25 000 DH; pas de débit effectif; pas d'authentification (Q9 hors périmètre).

## Conclusion
[À rédiger à partir de la validation réelle]
