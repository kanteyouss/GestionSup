# 🗺️ FEUILLE DE ROUTE - Projet Gestion Supermarché

**Date de création :** 27 Novembre 2025  
**Projet :** MonprojetSup - Système de Gestion de Supermarché  
**Technologies :** Spring Boot 4.0.0, PostgreSQL, Lombok, Jakarta Validation

---

## 📊 ÉTAT ACTUEL DU PROJET

### ✅ Ce qui est DÉJÀ fait :
- [x] Structure du projet créée
- [x] 11 Entités JPA avec contraintes de validation complètes
- [x] 12 DTOs avec validation Jakarta
- [x] 10 Repositories JPA
- [x] 10 Services (structure de base)
- [x] 10 Controllers REST (structure de base)
- [x] Base de données PostgreSQL configurée et connectée
- [x] Tables créées dans la base `superMarche`
- [x] Configuration Maven (pom.xml) complète
- [x] Lombok configuré
- [x] Swagger/OpenAPI configuré

### ⚠️ Ce qui reste à FAIRE :
- [ ] Implémenter la logique métier dans les Services
- [ ] Créer les endpoints REST dans les Controllers
- [ ] Créer les Mappers (Entity ↔ DTO)
- [ ] Ajouter la gestion des exceptions
- [ ] Implémenter la sécurité (optionnel)
- [ ] Créer les tests unitaires
- [ ] Documenter l'API avec Swagger
- [ ] Créer un frontend (optionnel)

---

## 🎯 PLAN D'ACTION - ÉTAPES PRIORITAIRES

## PHASE 1 : MAPPERS (Entity ↔ DTO) - 📅 Priorité HAUTE
**Durée estimée : 2-3 heures**

### Objectif :
Créer des classes Mapper pour convertir les Entités en DTOs et vice-versa.

### Tâches :
1. **Créer le package `mapper`**
   ```
   src/main/java/com/MonprojetSup/MonprojetSup/mapper/
   ```

2. **Créer les Mappers pour chaque entité** (11 mappers) :
   - [ ] CategorieMapper
   - [ ] ProduitMapper
   - [ ] FournisseurMapper
   - [ ] CommandeMapper
   - [ ] ProduitCommandeMapper
   - [ ] ResponsableStocksMapper
   - [ ] NotificationMapper
   - [ ] HistoriqueVentesMapper
   - [ ] ProduitVentesMapper
   - [ ] PrevisonDemandeMapper
   - [ ] ProduitPrevisionMapper

3. **Exemple de structure d'un Mapper :**
   ```java
   @Component
   public class CategorieMapper {
       public CategorieDTO toDTO(Categories entity) { ... }
       public Categories toEntity(CategorieDTO dto) { ... }
       public List<CategorieDTO> toDTOList(List<Categories> entities) { ... }
   }
   ```

**💡 CONSEIL :** Utilisez MapStruct ou ModelMapper pour automatiser la conversion.

---

## PHASE 2 : SERVICES - LOGIQUE MÉTIER - 📅 Priorité HAUTE
**Durée estimée : 4-5 heures**

### Objectif :
Implémenter les méthodes CRUD et la logique métier dans les Services.

### Tâches par Service :

#### 1️⃣ **CategorieService** (COMMENCER ICI - Le plus simple)
- [ ] `List<CategorieDTO> getAllCategories()`
- [ ] `CategorieDTO getCategorieById(Long id)`
- [ ] `CategorieDTO createCategorie(CategorieDTO dto)`
- [ ] `CategorieDTO updateCategorie(Long id, CategorieDTO dto)`
- [ ] `void deleteCategorie(Long id)`

#### 2️⃣ **ProduitService**
- [ ] CRUD de base (Create, Read, Update, Delete)
- [ ] `List<ProduitDTO> getProduitsByCategorie(Long idCategorie)`
- [ ] `List<ProduitDTO> getProduitsEnRupture()` (quantité < seuil)
- [ ] `void updateStock(Long idProduit, Integer quantite)`

#### 3️⃣ **FournisseurService**
- [ ] CRUD de base
- [ ] `List<FournisseurDTO> getFournisseursByStatut(String statut)`
- [ ] `FournisseurDTO getFournisseurByEmail(String email)`

#### 4️⃣ **CommandeService**
- [ ] CRUD de base
- [ ] `List<CommandeDTO> getCommandesByFournisseur(Long idFournisseur)`
- [ ] `List<CommandeDTO> getCommandesByStatut(String statut)`
- [ ] `CommandeDTO validerCommande(Long idCommande)`
- [ ] `Double calculerTotalCommande(Long idCommande)`

#### 5️⃣ **ResponsableStocksService**
- [ ] CRUD de base
- [ ] `ResponsableStocksDTO getByEmail(String email)`

#### 6️⃣ **NotificationService**
- [ ] CRUD de base
- [ ] `List<NotificationDTO> getNotificationsNonLues(Long idResponsable)`
- [ ] `void marquerCommeLue(Long idNotification)`
- [ ] `NotificationDTO creerNotificationRupture(Long idProduit)`

#### 7️⃣ **HistoriqueVentesService**
- [ ] CRUD de base
- [ ] `List<HistoriqueVentesDTO> getVentesByPeriode(Date debut, Date fin)`
- [ ] `Double getChiffreAffairesPeriode(Date debut, Date fin)`

#### 8️⃣ **ProduitVentesService**
- [ ] CRUD de base
- [ ] `List<ProduitVentesDTO> getVentesByProduit(Long idProduit)`
- [ ] `List<ProduitVentesDTO> getVentesByDate(Date date)`

#### 9️⃣ **PrevisonDemandeService**
- [ ] CRUD de base
- [ ] `List<PrevisonDemandeDTO> getPrevisionsFutures()`

#### 🔟 **ProduitPrevisionService**
- [ ] CRUD de base
- [ ] `List<ProduitPrevisionDTO> getPrevisionsByProduit(Long idProduit)`

---

## PHASE 3 : GESTION DES EXCEPTIONS - 📅 Priorité HAUTE
**Durée estimée : 1-2 heures**

### Objectif :
Gérer proprement les erreurs et retourner des messages clairs.

### Tâches :
1. **Créer le package `exception`**
   ```
   src/main/java/com/MonprojetSup/MonprojetSup/exception/
   ```

2. **Créer les exceptions personnalisées :**
   - [ ] `ResourceNotFoundException` (404)
   - [ ] `BadRequestException` (400)
   - [ ] `DuplicateResourceException` (409)
   - [ ] `ErrorResponse` (classe pour formater les erreurs)

3. **Créer un GlobalExceptionHandler :**
   ```java
   @RestControllerAdvice
   public class GlobalExceptionHandler {
       @ExceptionHandler(ResourceNotFoundException.class)
       public ResponseEntity<ErrorResponse> handleNotFound(...)
       
       @ExceptionHandler(MethodArgumentNotValidException.class)
       public ResponseEntity<ErrorResponse> handleValidation(...)
   }
   ```

---

## PHASE 4 : CONTROLLERS - API REST - 📅 Priorité HAUTE
**Durée estimée : 3-4 heures**

### Objectif :
Créer les endpoints REST pour chaque ressource.

### Exemple : CategorieController
```java
@RestController
@RequestMapping("/api/categories")
public class CategorieController {
    
    @GetMapping
    public ResponseEntity<List<CategorieDTO>> getAll()
    
    @GetMapping("/{id}")
    public ResponseEntity<CategorieDTO> getById(@PathVariable Long id)
    
    @PostMapping
    public ResponseEntity<CategorieDTO> create(@Valid @RequestBody CategorieDTO dto)
    
    @PutMapping("/{id}")
    public ResponseEntity<CategorieDTO> update(@PathVariable Long id, @Valid @RequestBody CategorieDTO dto)
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
}
```

### Endpoints à créer pour CHAQUE Controller :
- [ ] GET /api/{resource} - Liste complète
- [ ] GET /api/{resource}/{id} - Par ID
- [ ] POST /api/{resource} - Créer
- [ ] PUT /api/{resource}/{id} - Modifier
- [ ] DELETE /api/{resource}/{id} - Supprimer

### Endpoints spécifiques supplémentaires :

**ProduitController :**
- [ ] GET /api/produits/categorie/{idCategorie}
- [ ] GET /api/produits/rupture
- [ ] PATCH /api/produits/{id}/stock

**CommandeController :**
- [ ] GET /api/commandes/fournisseur/{idFournisseur}
- [ ] GET /api/commandes/statut/{statut}
- [ ] POST /api/commandes/{id}/valider

**NotificationController :**
- [ ] GET /api/notifications/responsable/{id}/non-lues
- [ ] PATCH /api/notifications/{id}/lire

---

## PHASE 5 : TESTS - 📅 Priorité MOYENNE
**Durée estimée : 4-5 heures**

### Objectif :
Assurer la qualité du code avec des tests unitaires et d'intégration.

### Tâches :
1. **Tests Unitaires des Services** (avec Mockito)
   - [ ] CategorieServiceTest
   - [ ] ProduitServiceTest
   - [ ] FournisseurServiceTest
   - [ ] CommandeServiceTest
   - [ ] (... autres services)

2. **Tests d'Intégration des Controllers** (avec MockMvc)
   - [ ] CategorieControllerTest
   - [ ] ProduitControllerTest
   - [ ] (... autres controllers)

3. **Tests des Repositories** (avec @DataJpaTest)
   - [ ] Tester les méthodes personnalisées

---

## PHASE 6 : DOCUMENTATION API - 📅 Priorité MOYENNE
**Durée estimée : 1-2 heures**

### Objectif :
Documenter l'API avec Swagger/OpenAPI.

### Tâches :
1. **Ajouter des annotations Swagger sur les Controllers :**
   ```java
   @Tag(name = "Categories", description = "API de gestion des catégories")
   @Operation(summary = "Récupérer toutes les catégories")
   @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès")
   ```

2. **Configurer OpenAPI :**
   - [ ] Titre, description, version de l'API
   - [ ] Informations de contact
   - [ ] Licence

3. **Tester la documentation :**
   - [ ] Accéder à `http://localhost:8080/swagger-ui.html`
   - [ ] Vérifier que tous les endpoints sont documentés

---

## PHASE 7 : SÉCURITÉ (OPTIONNEL) - 📅 Priorité BASSE
**Durée estimée : 3-4 heures**

### Objectif :
Sécuriser l'API avec Spring Security et JWT.

### Tâches :
1. **Ajouter Spring Security au pom.xml**
2. **Créer les entités User et Role**
3. **Implémenter l'authentification JWT**
4. **Protéger les endpoints**
5. **Gérer les autorisations par rôle**

---

## PHASE 8 : FRONTEND (OPTIONNEL) - 📅 Priorité BASSE
**Durée estimée : 10-15 heures**

### Options :
1. **React + Axios**
2. **Vue.js**
3. **Angular**
4. **Thymeleaf** (plus simple, intégré à Spring)

### Pages à créer :
- [ ] Dashboard (statistiques)
- [ ] Gestion des produits
- [ ] Gestion des catégories
- [ ] Gestion des commandes
- [ ] Gestion des fournisseurs
- [ ] Notifications
- [ ] Historique des ventes

---

## 📝 CHECKLIST QUOTIDIENNE

### Jour 1 : Mappers & Exceptions
- [ ] Créer les 11 Mappers
- [ ] Créer le système de gestion des exceptions
- [ ] Tester la compilation

### Jour 2 : Services de base (CRUD simple)
- [ ] CategorieService (complet)
- [ ] ResponsableStocksService (complet)
- [ ] FournisseurService (complet)
- [ ] NotificationService (complet)

### Jour 3 : Services complexes
- [ ] ProduitService (avec logique métier)
- [ ] CommandeService (avec calculs)
- [ ] HistoriqueVentesService
- [ ] ProduitVentesService

### Jour 4 : Controllers
- [ ] Implémenter tous les Controllers
- [ ] Tester avec Postman ou curl

### Jour 5 : Tests
- [ ] Tests unitaires des Services
- [ ] Tests d'intégration des Controllers

### Jour 6 : Documentation & Finalisation
- [ ] Documentation Swagger
- [ ] README.md complet
- [ ] Déploiement (optionnel)

---

## 🔧 COMMANDES UTILES

### Compiler le projet :
```bash
./mvnw clean compile
```

### Lancer l'application :
```bash
./mvnw spring-boot:run
```

### Exécuter les tests :
```bash
./mvnw test
```

### Créer le JAR :
```bash
./mvnw clean package
```

### Vérifier la base de données (psql) :
```bash
psql -h localhost -U postgres -d superMarche
\dt  # Liste des tables
SELECT * FROM produits;
```

### Accéder à Swagger :
```
http://localhost:8080/swagger-ui.html
```

---

## 🚀 PROCHAINES ÉTAPES IMMÉDIATES

### À FAIRE MAINTENANT (Ordre de priorité) :

1. **Créer le package `mapper` et les 11 Mappers**
   - Commencer par CategorieMapper (le plus simple)
   - Puis ProduitMapper, FournisseurMapper, etc.

2. **Créer le système de gestion des exceptions**
   - ResourceNotFoundException
   - GlobalExceptionHandler

3. **Implémenter CategorieService (COMPLET)**
   - C'est le plus simple, bon pour commencer
   - Tester avec Postman après

4. **Implémenter CategorieController (COMPLET)**
   - Créer tous les endpoints REST
   - Tester chaque endpoint

5. **Répéter pour les autres entités**
   - Produits → Fournisseurs → Commandes → etc.

---

## 📚 RESSOURCES UTILES

### Documentation :
- Spring Boot : https://docs.spring.io/spring-boot/
- Spring Data JPA : https://docs.spring.io/spring-data/jpa/
- Jakarta Validation : https://jakarta.ee/specifications/bean-validation/
- Swagger/OpenAPI : https://springdoc.org/

### Tutoriels recommandés :
- CRUD REST API avec Spring Boot
- MapStruct pour les conversions DTO/Entity
- Exception Handling dans Spring Boot
- Tests avec JUnit 5 et Mockito

---

## ⚠️ POINTS D'ATTENTION

### Problèmes à éviter :
1. ❌ Ne pas oublier `@Transactional` sur les méthodes de Service qui modifient les données
2. ❌ Toujours valider les DTOs avec `@Valid` dans les Controllers
3. ❌ Ne jamais exposer les Entités directement dans l'API (utiliser les DTOs)
4. ❌ Gérer les relations bidirectionnelles pour éviter les boucles infinies JSON
5. ❌ Ne pas oublier de tester les cas d'erreur (NotFoundException, etc.)

### Bonnes pratiques :
1. ✅ Un Service = Une responsabilité
2. ✅ Utiliser les codes HTTP appropriés (200, 201, 404, 400, etc.)
3. ✅ Logger les opérations importantes
4. ✅ Commenter le code complexe
5. ✅ Nommer les variables et méthodes de façon explicite

---

## 🎯 OBJECTIF FINAL

### Application fonctionnelle avec :
- [x] Base de données PostgreSQL opérationnelle
- [x] Entités JPA avec contraintes
- [x] DTOs avec validation
- [ ] API REST complète et documentée
- [ ] Gestion des erreurs
- [ ] Tests unitaires
- [ ] Documentation Swagger
- [ ] (Optionnel) Sécurité JWT
- [ ] (Optionnel) Frontend

---

## 📞 AIDE & SUPPORT

Si vous bloquez sur une étape, posez-moi des questions sur :
- Comment créer un Mapper ?
- Comment implémenter la logique dans un Service ?
- Comment créer un endpoint REST ?
- Comment gérer les exceptions ?
- Comment tester mon code ?

**Bonne chance ! Vous avez déjà fait 40% du travail ! 🚀**

---

**Dernière mise à jour :** 27 Novembre 2025  
**Version :** 1.0

