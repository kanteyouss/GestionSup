# 🚀 FEUILLE DE ROUTE AGILE/SCRUM - Projet Professionnel

**Projet :** Système de Gestion de Supermarché  
**Méthodologie :** Agile/Scrum  
**Date de démarrage :** 27 Novembre 2025  
**Durée estimée :** 6-8 semaines (3-4 sprints)

---

## 📋 PHASE 0 : INITIALISATION DU PROJET (Semaine 0)

### Sprint Planning 0 - Mise en place
**Durée : 2-3 jours**

#### Cérémonies Agile à mettre en place :
- [ ] **Kick-off Meeting** avec toutes les parties prenantes
- [ ] Définir la **Product Vision** et les objectifs
- [ ] Constituer l'équipe Scrum (PO, SM, Dev Team)
- [ ] Établir le **Definition of Done (DoD)**
- [ ] Établir le **Definition of Ready (DoR)**

#### Livrables de cette phase :
1. **Product Backlog initial** avec User Stories priorisées
2. **Technical Setup**
   - [x] Repository Git configuré
   - [x] Structure du projet Spring Boot
   - [x] Base de données PostgreSQL
   - [x] CI/CD pipeline (à configurer)
3. **Documentation initiale**
   - [ ] Architecture technique
   - [ ] Diagramme de classes (UML)
   - [ ] Schéma de base de données
   - [ ] Standards de code (conventions)

#### Bonnes pratiques :
✅ Créer un **board Kanban/Scrum** (Jira, Trello, Azure DevOps)  
✅ Définir le **rythme des sprints** (2 semaines recommandé)  
✅ Planifier les **cérémonies récurrentes** (Daily, Planning, Review, Retro)  
✅ Mettre en place les **branches Git** (main, develop, feature/*, hotfix/*)

---

## 📊 PRODUCT BACKLOG - User Stories Priorisées

### Epic 1 : Gestion des Produits et Catégories 🏪
**Priorité : HAUTE** | **Business Value : 40 points**

#### User Stories :
1. **US-001** - En tant qu'**administrateur**, je veux **créer des catégories** afin de **organiser les produits**
   - Critères d'acceptation :
     - Je peux créer une catégorie avec un nom unique
     - Je peux modifier/supprimer une catégorie
     - Validation : nom requis, min 3 caractères
   - Points de story : **3**
   - DoD : Tests unitaires + documentation API

2. **US-002** - En tant qu'**administrateur**, je veux **gérer le catalogue produits** afin de **maintenir l'inventaire à jour**
   - Critères d'acceptation :
     - CRUD complet sur les produits
     - Association produit-catégorie
     - Prix, stock, seuil de réapprovisionnement
   - Points de story : **5**
   - DoD : Tests + validation des contraintes

3. **US-003** - En tant qu'**gestionnaire**, je veux **voir les produits en rupture** afin de **passer commande rapidement**
   - Critères d'acceptation :
     - Liste filtrée : quantité < seuil
     - Tri par criticité
     - Export possible
   - Points de story : **3**

### Epic 2 : Gestion des Commandes Fournisseurs 📦
**Priorité : HAUTE** | **Business Value : 35 points**

#### User Stories :
4. **US-004** - En tant que **responsable achats**, je veux **gérer les fournisseurs** afin de **maintenir les contacts à jour**
   - Points de story : **3**

5. **US-005** - En tant que **responsable achats**, je veux **créer des commandes** afin de **réapprovisionner les stocks**
   - Critères d'acceptation :
     - Sélection fournisseur
     - Ajout de produits avec quantités
     - Calcul automatique du total
     - Statuts : BROUILLON, ENVOYÉE, REÇUE, ANNULÉE
   - Points de story : **8**

6. **US-006** - En tant que **responsable achats**, je veux **valider une commande** afin de **mettre à jour les stocks**
   - Points de story : **5**

### Epic 3 : Suivi des Ventes et Statistiques 📈
**Priorité : MOYENNE** | **Business Value : 25 points**

#### User Stories :
7. **US-007** - En tant que **gestionnaire**, je veux **enregistrer les ventes** afin de **suivre le CA**
   - Points de story : **5**

8. **US-008** - En tant que **directeur**, je veux **voir l'historique des ventes** afin de **analyser les performances**
   - Critères d'acceptation :
     - Filtres par période (jour, semaine, mois)
     - Statistiques : CA total, produits les plus vendus
     - Graphiques de tendance
   - Points de story : **8**

9. **US-009** - En tant que **gestionnaire**, je veux **générer des rapports** afin de **prendre des décisions**
   - Points de story : **5**

### Epic 4 : Prévisions et Alertes 🔔
**Priorité : BASSE** | **Business Value : 15 points**

#### User Stories :
10. **US-010** - En tant que **gestionnaire**, je veux **recevoir des notifications** afin de **être alerté des ruptures**
    - Points de story : **3**

11. **US-011** - En tant que **analyste**, je veux **créer des prévisions de demande** afin de **anticiper les besoins**
    - Points de story : **8**

### Epic 5 : Sécurité et Authentification 🔐
**Priorité : MOYENNE** | **Business Value : 20 points**

#### User Stories :
12. **US-012** - En tant qu'**utilisateur**, je veux **m'authentifier** afin de **accéder au système**
    - Points de story : **5**

13. **US-013** - En tant qu'**admin**, je veux **gérer les rôles** afin de **contrôler les accès**
    - Points de story : **5**

---

## 🏃‍♂️ SPRINT 1 : Fondations & CRUD de Base (Semaine 1-2)

### 🎯 Objectif du Sprint
Mettre en place l'architecture technique et implémenter les fonctionnalités CRUD de base pour les entités principales.

### 📝 Sprint Backlog
| User Story | Tâches | Estimation | Assigné à | Statut |
|------------|--------|------------|-----------|--------|
| US-001 | Créer CategorieMapper | 2h | Dev 1 | TODO |
| US-001 | Implémenter CategorieService | 3h | Dev 1 | TODO |
| US-001 | Créer endpoints REST Catégorie | 2h | Dev 1 | TODO |
| US-001 | Tests unitaires CategorieService | 2h | Dev 2 | TODO |
| US-002 | Créer ProduitMapper | 2h | Dev 2 | TODO |
| US-002 | Implémenter ProduitService | 4h | Dev 2 | TODO |
| US-002 | Créer endpoints REST Produit | 3h | Dev 2 | TODO |
| US-004 | Implémenter FournisseurService | 3h | Dev 3 | TODO |
| TECH | Créer système de gestion exceptions | 3h | Dev 1 | TODO |
| TECH | Configuration Swagger/OpenAPI | 2h | Dev 3 | TODO |

### 📅 Cérémonies du Sprint

#### 1. Sprint Planning (Jour 1 - 4h)
**Participants :** Product Owner, Scrum Master, Dev Team

**Agenda :**
- [ ] Revue du Product Backlog (30 min)
- [ ] Sélection des User Stories du sprint (1h)
- [ ] Décomposition en tâches techniques (1h30)
- [ ] Estimation (Planning Poker) (1h)
- [ ] Définition du Sprint Goal

**Sprint Goal :** *"Permettre la gestion complète des catégories, produits et fournisseurs via API REST"*

#### 2. Daily Scrum (Tous les jours - 15 min)
**Format :** Stand-up meeting à heure fixe (ex: 9h30)

**3 questions par développeur :**
1. Qu'ai-je fait hier ?
2. Que vais-je faire aujourd'hui ?
3. Ai-je des blocages ?

**Bonnes pratiques :**
- ⏱️ Timeboxé à 15 min MAX
- 🎯 Focus sur le Sprint Goal
- 🚫 Pas de résolution de problèmes (à faire après)
- 📊 Mise à jour du board en temps réel

#### 3. Sprint Review (Jour 10 - 2h)
**Participants :** Toute l'équipe + Stakeholders

**Agenda :**
- [ ] Démo des fonctionnalités terminées (1h)
- [ ] Feedback des stakeholders (30 min)
- [ ] Mise à jour du Product Backlog (30 min)

**À préparer :**
- Environnement de démo fonctionnel
- User Stories en "DONE"
- Métriques du sprint (velocity, burndown)

#### 4. Sprint Retrospective (Jour 10 - 1h30)
**Participants :** Dev Team, Scrum Master

**Format :** Start/Stop/Continue

**Questions :**
- 🟢 Qu'est-ce qui a bien fonctionné ?
- 🔴 Qu'est-ce qui a mal fonctionné ?
- 💡 Quelles améliorations pour le prochain sprint ?

**Actions concrètes :**
- [ ] Maximum 3 actions d'amélioration
- [ ] Assignation d'un responsable par action
- [ ] Suivi au prochain sprint

### 🎯 Definition of Done (DoD) - Sprint 1

Une User Story est "DONE" quand :
- ✅ Code développé et committé sur Git
- ✅ Tests unitaires écrits et passants (couverture > 80%)
- ✅ Code review effectuée et approuvée
- ✅ Documentation API (Swagger) à jour
- ✅ Pas de bugs critiques ou bloquants
- ✅ Déployé sur environnement de test
- ✅ Validé par le Product Owner

### 📊 Métriques à suivre

**Burndown Chart :**
- Suivi quotidien des story points restants
- Objectif : atteindre 0 en fin de sprint

**Velocity :**
- Sprint 1 : Prévoir 20-25 story points (équipe rodée)
- Ajuster selon la vélocité réelle

---

## 🏃‍♂️ SPRINT 2 : Gestion Commandes & Logique Métier (Semaine 3-4)

### 🎯 Objectif du Sprint
Implémenter la gestion des commandes fournisseurs et la logique métier complexe.

### 📝 Sprint Backlog
| User Story | Story Points | Priorité |
|------------|--------------|----------|
| US-005 | 8 | HAUTE |
| US-006 | 5 | HAUTE |
| US-003 | 3 | HAUTE |
| TECH-001 : Tests d'intégration | 5 | MOYENNE |

**Total Sprint Backlog :** 21 story points

### Tâches techniques prioritaires :
1. **Jour 1-3 :** Implémentation CommandeService
   - Création de commande
   - Ajout de produits (table intermédiaire)
   - Calcul du total
   
2. **Jour 4-5 :** Validation et mise à jour des stocks
   - Workflow de validation
   - Transaction atomique (stock update)
   
3. **Jour 6-7 :** Endpoint "Produits en rupture"
   - Requête custom repository
   - Tri et filtrage
   
4. **Jour 8-9 :** Tests et corrections
   - Tests d'intégration
   - Tests end-to-end

5. **Jour 10 :** Review & Retro

### 🔄 Workflow Git recommandé

```bash
# Créer une branche feature
git checkout develop
git pull origin develop
git checkout -b feature/US-005-gestion-commandes

# Développer et commiter régulièrement
git add .
git commit -m "feat(commande): ajout service création commande"

# Avant de merger, rebaser sur develop
git checkout develop
git pull origin develop
git checkout feature/US-005-gestion-commandes
git rebase develop

# Créer Pull Request
# Code Review par au moins 1 développeur
# Merge dans develop après approbation
```

---

## 🏃��♂️ SPRINT 3 : Ventes & Statistiques (Semaine 5-6)

### 🎯 Objectif du Sprint
Implémenter le suivi des ventes et les tableaux de bord statistiques.

### 📝 Sprint Backlog
| User Story | Story Points |
|------------|--------------|
| US-007 | 5 |
| US-008 | 8 |
| US-009 | 5 |
| TECH-002 : Optimisation requêtes | 3 |

**Total :** 21 story points

### Focus technique :
- Requêtes JPA complexes avec agrégations
- Optimisation performances (index DB)
- Pagination des résultats
- Mise en cache (Redis optionnel)

---

## 🏃‍♂️ SPRINT 4 : Notifications & Prévisions (Semaine 7-8)

### 🎯 Objectif du Sprint
Finaliser les fonctionnalités avancées et préparer la mise en production.

### 📝 Sprint Backlog
| User Story | Story Points |
|------------|--------------|
| US-010 | 3 |
| US-011 | 8 |
| TECH-003 : Documentation complète | 3 |
| TECH-004 : Hardening sécurité | 5 |

**Total :** 19 story points

### Préparation Production :
- [ ] Tests de charge (JMeter)
- [ ] Audit de sécurité
- [ ] Documentation utilisateur
- [ ] Plan de déploiement
- [ ] Formation utilisateurs

---

## 📏 BONNES PRATIQUES AGILE EN ENTREPRISE

### 🎯 1. Communication

#### Daily Scrum - Format efficace :
```
👤 Développeur 1 :
✅ Hier : Terminé le service de validation commande
🔨 Aujourd'hui : Implémenter les tests d'intégration
🚫 Blocage : Besoin de clarification sur le workflow de statut

👤 Développeur 2 :
✅ Hier : API produits en rupture fonctionnelle
🔨 Aujourd'hui : Ajouter les filtres et pagination
🚫 Pas de blocage
```

#### Slack/Teams - Channels recommandés :
- `#projet-supermarche-general` : Discussions générales
- `#projet-supermarche-dev` : Questions techniques
- `#projet-supermarche-standup` : Daily asynchrone si besoin
- `#projet-supermarche-alerts` : Notifications CI/CD

### 🎯 2. Gestion du Product Backlog

#### Priorisation - Méthode MoSCoW :
- **Must have** (Critique) : US-001, US-002, US-005
- **Should have** (Important) : US-007, US-008
- **Could have** (Souhaitable) : US-010, US-011
- **Won't have** (Pas cette fois) : Frontend avancé

#### Refinement - Checklist :
Chaque User Story doit avoir :
- [ ] Titre clair et concis
- [ ] Description (As a... I want... So that...)
- [ ] Critères d'acceptation (Given/When/Then)
- [ ] Estimation en story points
- [ ] Dépendances identifiées
- [ ] Maquettes/wireframes si nécessaire

### 🎯 3. Qualité du Code

#### Code Review - Checklist :
- [ ] Respect des conventions de nommage
- [ ] Tests unitaires présents et passants
- [ ] Pas de code commenté inutile
- [ ] Documentation des méthodes complexes
- [ ] Gestion des erreurs appropriée
- [ ] Pas de code dupliqué
- [ ] Performance acceptable

#### Standards de code :
```java
// ✅ BON
@Service
@RequiredArgsConstructor
@Slf4j
public class ProduitService {
    
    private final ProduitsRepository repository;
    private final ProduitMapper mapper;
    
    @Transactional(readOnly = true)
    public List<ProduitDTO> getAllProduits() {
        log.info("Récupération de tous les produits");
        return repository.findAll()
            .stream()
            .map(mapper::toDTO)
            .toList();
    }
}

// ❌ MAUVAIS
public class ProduitService {
    @Autowired
    ProduitsRepository repo;
    
    public List<ProduitDTO> getAll() {
        List<Produits> list = repo.findAll();
        // conversion manuelle...
    }
}
```

### 🎯 4. Tests

#### Pyramide des tests :
```
        /\
       /E2E\        <- Tests End-to-End (5%)
      /------\
     /  Intég \     <- Tests d'intégration (15%)
    /----------\
   /  Unitaires \   <- Tests unitaires (80%)
  /--------------\
```

#### Couverture minimale :
- Services : **80%** minimum
- Controllers : **70%** minimum
- Repositories : **50%** (méthodes custom)

### 🎯 5. CI/CD Pipeline

#### Pipeline recommandé :
```yaml
# Exemple avec GitLab CI ou GitHub Actions
stages:
  - build
  - test
  - quality
  - deploy

build:
  - mvn clean compile

test:
  - mvn test
  - mvn verify

quality:
  - SonarQube analysis
  - Couverture de code > 75%
  - Pas de bugs critiques

deploy-staging:
  - Déploiement auto sur environnement de test

deploy-production:
  - Manuel, après validation PO
```

### 🎯 6. Documentation

#### Documentation obligatoire :
1. **README.md** - Instructions de setup
2. **ARCHITECTURE.md** - Choix techniques
3. **API.md** - Documentation des endpoints (ou Swagger)
4. **DEPLOYMENT.md** - Guide de déploiement
5. **CHANGELOG.md** - Historique des versions

---

## 🚨 GESTION DES RISQUES

### Risques identifiés et mitigation :

| Risque | Probabilité | Impact | Mitigation |
|--------|-------------|--------|------------|
| Retard développement | MOYENNE | HAUTE | Buffer de 20% dans estimations |
| Bugs critiques en prod | FAIBLE | TRÈS HAUTE | Tests exhaustifs + staging |
| Turnover équipe | FAIBLE | HAUTE | Documentation à jour + pair programming |
| Changement de scope | MOYENNE | MOYENNE | Validation PO stricte avant sprint |
| Problèmes performance DB | MOYENNE | HAUTE | Index optimisés + monitoring |

---

## 📊 MÉTRIQUES ET KPI

### Métriques Agile :
- **Velocity** : Story points complétés par sprint (objectif : stabiliser à 20-25)
- **Sprint Burndown** : Suivi quotidien de l'avancement
- **Cumulative Flow** : Visualisation du flux de travail
- **Lead Time** : Temps moyen de réalisation d'une US

### Métriques Qualité :
- **Code Coverage** : > 75%
- **Technical Debt** : < 5 jours (SonarQube)
- **Bugs ouverts** : Résolution < 48h pour critiques
- **Build Success Rate** : > 95%

### Métriques Business :
- **Fonctionnalités livrées** / Sprint
- **Satisfaction utilisateurs** (NPS)
- **Time to Market** : Délai entre idée et production

---

## 🎓 RÔLES ET RESPONSABILITÉS

### Product Owner (PO)
**Responsabilités :**
- ✅ Définir et prioriser le Product Backlog
- ✅ Définir les critères d'acceptation
- ✅ Valider les User Stories terminées
- ✅ Être disponible pour l'équipe
- ✅ Représenter les utilisateurs

**Time commitment :** 40-50% du temps

### Scrum Master (SM)
**Responsabilités :**
- ✅ Faciliter les cérémonies Scrum
- ✅ Retirer les obstacles
- ✅ Protéger l'équipe des interruptions
- ✅ Promouvoir l'amélioration continue
- ✅ Coaching Agile

**Time commitment :** 30-40% du temps (peut être développeur aussi)

### Development Team
**Responsabilités :**
- ✅ Auto-organisation
- ✅ Estimation des User Stories
- ✅ Livrer un incrément fonctionnel chaque sprint
- ✅ Participer à toutes les cérémonies
- ✅ Qualité du code et tests

**Taille idéale :** 5-7 personnes

---

## 🔄 AMÉLIORATION CONTINUE

### Actions après chaque Retrospective :

**Sprint 1 :**
- Action 1 : Mettre en place les templates de PR
- Action 2 : Automatiser les tests dans la CI
- Action 3 : Daily à 9h30 précise

**Sprint 2 :**
- À définir selon les retours

### Kaizen - Petites améliorations :
- Automatiser ce qui peut l'être
- Réduire les meetings inutiles
- Documenter au fur et à mesure
- Partager les connaissances (pair programming, knowledge sharing sessions)

---

## 📅 CALENDRIER GLOBAL

```
Semaine 0  : [INIT] Setup projet
Semaine 1-2: [SPRINT 1] Fondations + CRUD
             ├─ Planning : Lundi S1
             ├─ Daily : Tous les jours
             ├─ Review : Vendredi S2
             └─ Retro : Vendredi S2
             
Semaine 3-4: [SPRINT 2] Commandes
             ├─ Planning : Lundi S3
             └─ Review/Retro : Vendredi S4
             
Semaine 5-6: [SPRINT 3] Ventes & Stats
             ├─ Planning : Lundi S5
             └─ Review/Retro : Vendredi S6
             
Semaine 7-8: [SPRINT 4] Notifications & Finalisation
             ├─ Planning : Lundi S7
             └─ Review/Retro : Vendredi S8
             
Semaine 9  : [RELEASE] Préparation production
             ├─ UAT (User Acceptance Testing)
             ├─ Formation utilisateurs
             └─ Mise en production
```

---

## ✅ CHECKLIST DE FIN DE SPRINT

### Avant la Review :
- [ ] Toutes les US "DONE" sont déployées sur staging
- [ ] Démo préparée (scénarios utilisateurs)
- [ ] Bugs critiques résolus
- [ ] Documentation à jour
- [ ] Métriques calculées (velocity, burndown)

### Avant la Retrospective :
- [ ] Board nettoyé
- [ ] Actions précédentes reviewées
- [ ] Données de sprint collectées
- [ ] Feedback anonyme collecté (optionnel)

### Après la Retrospective :
- [ ] Actions d'amélioration documentées
- [ ] Responsables assignés
- [ ] Product Backlog mis à jour
- [ ] Prochaine Sprint Planning préparée

---

## 🎯 OBJECTIFS SMART

### Objectif Sprint 1 :
**S**pécifique : Livrer les APIs CRUD pour Produits, Catégories, Fournisseurs  
**M**esurable : 20 story points complétés  
**A**tteignable : Équipe de 3 devs, 2 semaines  
**R**éaliste : Basé sur la complexité technique  
**T**emporel : Fin Sprint 1 (14 jours)

---

## 📞 SUPPORT ET ESCALADE

### Niveaux d'escalade :
1. **Blocage technique** → Demander aide à l'équipe (Daily)
2. **Décision fonctionnelle** → Solliciter le PO
3. **Problème processus** → Remonter au Scrum Master
4. **Risque projet** → Alerter le management

### Canaux de communication :
- 🟢 **Urgent** : Appel téléphonique / Réunion immédiate
- 🟡 **Important** : Message Slack avec @mention
- ⚪ **Normal** : Email / Ticket Jira

---

## 🎓 FORMATION ET MONTÉE EN COMPÉTENCES

### Techniques recommandées :
- **Pair Programming** : 20% du temps minimum
- **Mob Programming** : Pour les fonctionnalités complexes
- **Code Dojo** : Sessions de pratique (1h/semaine)
- **Lunch & Learn** : Partage de connaissances (bi-mensuel)
- **Tech Talks** : Présentation de nouvelles technos

---

## 🏆 CRITÈRES DE SUCCÈS DU PROJET

### Critères techniques :
- ✅ 100% des User Stories prioritaires livrées
- ✅ Couverture de tests > 75%
- ✅ 0 bugs critiques en production
- ✅ Performance : temps de réponse API < 200ms
- ✅ Disponibilité : > 99.5%

### Critères business :
- ✅ ROI positif dans les 6 mois
- ✅ Adoption utilisateurs > 80%
- ✅ Satisfaction utilisateurs > 4/5
- ✅ Réduction du temps de gestion stocks de 30%

---

## 📚 RESSOURCES COMPLÉMENTAIRES

### Lectures recommandées :
- "Scrum: The Art of Doing Twice the Work in Half the Time" - Jeff Sutherland
- "User Story Mapping" - Jeff Patton
- "Clean Code" - Robert C. Martin
- "The Phoenix Project" - Gene Kim

### Outils Agile :
- **Jira** : Gestion du backlog et sprints
- **Confluence** : Documentation
- **Slack** : Communication équipe
- **GitLab/GitHub** : Versioning + CI/CD
- **SonarQube** : Qualité du code
- **Postman** : Tests API

---

**Créé le :** 27 Novembre 2025  
**Version :** 1.0  
**Auteur :** Équipe MonprojetSup

**Rappel :** Cette roadmap est un guide. L'agilité, c'est aussi savoir s'adapter ! 🚀

---

## 🎯 PROCHAINE ACTION IMMÉDIATE

**À FAIRE MAINTENANT :**

1. ✅ Organiser le Sprint Planning 0 avec l'équipe
2. ✅ Créer le board Scrum (Jira/Trello)
3. ✅ Prioriser les 5 premières User Stories
4. ✅ Planifier le Sprint 1
5. ✅ Commencer à coder ! 💻

**Bonne chance pour votre projet Agile ! 🏆**

