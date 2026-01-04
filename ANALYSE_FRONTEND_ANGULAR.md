# 📊 ANALYSE COMPLÈTE DU BACKEND SPRING BOOT - PROPOSITION ARCHITECTURE ANGULAR

**Date d'analyse** : 18 décembre 2025  
**Projet** : MonprojetSup - Système de Gestion de Stocks  
**Version Backend** : Spring Boot 4.x avec Spring Security

---

## 📋 TABLE DES MATIÈRES

1. [Résumé des endpoints REST](#1-résumé-des-endpoints-rest)
2. [Rôles utilisateurs et permissions](#2-rôles-utilisateurs-et-permissions)
3. [Architecture Angular proposée](#3-architecture-angular-proposée)
4. [Modèles TypeScript](#4-modèles-typescript)
5. [Services Angular](#5-services-angular)
6. [Composants Angular](#6-composants-angular)
7. [Flux d'authentification](#7-flux-dauthentification)
8. [Navigation et menus](#8-navigation-et-menus)
9. [Bonnes pratiques Angular ↔ API REST](#9-bonnes-pratiques-angular--api-rest)
10. [Plan de développement](#10-plan-de-développement)

---

## 1. RÉSUMÉ DES ENDPOINTS REST

### 📂 Catégories (`/api/categories`) - **PUBLIC**

| Méthode | Endpoint | Description | Input | Output |
|---------|----------|-------------|-------|--------|
| `POST` | `/ajouterCategorie` | Créer une catégorie | `CategorieDTOSansDate` | `CategorieDTO` |
| `GET` | `/afficherCategorie` | Liste toutes les catégories | - | `List<CategorieDTO>` |
| `POST` | `/afficherCategorieParPage` | Pagination des catégories | `page`, `size` | `Page<CategorieDTO>` |
| `GET` | `/afficherCategorieParId/{NomCategorie}` | Recherche par nom | `NomCategorie` | `List<CategorieDTO>` |
| `DELETE` | `/supprimerCategorie/{idCategorie}` | Supprimer une catégorie | `idCategorie` | `String` |
| `PUT` | `/modifierCategorie/{idCategorie}` | Modifier une catégorie | `idCategorie`, `CategorieDTOSansDate` | `CategorieDTO` |
| `GET` | `/countCategories` | Compter les catégories | - | `Long` |
| `GET` | `/trierCategorieRecent` | Catégories récentes | - | `List<CategorieDTO>` |

### 📦 Produits (`/api/produit`) - **PUBLIC**

| Méthode | Endpoint | Description | Input | Output |
|---------|----------|-------------|-------|--------|
| `POST` | `/ajouterProduits` | Créer un produit | `ProduitDTO` | `ProduitDTOParametre` |
| `GET` | `/afficherProduits` | Liste tous les produits | - | `List<ProduitDTOParametre>` |
| `GET` | `/afficherProduitParId/{id}` | Produit par ID | `id` | `ProduitDTOParametre` |
| `PUT` | `/modifier/{id}` | Modifier un produit | `id`, `ProduitDTO` | `ProduitDTOParametre` |
| `DELETE` | `/supprimerProduit/{id}` | Supprimer un produit | `id` | `ProduitDTOParametre` |
| `POST` | `/pageProduit` | Pagination des produits | `page`, `size` | `List<ProduitDTOParametre>` |
| `GET` | `/countProducts` | Compter les produits | - | `Long` |

### 📈 Historique des ventes (`/api/historique-ventes`) - **PUBLIC**

| Méthode | Endpoint | Description | Input | Output |
|---------|----------|-------------|-------|--------|
| `POST` | `/ajouterHistoriqueVente` | Enregistrer une vente | `HistoriqueVentesDTO` | `HistoriqueVentesDTO2` |
| `GET` | `/obtenirTousLesHistoriquesVentes` | Liste toutes les ventes | - | `List<HistoriqueVentesDTO2>` |
| `GET` | `/obtenirHistoriqueVenteParId/{id}` | Vente par ID | `id` | `HistoriqueVentesDTO2` |
| `PUT` | `/modifierHistoriqueVente/{id}` | Modifier une vente | `id`, `HistoriqueVentesDTO` | `HistoriqueVentesDTO2` |
| `DELETE` | `/supprimerHistoriqueVente/{id}` | Supprimer une vente | `id` | `String` |
| `GET` | `/obtenirHistoriquesVentesParPage` | Pagination des ventes | `page`, `size` | `Page<HistoriqueVentesDTO2>` |
| `GET` | `/compterHistoriquesVentes` | Compter les ventes | - | `Long` |

### 🔮 Prévision de demande (`/api/prevision-demande`) - **PUBLIC**

| Méthode | Endpoint | Description | Input | Output |
|---------|----------|-------------|-------|--------|
| `POST` | `/ajouter` | Créer une prévision | `PrevisonDemandeDTO` | `PrevisionDemandeDTO2` |
| `GET` | `/obtenirToutesPrevisionsDemandes` | Liste toutes les prévisions | - | `List<PrevisionDemandeDTO2>` |
| `GET` | `/obtenirPrevisionDemandeParId/{id}` | Prévision par ID | `id` | `PrevisionDemandeDTO2` |
| `PUT` | `/modifier/{id}` | Modifier une prévision | `id`, `PrevisonDemandeDTO` | `PrevisonDemandeDTO` |
| `DELETE` | `/supprimer/{id}` | Supprimer une prévision | `id` | `String` |
| `POST` | `/page` | Pagination des prévisions | `page`, `size` | `Page<PrevisionDemandeDTO2>` |

### 🏭 Fournisseurs (`/api/fournisseurs`) - **PROTÉGÉ (ADMIN, FOURNISSEUR)**

| Méthode | Endpoint | Description | Accès | Input | Output |
|---------|----------|-------------|-------|-------|--------|
| `POST` | `/ajouter` | Créer un fournisseur avec compte | **PUBLIC** | `FournisseurDTO2` | `FournisseurDTO` |
| `GET` | `/all` | Liste tous les fournisseurs | ADMIN, FOURNISSEUR | - | `List<FournisseurDTO>` |
| `GET` | `/{id}` | Fournisseur par ID | ADMIN, FOURNISSEUR | `id` | `FournisseurDTO` |
| `PUT` | `/modifier/{id}` | Modifier un fournisseur | ADMIN, FOURNISSEUR | `id`, `FournisseurDTO` | `FournisseurDTO` |
| `DELETE` | `/supprimer/{id}` | Supprimer un fournisseur | ADMIN, FOURNISSEUR | `id` | `String` |
| `POST` | `/page` | Pagination des fournisseurs | ADMIN, FOURNISSEUR | `page`, `size` | `List<FournisseurDTO>` |
| `GET` | `/count` | Compter les fournisseurs | ADMIN, FOURNISSEUR | - | `Long` |

### 👷 Responsables Stock (`/api/responsable-stocks`) - **PROTÉGÉ (ADMIN, RESPONSABLE_STOCK)**

| Méthode | Endpoint | Description | Accès | Input | Output |
|---------|----------|-------------|-------|-------|--------|
| `POST` | `/ajouter` | Créer un responsable stock | **PUBLIC** | `ResponsableStocksDTO` | `ResponsableStocksDTO` |
| `GET` | `/all` | Liste tous les responsables | ADMIN, RESPONSABLE_STOCK | - | `List<ResponsableStocksDTO>` |
| `GET` | `/{id}` | Responsable par ID | ADMIN, RESPONSABLE_STOCK | `id` | `ResponsableStocksDTO` |
| `PUT` | `/modifier/{id}` | Modifier un responsable | ADMIN, RESPONSABLE_STOCK | `id`, `ResponsableStocksDTO` | `ResponsableStocksDTO` |
| `DELETE` | `/supprimer/{id}` | Supprimer un responsable | ADMIN, RESPONSABLE_STOCK | `id` | `String` |
| `POST` | `/page` | Pagination | ADMIN, RESPONSABLE_STOCK | `page`, `size` | `List<ResponsableStocksDTO>` |
| `GET` | `/count` | Compter | ADMIN, RESPONSABLE_STOCK | - | `Long` |

### 📋 Commandes (`/api/commandes`) - **PROTÉGÉ (AUTH REQUIRED)**

| Méthode | Endpoint | Description | Input | Output |
|---------|----------|-------------|-------|--------|
| `POST` | `/ajouter` | Créer une commande | `CommandeDTO` | `CommandeDTO2` |
| `GET` | `/all` | Liste toutes les commandes | - | `List<CommandeDTO2>` |
| `GET` | `/{id}` | Commande par ID | `id` | `CommandeDTO2` |
| `PUT` | `/modifier/{id}` | Modifier une commande | `id`, `CommandeDTO` | `CommandeDTO2` |
| `DELETE` | `/supprimer/{id}` | Supprimer une commande | `id` | `String` |
| `POST` | `/page` | Pagination | `page`, `size` | `List<CommandeDTO2>` |
| `GET` | `/count` | Compter | - | `Long` |

### 📊 Produit-Prévision (`/api/produit-prevision`) - **PROTÉGÉ (AUTH REQUIRED)**

| Méthode | Endpoint | Description | Input | Output |
|---------|----------|-------------|-------|--------|
| `POST` | `/create` | Créer une liaison | `ProduitPrevisionDTO` | `ProduitPrevisionDTO2` |
| `GET` | `/all` | Liste toutes les liaisons | - | `List<ProduitPrevisionDTO2>` |
| `GET` | `/{id}` | Liaison par ID | `id` | `ProduitPrevisionDTO2` |
| `PUT` | `/update/{id}` | Modifier | `id`, `ProduitPrevisionDTO` | `ProduitPrevisionDTO2` |
| `DELETE` | `/delete/{id}` | Supprimer | `id` | `ProduitPrevisionDTO2` |
| `GET` | `/page` | Pagination | `page`, `size` | `List<ProduitPrevisionDTO2>` |

---

## 2. RÔLES UTILISATEURS ET PERMISSIONS

### 🎭 Rôles définis

```typescript
enum Role {
  USER = 'USER',
  ADMIN = 'ADMIN',
  FOURNISSEUR = 'FOURNISSEUR',
  RESPONSABLE_STOCK = 'RESPONSABLE_STOCK'
}
```

### 📊 Matrice des permissions

| Fonctionnalité | PUBLIC | USER | FOURNISSEUR | RESPONSABLE_STOCK | ADMIN |
|----------------|--------|------|-------------|-------------------|-------|
| **Catégories** | ✅ CRUD | ✅ | ✅ | ✅ | ✅ |
| **Produits** | ✅ CRUD | ✅ | ✅ | ✅ | ✅ |
| **Historique Ventes** | ✅ CRUD | ✅ | ✅ | ✅ | ✅ |
| **Prévision Demande** | ✅ CRUD | ✅ | ✅ | ✅ | ✅ |
| **Inscription Fournisseur** | ✅ | ✅ | ✅ | ✅ | ✅ |
| **Gestion Fournisseurs** | ❌ | ❌ | ✅ | ❌ | ✅ |
| **Inscription Resp. Stock** | ✅ | ✅ | ✅ | ✅ | ✅ |
| **Gestion Resp. Stock** | ❌ | ❌ | ❌ | ✅ | ✅ |
| **Commandes** | ❌ | ✅ | ✅ | ✅ | ✅ |
| **Produit-Prévision** | ❌ | ✅ | ✅ | ✅ | ✅ |
| **Gestion Users** | ❌ | ✅ | ❌ | ❌ | ✅ |

---

## 3. ARCHITECTURE ANGULAR PROPOSÉE

### 📁 Structure du projet

```
src/
├── app/
│   ├── core/                          # Services singleton, guards, interceptors
│   │   ├── services/
│   │   │   ├── auth.service.ts
│   │   │   ├── http-error.interceptor.ts
│   │   │   └── storage.service.ts
│   │   ├── guards/
│   │   │   ├── auth.guard.ts
│   │   │   ├── role.guard.ts
│   │   │   └── no-auth.guard.ts
│   │   ├── interceptors/
│   │   │   ├── auth.interceptor.ts
│   │   │   └── error.interceptor.ts
│   │   └── core.module.ts
│   │
│   ├── shared/                        # Composants/pipes/directives réutilisables
│   │   ├── components/
│   │   │   ├── navbar/
│   │   │   ├── sidebar/
│   │   │   ├── footer/
│   │   │   ├── loading-spinner/
│   │   │   ├── confirm-dialog/
│   │   │   ├── pagination/
│   │   │   └── data-table/
│   │   ├── pipes/
│   │   │   ├── date-format.pipe.ts
│   │   │   └── currency-format.pipe.ts
│   │   ├── directives/
│   │   │   └── has-role.directive.ts
│   │   └── shared.module.ts
│   │
│   ├── features/                      # Modules fonctionnels (lazy-loaded)
│   │   ├── auth/
│   │   │   ├── pages/
│   │   │   │   ├── login/
│   │   │   │   ├── register-fournisseur/
│   │   │   │   └── register-responsable/
│   │   │   ├── services/
│   │   │   │   └── auth.service.ts
│   │   │   └── auth.routes.ts
│   │   │
│   │   ├── dashboard/
│   │   │   ├── pages/
│   │   │   │   ├── dashboard-home/
│   │   │   │   ├── dashboard-admin/
│   │   │   │   ├── dashboard-fournisseur/
│   │   │   │   └── dashboard-responsable/
│   │   │   └── dashboard.routes.ts
│   │   │
│   │   ├── categories/
│   │   │   ├── pages/
│   │   │   │   ├── category-list/
│   │   │   │   ├── category-form/
│   │   │   │   └── category-detail/
│   │   │   ├── services/
│   │   │   │   └── category.service.ts
│   │   │   └── categories.routes.ts
│   │   │
│   │   ├── produits/
│   │   │   ├── pages/
│   │   │   │   ├── product-list/
│   │   │   │   ├── product-form/
│   │   │   │   └── product-detail/
│   │   │   ├── services/
│   │   │   │   └── product.service.ts
│   │   │   └── produits.routes.ts
│   │   │
│   │   ├── ventes/
│   │   │   ├── pages/
│   │   │   │   ├── vente-list/
│   │   │   │   ├── vente-form/
│   │   │   │   └── vente-stats/
│   │   │   ├── services/
│   │   │   │   └── vente.service.ts
│   │   │   └── ventes.routes.ts
│   │   │
│   │   ├── previsions/
│   │   │   ├── pages/
│   │   │   │   ├── prevision-list/
│   │   │   │   ├── prevision-form/
│   │   │   │   └── prevision-analyse/
│   │   │   ├── services/
│   │   │   │   └── prevision.service.ts
│   │   │   └── previsions.routes.ts
│   │   │
│   │   ├── fournisseurs/
│   │   │   ├── pages/
│   │   │   │   ├── fournisseur-list/
│   │   │   │   ├── fournisseur-form/
│   │   │   │   └── fournisseur-profile/
│   │   │   ├── services/
│   │   │   │   └── fournisseur.service.ts
│   │   │   └── fournisseurs.routes.ts
│   │   │
│   │   ├── responsables/
│   │   │   ├── pages/
│   │   │   │   ├── responsable-list/
│   │   │   │   ├── responsable-form/
│   │   │   │   └── responsable-profile/
│   │   │   ├── services/
│   │   │   │   └── responsable.service.ts
│   │   │   └── responsables.routes.ts
│   │   │
│   │   └── commandes/
│   │       ├── pages/
│   │       │   ├── commande-list/
│   │       │   ├── commande-form/
│   │       │   └── commande-detail/
│   │       ├── services/
│   │       │   └── commande.service.ts
│   │       └── commandes.routes.ts
│   │
│   ├── models/                        # Interfaces TypeScript
│   │   ├── category.model.ts
│   │   ├── product.model.ts
│   │   ├── vente.model.ts
│   │   ├── prevision.model.ts
│   │   ├── fournisseur.model.ts
│   │   ├── responsable.model.ts
│   │   ├── commande.model.ts
│   │   ├── user.model.ts
│   │   └── api-response.model.ts
│   │
│   ├── app.component.ts
│   ├── app.config.ts
│   └── app.routes.ts
│
├── environments/
│   ├── environment.ts
│   └── environment.prod.ts
│
└── assets/
    ├── images/
    └── styles/
```

---

## 4. MODÈLES TYPESCRIPT

### 📄 `models/user.model.ts`

```typescript
export enum Role {
  USER = 'USER',
  ADMIN = 'ADMIN',
  FOURNISSEUR = 'FOURNISSEUR',
  RESPONSABLE_STOCK = 'RESPONSABLE_STOCK'
}

export interface User {
  id?: number;
  username: string;
  password?: string;
  role: Role;
  nom: string;
  prenom: string;
  email: string;
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface AuthResponse {
  user: User;
  token?: string; // Si JWT est implémenté
}
```

### 📄 `models/category.model.ts`

```typescript
export interface CategorieDTO {
  nomCategorie: string;
  dateCreation?: string;
}

export interface CategorieDTOSansDate {
  nomCategorie: string;
}
```

### 📄 `models/product.model.ts`

```typescript
// Input DTO pour création/modification
export interface ProduitDTO {
  nomProduit: string;
  descriptionProduit?: string;
  prixProduit: number;
  quantiteEnStock: number;
  seuilReapprovisionnement: number;
  idCategorie?: number;
}

// Output DTO avec détails catégorie
export interface ProduitDTOParametre {
  nomProduit: string;
  descriptionProduit?: string;
  prixProduit: number;
  quantiteEnStock: number;
  seuilReapprovisionnement: number;
  nomCategorie?: string;
  dateCreation?: string;
}
```

### 📄 `models/vente.model.ts`

```typescript
// Input DTO
export interface HistoriqueVentesDTO {
  quantiteVendue: number;
  dateVente: string; // Format ISO date
  idProduit: number;
}

// Output DTO avec détails produit
export interface HistoriqueVentesDTO2 {
  quantiteVendue: number;
  dateVente: string;
  nomProduit?: string;
  descriptionProduit?: string;
  prixProduit?: number;
  quantiteEnStock?: number;
  seuilReapprovisionnement?: number;
  nomCategorie?: string;
  dateCreation?: string;
}
```

### 📄 `models/prevision.model.ts`

```typescript
export interface PrevisonDemandeDTO {
  // Définir selon le DTO backend réel
  idProduit?: number;
  quantitePrevue?: number;
  datePrevision?: string;
}

export interface PrevisionDemandeDTO2 {
  // Output avec détails
  quantitePrevue?: number;
  datePrevision?: string;
  nomProduit?: string;
  // ... autres champs
}
```

### 📄 `models/fournisseur.model.ts`

```typescript
// Input DTO pour inscription
export interface FournisseurDTO2 {
  username: string;
  password: string;
  nom: string;
  prenom: string;
  email: string;
  nomFournisseur: string;
  contactFournisseur: string;
  adresseFournisseur?: string;
  dateLivraison?: string;
  statutFournisseur?: string;
}

// Output/Update DTO
export interface FournisseurDTO {
  idFournisseur?: number;
  nom?: string;
  prenom?: string;
  email?: string;
  username?: string;
  nomFournisseur: string;
  contactFournisseur: string;
  adresseFournisseur?: string;
  dateLivraison?: string;
  statutFournisseur?: string;
}
```

### 📄 `models/responsable.model.ts`

```typescript
export interface ResponsableStocksDTO {
  idResponsable?: number;
  username: string;
  password?: string;
  nom: string;
  prenom: string;
  email: string;
}
```

### 📄 `models/commande.model.ts`

```typescript
// Input DTO
export interface CommandeDTO {
  idCommande: number;
  idProduit?: number;
  statutCommande?: string;
  idFournisseur?: number;
  idResponsableAchat?: number;
  quantiteCommande: number;
  unitaireCommande: number;
}

// Output DTO avec détails
export interface CommandeDTO2 {
  nomProduit?: string;
  nomFournisseur?: string;
  emailFournisseur?: string;
  nomResponsableAchat?: string;
  quantiteCommande: number;
  unitaireCommande: number;
}
```

### 📄 `models/api-response.model.ts`

```typescript
export interface ApiError {
  message: string;
  type?: string;
  status: number;
  errors?: string[];
}

export interface Page<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
  first: boolean;
  last: boolean;
}
```

---

## 5. SERVICES ANGULAR

### 📄 `core/services/api.service.ts` (Service de base)

```typescript
import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ApiService {
  protected http = inject(HttpClient);
  protected baseUrl = environment.apiUrl;

  protected get<T>(endpoint: string, params?: HttpParams): Observable<T> {
    return this.http.get<T>(`${this.baseUrl}${endpoint}`, { params });
  }

  protected post<T>(endpoint: string, body: any): Observable<T> {
    return this.http.post<T>(`${this.baseUrl}${endpoint}`, body);
  }

  protected put<T>(endpoint: string, body: any): Observable<T> {
    return this.http.put<T>(`${this.baseUrl}${endpoint}`, body);
  }

  protected delete<T>(endpoint: string): Observable<T> {
    return this.http.delete<T>(`${this.baseUrl}${endpoint}`);
  }
}
```

### 📄 `features/categories/services/category.service.ts`

```typescript
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiService } from '../../../core/services/api.service';
import { CategorieDTO, CategorieDTOSansDate } from '../../../models/category.model';
import { Page } from '../../../models/api-response.model';
import { HttpParams } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class CategoryService extends ApiService {
  private endpoint = '/api/categories';

  // Créer une catégorie
  createCategory(dto: CategorieDTOSansDate): Observable<CategorieDTO> {
    return this.post<CategorieDTO>(`${this.endpoint}/ajouterCategorie`, dto);
  }

  // Lister toutes les catégories
  getAllCategories(): Observable<CategorieDTO[]> {
    return this.get<CategorieDTO[]>(`${this.endpoint}/afficherCategorie`);
  }

  // Pagination
  getCategoriesByPage(page: number, size: number): Observable<Page<CategorieDTO>> {
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());
    return this.post<Page<CategorieDTO>>(`${this.endpoint}/afficherCategorieParPage`, null);
  }

  // Recherche par nom
  searchByName(nomCategorie: string): Observable<CategorieDTO[]> {
    return this.get<CategorieDTO[]>(`${this.endpoint}/afficherCategorieParId/${nomCategorie}`);
  }

  // Modifier
  updateCategory(id: number, dto: CategorieDTOSansDate): Observable<CategorieDTO> {
    return this.put<CategorieDTO>(`${this.endpoint}/modifierCategorie/${id}`, dto);
  }

  // Supprimer
  deleteCategory(id: number): Observable<string> {
    return this.delete<string>(`${this.endpoint}/supprimerCategorie/${id}`);
  }

  // Compter
  countCategories(): Observable<number> {
    return this.get<number>(`${this.endpoint}/countCategories`);
  }

  // Récentes
  getRecentCategories(): Observable<CategorieDTO[]> {
    return this.get<CategorieDTO[]>(`${this.endpoint}/trierCategorieRecent`);
  }
}
```

### 📄 `features/auth/services/auth.service.ts`

```typescript
import { Injectable, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, tap, BehaviorSubject } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { User, Role, LoginRequest } from '../../../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private http = inject(HttpClient);
  private router = inject(Router);
  
  private currentUserSubject = new BehaviorSubject<User | null>(null);
  currentUser$ = this.currentUserSubject.asObservable();
  
  isAuthenticated = signal(false);

  constructor() {
    this.loadUserFromStorage();
  }

  private loadUserFromStorage(): void {
    const userJson = localStorage.getItem('currentUser');
    if (userJson) {
      const user = JSON.parse(userJson);
      this.currentUserSubject.next(user);
      this.isAuthenticated.set(true);
    }
  }

  // Login avec form-based authentication (Spring Security par défaut)
  login(credentials: LoginRequest): Observable<any> {
    const formData = new FormData();
    formData.append('username', credentials.username);
    formData.append('password', credentials.password);
    
    return this.http.post(`${environment.apiUrl}/login`, formData, {
      withCredentials: true // Important pour les cookies de session
    }).pipe(
      tap(() => {
        // Après login réussi, récupérer les infos utilisateur
        this.getCurrentUser();
      })
    );
  }

  // Inscription fournisseur
  registerFournisseur(dto: any): Observable<any> {
    return this.http.post(`${environment.apiUrl}/api/fournisseurs/ajouter`, dto);
  }

  // Inscription responsable stock
  registerResponsable(dto: any): Observable<any> {
    return this.http.post(`${environment.apiUrl}/api/responsable-stocks/ajouter`, dto);
  }

  logout(): void {
    this.http.post(`${environment.apiUrl}/logout`, {}, { withCredentials: true })
      .subscribe({
        complete: () => {
          localStorage.removeItem('currentUser');
          this.currentUserSubject.next(null);
          this.isAuthenticated.set(false);
          this.router.navigate(['/auth/login']);
        }
      });
  }

  getCurrentUser(): User | null {
    return this.currentUserSubject.value;
  }

  hasRole(role: Role): boolean {
    const user = this.getCurrentUser();
    return user?.role === role;
  }

  hasAnyRole(roles: Role[]): boolean {
    const user = this.getCurrentUser();
    return user ? roles.includes(user.role) : false;
  }
}
```

---

## 6. COMPOSANTS ANGULAR

### 📄 Pages principales par module

#### **Auth Module**
- `LoginComponent` - Formulaire de connexion
- `RegisterFournisseurComponent` - Inscription fournisseur
- `RegisterResponsableComponent` - Inscription responsable stock

#### **Dashboard Module**
- `DashboardHomeComponent` - Tableau de bord général avec KPIs
- `DashboardAdminComponent` - Vue admin avec stats globales
- `DashboardFournisseurComponent` - Vue fournisseur
- `DashboardResponsableComponent` - Vue responsable stock

#### **Categories Module**
- `CategoryListComponent` - Liste avec pagination et recherche
- `CategoryFormComponent` - Formulaire création/édition
- `CategoryDetailComponent` - Vue détaillée

#### **Produits Module**
- `ProductListComponent` - Liste avec filtres
- `ProductFormComponent` - Formulaire avec sélection catégorie
- `ProductDetailComponent` - Vue détaillée avec alertes stock

#### **Ventes Module**
- `VenteListComponent` - Historique des ventes
- `VenteFormComponent` - Enregistrement d'une vente
- `VenteStatsComponent` - Statistiques et graphiques

#### **Commandes Module**
- `CommandeListComponent` - Liste des commandes
- `CommandeFormComponent` - Création de commande
- `CommandeDetailComponent` - Suivi commande

---

## 7. FLUX D'AUTHENTIFICATION

### 🔐 Diagramme du flux

```
┌─────────────────────────────────────────────────────────────────┐
│                    FLUX D'AUTHENTIFICATION                       │
└─────────────────────────────────────────────────────────────────┘

1. ACCÈS NON AUTHENTIFIÉ
   ┌──────────┐    Requête    ┌──────────┐   401/302   ┌──────────┐
   │  User    │ ──────────────▶│  API     │ ──────────▶│  Login   │
   │ (Angular)│               │  Backend │             │  Page    │
   └──────────┘               └──────────┘             └──────────┘

2. LOGIN (Form-based - Spring Security)
   ┌──────────┐  POST /login  ┌──────────┐   Cookie    ┌──────────┐
   │  Login   │ ──────────────▶│  Spring  │ ──────────▶│  Session │
   │  Form    │  (form-data)  │ Security │  JSESSIONID│  Created │
   └──────────┘               └──────────┘             └──────────┘

3. REQUÊTES AUTHENTIFIÉES
   ┌──────────┐    Cookie     ┌──────────┐    200     ┌──────────┐
   │  Angular │ ──────────────▶│   API    │ ──────────▶│  Data    │
   │  App     │  JSESSIONID   │  Backend │            │  JSON    │
   └──────────┘               └──────────┘             └──────────┘

4. LOGOUT
   ┌──────────┐  POST /logout ┌──────────┐   Clear    ┌──────────┐
   │  User    │ ──────────────▶│  Spring  │ ──────────▶│  Session │
   │ (Angular)│               │ Security │   Cookie   │ Destroyed│
   └──────────┘               └──────────┘             └──────────┘
```

### 📄 Auth Interceptor

```typescript
// core/interceptors/auth.interceptor.ts
import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  // Ajouter withCredentials pour envoyer les cookies de session
  const authReq = req.clone({
    withCredentials: true
  });
  return next(authReq);
};
```

### 📄 Auth Guard

```typescript
// core/guards/auth.guard.ts
import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../../features/auth/services/auth.service';

export const authGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.isAuthenticated()) {
    return true;
  }
  
  router.navigate(['/auth/login'], { 
    queryParams: { returnUrl: state.url } 
  });
  return false;
};
```

### 📄 Role Guard

```typescript
// core/guards/role.guard.ts
import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../../features/auth/services/auth.service';
import { Role } from '../../models/user.model';

export const roleGuard = (allowedRoles: Role[]): CanActivateFn => {
  return (route, state) => {
    const authService = inject(AuthService);
    const router = inject(Router);

    if (authService.hasAnyRole(allowedRoles)) {
      return true;
    }

    router.navigate(['/unauthorized']);
    return false;
  };
};
```

---

## 8. NAVIGATION ET MENUS

### 🗂️ Structure de navigation

```typescript
// Définition des menus par rôle
export const MENU_ITEMS = {
  public: [
    { label: 'Accueil', icon: 'home', route: '/' },
    { label: 'Catégories', icon: 'category', route: '/categories' },
    { label: 'Produits', icon: 'inventory', route: '/produits' },
    { label: 'Historique Ventes', icon: 'trending_up', route: '/ventes' },
    { label: 'Prévisions', icon: 'analytics', route: '/previsions' }
  ],
  
  authenticated: [
    { label: 'Tableau de bord', icon: 'dashboard', route: '/dashboard' },
    { label: 'Commandes', icon: 'shopping_cart', route: '/commandes' }
  ],
  
  fournisseur: [
    { label: 'Mon Profil', icon: 'person', route: '/fournisseurs/profil' },
    { label: 'Mes Commandes', icon: 'list_alt', route: '/fournisseurs/commandes' }
  ],
  
  responsable: [
    { label: 'Gestion Stock', icon: 'warehouse', route: '/stock' },
    { label: 'Alertes', icon: 'notification_important', route: '/alertes' }
  ],
  
  admin: [
    { label: 'Utilisateurs', icon: 'people', route: '/admin/users' },
    { label: 'Fournisseurs', icon: 'business', route: '/admin/fournisseurs' },
    { label: 'Responsables', icon: 'engineering', route: '/admin/responsables' },
    { label: 'Rapports', icon: 'assessment', route: '/admin/rapports' }
  ]
};
```

### 🖼️ Layout principal

```
┌─────────────────────────────────────────────────────────────────┐
│                         NAVBAR                                   │
│  [Logo]  Catégories  Produits  Ventes  [🔔] [👤 User ▼]         │
├─────────────┬───────────────────────────────────────────────────┤
│             │                                                    │
│   SIDEBAR   │              MAIN CONTENT                         │
│             │                                                    │
│ 📊 Dashboard│    ┌─────────────────────────────────────────┐    │
│ 📦 Produits │    │                                         │    │
│ 🏷️ Catégories│    │           Page Content                 │    │
│ 📈 Ventes   │    │                                         │    │
│ 🔮 Prévisions│    │                                         │    │
│ 📋 Commandes│    └─────────────────────────────────────────┘    │
│             │                                                    │
│ ⚙️ Paramètres│                                                   │
│             │                                                    │
├─────────────┴───────────────────────────────────────────────────┤
│                         FOOTER                                   │
│           © 2025 MonprojetSup - Gestion de Stocks               │
└─────────────────────────────────────────────────────────────────┘
```

---

## 9. BONNES PRATIQUES ANGULAR ↔ API REST

### ✅ Configuration HTTP

```typescript
// app.config.ts
import { ApplicationConfig, provideZoneChangeDetection } from '@angular/core';
import { provideRouter, withViewTransitions } from '@angular/router';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { routes } from './app.routes';
import { authInterceptor } from './core/interceptors/auth.interceptor';
import { errorInterceptor } from './core/interceptors/error.interceptor';

export const appConfig: ApplicationConfig = {
  providers: [
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes, withViewTransitions()),
    provideHttpClient(
      withInterceptors([authInterceptor, errorInterceptor])
    )
  ]
};
```

### ✅ Error Interceptor

```typescript
// core/interceptors/error.interceptor.ts
import { HttpInterceptorFn, HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, throwError } from 'rxjs';
import { Router } from '@angular/router';
import { NotificationService } from '../services/notification.service';

export const errorInterceptor: HttpInterceptorFn = (req, next) => {
  const router = inject(Router);
  const notification = inject(NotificationService);

  return next(req).pipe(
    catchError((error: HttpErrorResponse) => {
      let errorMessage = 'Une erreur est survenue';

      if (error.error instanceof ErrorEvent) {
        // Erreur côté client
        errorMessage = error.error.message;
      } else {
        // Erreur côté serveur
        switch (error.status) {
          case 400:
            errorMessage = error.error?.message || 'Requête invalide';
            if (error.error?.errors) {
              errorMessage = error.error.errors.join('\n');
            }
            break;
          case 401:
            errorMessage = 'Session expirée. Veuillez vous reconnecter.';
            router.navigate(['/auth/login']);
            break;
          case 403:
            errorMessage = 'Accès non autorisé';
            router.navigate(['/unauthorized']);
            break;
          case 404:
            errorMessage = error.error?.message || 'Ressource non trouvée';
            break;
          case 500:
            errorMessage = 'Erreur interne du serveur';
            break;
        }
      }

      notification.showError(errorMessage);
      return throwError(() => error);
    })
  );
};
```

### ✅ Service générique CRUD

```typescript
// core/services/crud.service.ts
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Page } from '../../models/api-response.model';
import { environment } from '../../../environments/environment';

export abstract class CrudService<T, CreateDTO = T, UpdateDTO = T> {
  protected abstract endpoint: string;

  constructor(protected http: HttpClient) {}

  protected get baseUrl(): string {
    return `${environment.apiUrl}${this.endpoint}`;
  }

  getAll(): Observable<T[]> {
    return this.http.get<T[]>(`${this.baseUrl}/all`);
  }

  getById(id: number): Observable<T> {
    return this.http.get<T>(`${this.baseUrl}/${id}`);
  }

  create(dto: CreateDTO): Observable<T> {
    return this.http.post<T>(`${this.baseUrl}/ajouter`, dto);
  }

  update(id: number, dto: UpdateDTO): Observable<T> {
    return this.http.put<T>(`${this.baseUrl}/modifier/${id}`, dto);
  }

  delete(id: number): Observable<string> {
    return this.http.delete<string>(`${this.baseUrl}/supprimer/${id}`);
  }

  getPage(page: number, size: number): Observable<T[]> {
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());
    return this.http.post<T[]>(`${this.baseUrl}/page`, null, { params });
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.baseUrl}/count`);
  }
}
```

### ✅ Environment configuration

```typescript
// environments/environment.ts
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080',
  appName: 'MonprojetSup',
  version: '1.0.0'
};

// environments/environment.prod.ts
export const environment = {
  production: true,
  apiUrl: 'https://api.monprojetsup.com',
  appName: 'MonprojetSup',
  version: '1.0.0'
};
```

---

## 10. PLAN DE DÉVELOPPEMENT

### 📅 Phase 1 : Foundation (Semaine 1-2)

| Tâche | Durée | Description |
|-------|-------|-------------|
| Setup projet Angular | 2h | `ng new monprojetsup-frontend --standalone --style=scss` |
| Configuration environnements | 1h | Dev/Prod configs |
| Core module (interceptors, guards) | 4h | Auth, Error interceptors |
| Shared module (composants communs) | 6h | Navbar, Sidebar, Footer, Loading |
| Modèles TypeScript | 2h | Interfaces basées sur DTOs |
| Service de base (ApiService) | 2h | Service générique HTTP |

### 📅 Phase 2 : Authentification (Semaine 2-3)

| Tâche | Durée | Description |
|-------|-------|-------------|
| AuthService | 4h | Login, Logout, Session management |
| Login page | 4h | Formulaire + validation |
| Register Fournisseur page | 4h | Formulaire inscription |
| Register Responsable page | 3h | Formulaire inscription |
| Auth guards | 2h | AuthGuard, RoleGuard |
| Routing protégé | 2h | Configuration routes sécurisées |

### 📅 Phase 3 : Modules publics (Semaine 3-4)

| Tâche | Durée | Description |
|-------|-------|-------------|
| Categories module | 6h | List, Form, Detail, Service |
| Produits module | 8h | List, Form, Detail, Service + filtres |
| Historique Ventes module | 6h | List, Form, Stats, Service |
| Prévisions module | 6h | List, Form, Analyse, Service |

### 📅 Phase 4 : Modules protégés (Semaine 5-6)

| Tâche | Durée | Description |
|-------|-------|-------------|
| Dashboard module | 8h | KPIs, Charts, Stats par rôle |
| Commandes module | 8h | List, Form, Detail, Service |
| Fournisseurs module | 6h | Gestion complète |
| Responsables module | 6h | Gestion complète |

### 📅 Phase 5 : Polish & Deploy (Semaine 7)

| Tâche | Durée | Description |
|-------|-------|-------------|
| Tests unitaires | 8h | Services + Composants critiques |
| Responsive design | 4h | Mobile-first adjustments |
| Error handling global | 2h | Pages 404, 403, 500 |
| Performance optimization | 4h | Lazy loading, OnPush |
| Documentation | 2h | README, Guide déploiement |
| Build production | 2h | Optimization, Deploy |

---

## 📊 RÉSUMÉ TECHNIQUE

### Technologies recommandées

| Catégorie | Technologie | Version |
|-----------|-------------|---------|
| Framework | Angular | 17+ (standalone) |
| UI Library | Angular Material / PrimeNG | Latest |
| State Management | RxJS + Services | Built-in |
| Forms | Reactive Forms | Built-in |
| Charts | Chart.js / ng2-charts | Latest |
| Icons | Material Icons | Latest |
| HTTP | HttpClient | Built-in |
| Routing | Angular Router | Built-in |

### Commandes de démarrage

```bash
# Créer le projet
ng new monprojetsup-frontend --standalone --style=scss --routing

# Ajouter Angular Material
ng add @angular/material

# Générer les modules
ng g c features/auth/pages/login --standalone
ng g c features/categories/pages/category-list --standalone
ng g s features/categories/services/category

# Lancer en développement
ng serve --proxy-config proxy.conf.json
```

### Proxy configuration (développement)

```json
// proxy.conf.json
{
  "/api": {
    "target": "http://localhost:8080",
    "secure": false,
    "changeOrigin": true
  },
  "/login": {
    "target": "http://localhost:8080",
    "secure": false,
    "changeOrigin": true
  },
  "/logout": {
    "target": "http://localhost:8080",
    "secure": false,
    "changeOrigin": true
  }
}
```

---

**Document généré le** : 18 décembre 2025  
**Auteur** : Analyse automatique du backend Spring Boot  
**Statut** : ✅ Complet - Prêt pour implémentation

