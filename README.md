# BankFlow — Examen Systèmes Distribués Agentiques

**POC de banque digitale — bénéficiaires, virements et assistant conversationnel MCP**  
**Filière : II-BDCC / ENSET — Examen du 7 décembre 2026**  
Dépôt : [khallouf-kawtar-examen-sd-enset](https://github.com/kawtar-khallouf/khallouf-kawtar-examen-sd-enset)

> **Périmètre : questions 1 à 8.** La question 9 (sécurité) n'a pas été réalisée. Ce projet est **pédagogique** : montants et soldes simulés, aucune opération bancaire réelle. Il ne doit pas être déployé comme une application bancaire en production.

## 1. Présentation

**BankFlow** permet de créer et consulter des bénéficiaires, de créer des virements et d'en suivre l'état. Le backend est organisé en microservices Java 21 / Spring Boot, avec **CQRS et Event Sourcing** à l'aide d'Axon Server. Les modèles de lecture sont stockés dans **H2**. L'interface **React** utilise une passerelle Spring Cloud Gateway. Un chatbot s'appuie sur le protocole **MCP** pour consulter les données métier.

Le POC a été compilé et démontré localement. Les captures des tests sont conservées dans [`rapport/captures/`](rapport/captures/).

## 2. Architecture technique (Q2)

![Architecture microservices de BankFlow, React, Gateway, Eureka, Config Server, Axon et MCP](docs/architecture.png)

**Fonctionnement :** React (5173) → Gateway (8090) → microservices Command/Query. Les commandes génèrent des événements dans Axon Server ; les services Query construisent les projections H2. Le chatbot (8088) interroge les outils MCP (8087), qui accèdent uniquement aux API de lecture. Eureka (8761) assure la découverte et Config Server (8888) fournit les configurations partagées.

- [Fichier PlantUML de l'architecture](docs/architecture.puml)
- [Image HD de l'architecture](docs/architecture.png)

### Diagramme de classes global (Q2)

![Diagramme de classes bénéficiaires et virements, agrégats CQRS, événements et entités JPA](docs/classes.png)

- [Fichier PlantUML du diagramme de classes](docs/classes.puml)
- [Image HD du diagramme de classes](docs/classes.png)

## 3. Correspondance aux questions de l'examen

| Question | Réalisation | État démontré |
|---|---|---|
| **Q1** | Projet Maven multi-modules, dépôt GitHub, instructions de remise | `BUILD SUCCESS` des 11 modules observé localement ; suivi Git à vérifier sur le dépôt |
| **Q2** | Architecture technique et diagramme de classes globaux | Diagrammes PNG + PlantUML disponibles dans `docs/` |
| **Q3** | Bénéficiaires : création, consultation, validation du RIB | Création et rejet du RIB invalide observés ; projection Query testée |
| **Q4** | Virements : montant > 100 DH, solde simulé, CQRS, transitions | Virement créé, `PENDING → EXECUTED` confirmé en Command et Query |
| **Q5** | Chatbot et serveur d'outils MCP | `list_beneficiaries` testé avec réponse réelle, dans l'API et React |
| **Q6** | Eureka Discovery, Config Server, Gateway WebFlux | Instances `UP`, configuration renvoyée et GET Gateway réussi |
| **Q7** | Interface React BankFlow | Listes, formulaires, virement `PENDING`, rejet RIB et réponse MCP observés |
| **Q8** | Dockerfiles, Docker Compose, GitHub Actions | Compose syntaxiquement valide et Axon démarré ; pipeline défini mais exécution GitHub non démontrée |

## 4. Stack et modules

| Service / composant | Port | Technologie |
|---|---:|---|
| Frontend `frontend` | 5173 | React + Vite |
| API Gateway `gateway-service` | 8090 | Spring Cloud Gateway (réactif) |
| Eureka `discovery-service` | 8761 | Spring Cloud Netflix Eureka |
| Config `config-service` | 8888 | Spring Cloud Config |
| Beneficiary Command | 8081 | Spring Boot, Axon (write side) |
| Beneficiary Query | 8082 | Spring Boot, H2 (read side) |
| Transfer Command | 8083 | Spring Boot, Axon (write side) |
| Transfer Query | 8084 | Spring Boot, H2 (read side) |
| MCP Tools | 8087 | Spring AI MCP Server |
| Chatbot | 8088 | MCP Client / mode démonstration |
| Axon Server | 8024 / 8124 | Event Store / messages Axon |

`bank-contracts/` contient des objets partagés liés au domaine. Le `pom.xml` racine orchestre les modules Maven.

## 5. Exécuter le projet sur Windows

**Prérequis :** Java 21, Docker Desktop, Node.js/npm, Git, accès à Maven au premier lancement. Libérer les ports mentionnés précédemment (notamment 8090, choisi pour éviter Jenkins sur 8080).

Depuis PowerShell, à la racine du projet :

```powershell
docker compose up -d axon-server
.\mvnw.cmd clean install
powershell -ExecutionPolicy Bypass -File .\scripts\start-local.ps1 -SkipBuild
powershell -ExecutionPolicy Bypass -File .\scripts\check-services.ps1
```

Garder ouvertes les fenêtres lancées par `start-local.ps1`, puis démarrer React dans un autre terminal :

```powershell
cd frontend
npm install
npm run dev
```

**Accès :** [React](http://localhost:5173), [Eureka](http://localhost:8761), [Axon Server](http://localhost:8024), [Config](http://localhost:8888/gateway-service/default).

### Tests backend et MCP

Depuis la racine (PowerShell) :

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\run-tests.ps1
powershell -ExecutionPolicy Bypass -File .\scripts\test-chat-mcp.ps1
```

L'API Gateway expose par exemple :

- `GET http://localhost:8090/api/beneficiary-query/beneficiaries`
- `GET http://localhost:8090/api/transfer-query/transfers`
- `POST http://localhost:8090/api/chat/chat`

Si Gateway retourne `503`, vérifier que les instances sont **UP** dans Eureka ; distinguer les erreurs de routage de celles de l'application métier. Pour le chatbot, l'accès direct `http://localhost:8088/chat` a également été testé.

## 6. Preuves expérimentales et captures

Toutes les captures sont des captures réelles de cette session d'examen : [**index détaillé des 21 captures**](rapport/INDEX_CAPTURES.md).

| Question | Preuves significatives |
|---|---|
| Q1 | [Maven BUILD SUCCESS](rapport/captures/Q1_build_success.png) · [ports disponibles](rapport/captures/Q1_ports_services.png) |
| Q2 | [architecture](docs/architecture.png) · [classes](docs/classes.png) |
| Q3 | [création et refus RIB](rapport/captures/Q3_tests_beneficiaire.png) |
| Q4 | [tests métier](rapport/captures/Q4_tests_virement.png) · [transition EXECUTED](rapport/captures/Q4_transition_EXECUTED.png) |
| Q5 | [assistant MCP](rapport/captures/Q5_chat_mcp.png) |
| Q6 | [Eureka UP](rapport/captures/Q6_eureka_UP.png) · [Config](rapport/captures/Q6_config_server.png) · [Gateway GET](rapport/captures/Q6_gateway_GET.png) |
| Q7 | [tableau de bord](rapport/captures/Q7_tableau_de_bord.png) · [nouveau bénéficiaire](rapport/captures/Q7_frontend_beneficiaire_ajoute.png) · [RIB invalide](rapport/captures/Q7_frontend_rib_invalide.png) · [virement PENDING](rapport/captures/Q7_frontend_virement_500_pending.png) · [chat MCP](rapport/captures/Q7_frontend_chat_reponse_mcp.png) |
| Q8 | [Compose et conteneur Axon](rapport/captures/Q8_compose_syntaxe.png) · [pipeline défini](rapport/captures/Q8_pipeline_defini.png) |

### Aperçu de l'interface

![BankFlow : interface bancaire affichant un bénéficiaire et le virement réalisé](rapport/captures/Q7_tableau_de_bord.png)

### Démonstration de l'assistant MCP depuis React

![Réponse de l'assistant utilisant list_beneficiaries depuis React](rapport/captures/Q7_frontend_chat_reponse_mcp.png)

## 7. DevOps (Q8)

- **Docker :** `docker-compose.yml`, `Dockerfile` dans chaque service et dans `frontend/`.
- **Vérification réalisée :** `docker compose config -q` sans erreur ; Axon Server actif dans Docker (`docker compose ps`). **Les autres services ont été testés localement avec `java -jar`** ; cela ne prouve pas un déploiement intégral Docker.
- **CI/CD :** [`.github/workflows/ci.yml`](.github/workflows/ci.yml) définit une compilation Maven, une vérification Compose et une construction d'images. Une exécution réussie sur GitHub Actions doit être constatée séparément dans l'onglet *Actions* du dépôt.

## 8. GitHub et commits toutes les 15 minutes

Le sujet demande un dépôt initialement privé nommé `nom-prenom-examen-sd-enset`, des commits réguliers et sa mise en public **en fin d'épreuve**. Le script [`scripts/commits-15min.ps1`](scripts/commits-15min.ps1) permet de committer les **modifications réelles** toutes les 15 minutes pendant qu'il reste ouvert ; `-Push` transmet aussi vers `origin/main`.

```powershell
# Une sauvegarde immédiate des changements non commités
powershell -ExecutionPolicy Bypass -File .\scripts\commits-15min.ps1 -Once -Push

# Ensuite : suivi régulier (Ctrl+C pour arrêter)
powershell -ExecutionPolicy Bypass -File .\scripts\commits-15min.ps1 -Push
```

**Important :** aucun commit vide, antérieur ou antidaté n'est créé. Le script ne peut pas reconstruire rétroactivement l'historique des 15 dernières minutes si aucun commit n'a été fait alors. Vérifier les changements avec `git status` avant de publier.

## 9. Limites / perspectives

- RIB : contrôle local pédagogique des 24 chiffres et du modulo 97 ; service REST externe de validation simulé.
- Solde source : montant fictif de **25 000 DH**, sans débit réel ni mécanisme de réservation.
- Données H2 et events Axon : attention à la persistance et aux volumes Docker.
- MCP : mode démo de consultation des outils, sans LLM obligatoire ; l'affichage brut JSON peut être amélioré.
- Erreurs métier : des exceptions sont parfois retournées en HTTP 500 alors qu'une réponse HTTP 400 serait préférable.
- **Q9 non réalisée :** pas d'authentification, contrôle d'accès ou chiffrement applicatif complet. Ne pas exposer ce POC sur Internet comme une application réelle.

## 10. Remise

1. Vérifier `git status`, `git log --oneline` et le contenu du dépôt GitHub.
2. Déposer le rapport PDF dans `rapport/` et garder les preuves PNG dans `rapport/captures/`.
3. Remplir le Google Sheet prévu par l'enseignant.
4. Rendre le dépôt **public à la fin** de l'examen, suivant les consignes de l'enseignant.
5. Transmettre le code source et le rapport PDF dans Classroom.
