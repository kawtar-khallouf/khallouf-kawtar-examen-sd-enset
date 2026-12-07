# Index des captures — Examen SD agentique Q1–Q8

Les fichiers ci-dessous sont des captures **réelles** des tests effectués pendant l'examen. Leur emplacement est `rapport/captures/`. Les diagrammes de conception sont dans `docs/` et ne doivent pas être présentés comme des tests d'exécution.

> Pour Q8, la configuration Compose est valide et **seul Axon Server a été montré actif dans Docker**. Le workflow GitHub Actions a été préparé mais aucun résultat de job GitHub n'a été fourni.

| Fichier | Ce qu’il démontre |
|---|---|
| [`Q1_build_success.png`](captures/Q1_build_success.png) | Compilation Maven des 11 modules : BUILD SUCCESS |
| [`Q1_ports_services.png`](captures/Q1_ports_services.png) | Tests des ports locaux : services accessibles |
| [`Q2_architecture.png`](captures/Q2_architecture.png) | Schéma de l’architecture technique (figure de conception) |
| [`Q2_classes.png`](captures/Q2_classes.png) | Diagramme de classes global (figure de conception) |
| [`Q3_tests_beneficiaire.png`](captures/Q3_tests_beneficiaire.png) | Création du bénéficiaire et rejet du RIB invalide en backend |
| [`Q4_projection_EXECUTED.png`](captures/Q4_projection_EXECUTED.png) | Projection Query affichant EXECUTED |
| [`Q4_tests_virement.png`](captures/Q4_tests_virement.png) | Création de virement et refus montant/solde insuffisants |
| [`Q4_transition_EXECUTED.png`](captures/Q4_transition_EXECUTED.png) | Transition métier PENDING → EXECUTED acceptée par Command Service |
| [`Q5_chat_mcp.png`](captures/Q5_chat_mcp.png) | Appel direct au chatbot : outil list_beneficiaries et données MCP |
| [`Q6_config_server.png`](captures/Q6_config_server.png) | Config Server : propriétés Gateway chargées |
| [`Q6_eureka_UP.png`](captures/Q6_eureka_UP.png) | Eureka Discovery : microservices UP |
| [`Q6_gateway_GET.png`](captures/Q6_gateway_GET.png) | Gateway : GET des bénéficiaires réussi |
| [`Q7_chat_interface.png`](captures/Q7_chat_interface.png) | Section assistant MCP visible dans React |
| [`Q7_formulaires.png`](captures/Q7_formulaires.png) | Formulaires bénéficiaire et virement |
| [`Q7_frontend_beneficiaire_ajoute.png`](captures/Q7_frontend_beneficiaire_ajoute.png) | Création sur le frontend : nouveau bénéficiaire visible dans la liste |
| [`Q7_frontend_chat_reponse_mcp.png`](captures/Q7_frontend_chat_reponse_mcp.png) | Test frontend : réponse de l’assistant MCP affichant les bénéficiaires |
| [`Q7_frontend_rib_invalide.png`](captures/Q7_frontend_rib_invalide.png) | Validation frontend/backend : erreur de RIB invalide affichée |
| [`Q7_frontend_virement_500_pending.png`](captures/Q7_frontend_virement_500_pending.png) | Création sur le frontend : virement de 500 DH à l’état PENDING |
| [`Q7_tableau_de_bord.png`](captures/Q7_tableau_de_bord.png) | BankFlow : tableau de bord (bénéficiaire, virement EXECUTED) |
| [`Q8_compose_syntaxe.png`](captures/Q8_compose_syntaxe.png) | Docker Compose syntaxiquement valide, conteneur Axon actif |
| [`Q8_pipeline_defini.png`](captures/Q8_pipeline_defini.png) | Définition du workflow GitHub Actions (pas preuve d’exécution) |

## Captures recommandées pour une remise courte

- **Q1** : BUILD SUCCESS ; **Q2** : les deux schémas PNG dans `docs/`.
- **Q3** : rejet du RIB ; **Q4** : transition EXECUTED et projection Query.
- **Q5** : réponse directe MCP ; **Q6** : Eureka + Gateway GET (+ Config si place).
- **Q7** : nouveau bénéficiaire, virement PENDING, réponse du chatbot depuis React.
- **Q8** : Compose et workflow YAML, avec leurs limites explicitement indiquées.

Les captures contenant des données de test (RIB, noms, montants) concernent une démonstration fictive, pas de vraies opérations bancaires.
