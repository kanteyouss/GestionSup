# 🔐 GUIDE COMPLET - SYSTÈME D'AUTHENTIFICATION ANGULAR

**Projet** : MonprojetSup - Gestion de Stocks  
**Backend** : Spring Boot + Spring Security (Form Login)  
**Frontend** : Angular 17+ (Standalone Components)  
**Date** : 22 Décembre 2025

---

## 📋 TABLE DES MATIÈRES

1. [Vue d'ensemble du système](#1-vue-densemble-du-système)
2. [Structure des fichiers](#2-structure-des-fichiers)
3. [Modèles TypeScript](#3-modèles-typescript)
4. [Service d'authentification](#4-service-dauthentification)
5. [Composant Login](#5-composant-login)
6. [Composant Register](#6-composant-register)
7. [Guard de protection des routes](#7-guard-de-protection-des-routes)
8. [Intercepteur HTTP](#8-intercepteur-http)
9. [Configuration de l'application](#9-configuration-de-lapplication)
10. [Fichiers de styles](#10-fichiers-de-styles)
11. [Instructions de déploiement](#11-instructions-de-déploiement)

---

## 1. VUE D'ENSEMBLE DU SYSTÈME

### 🔍 Analyse du Backend

D'après l'analyse du backend Spring Boot, voici ce qui est configuré :

**Spring Security** :
- Type d'authentification : **Form Login** (pas de JWT)
- Session-based authentication
- CSRF désactivé
- Routes publiques : `/api/categories/**`, `/api/produit/**`, `/api/historique-ventes/**`, `/api/prevision-demande/**`
- Routes d'inscription publiques : `/api/fournisseurs/ajouter`, `/api/responsable-stocks/ajouter`
- Login par défaut : `/login` (POST)
- Redirection après login : `/swagger-ui.html`

**Rôles disponibles** :
- `USER` - Utilisateur standard
- `ADMIN` - Administrateur système
- `FOURNISSEUR` - Fournisseur externe
- `RESPONSABLE_STOCK` - Gestionnaire de stock

**Endpoints d'inscription** :
1. **Fournisseur** : `POST /api/fournisseurs/ajouter`
2. **Responsable Stock** : `POST /api/responsable-stocks/ajouter`

---

## 2. STRUCTURE DES FICHIERS

```
src/
├── app/
│   ├── core/
│   │   ├── models/
│   │   │   ├── utilisateur.model.ts           # Modèle User
│   │   │   ├── inscription.model.ts           # DTOs d'inscription
│   │   │   └── api-reponse.model.ts          # Réponses API
│   │   │
│   │   ├── services/
│   │   │   └── auth.service.ts               # Service d'authentification
│   │   │
│   │   ├── guards/
│   │   │   └── auth.guard.ts                 # Protection des routes
│   │   │
│   │   └── interceptors/
│   │       └── http-credentials.interceptor.ts  # Gestion des credentials
│   │
│   ├── features/
│   │   └── auth/
│   │       ├── pages/
│   │       │   ├── connexion/
│   │       │   │   ├── connexion.component.ts
│   │       │   │   ├── connexion.component.html
│   │       │   │   └── connexion.component.css
│   │       │   │
│   │       │   └── inscription/
│   │       │       ├── inscription.component.ts
│   │       │       ├── inscription.component.html
│   │       │       └── inscription.component.css
│   │       │
│   │       └── auth.routes.ts
│   │
│   ├── app.component.ts
│   ├── app.config.ts
│   └── app.routes.ts
│
├── environments/
│   ├── environment.ts
│   └── environment.prod.ts
│
└── styles.css
```

---

## 3. MODÈLES TYPESCRIPT

### 📄 `core/models/utilisateur.model.ts`

```typescript
/**
 * Modèle représentant un utilisateur du système
 * Correspond à l'entité User côté backend
 */
export interface Utilisateur {
  id?: number;           // ID auto-généré
  username: string;      // Nom d'utilisateur unique
  password?: string;     // Mot de passe (jamais renvoyé par l'API)
  role: Role;           // Rôle de l'utilisateur
  nom: string;          // Nom de famille
  prenom: string;       // Prénom
  email: string;        // Email unique
}

/**
 * Énumération des rôles disponibles
 */
export enum Role {
  USER = 'USER',
  ADMIN = 'ADMIN',
  FOURNISSEUR = 'FOURNISSEUR',
  RESPONSABLE_STOCK = 'RESPONSABLE_STOCK'
}

/**
 * Données de connexion
 */
export interface DonneesConnexion {
  username: string;     // Nom d'utilisateur ou email
  password: string;     // Mot de passe
}

/**
 * Informations de session utilisateur
 */
export interface SessionUtilisateur {
  username: string;
  role: Role;
  nom: string;
  prenom: string;
  email: string;
  estConnecte: boolean;
}
```

### 📄 `core/models/inscription.model.ts`

```typescript
/**
 * DTO pour l'inscription d'un fournisseur
 * Correspond à FournisseurDTO2 côté backend
 */
export interface InscriptionFournisseur {
  // Informations de compte
  username: string;              // Min 3, Max 50 caractères
  password: string;              // Min 6 caractères
  
  // Informations personnelles
  nom: string;                   // Min 2, Max 100 caractères
  prenom: string;                // Min 2, Max 100 caractères
  email: string;                 // Email valide
  
  // Informations fournisseur
  nomFournisseur: string;        // Min 2, Max 100 caractères
  contactFournisseur: string;    // Téléphone/contact
  adresseFournisseur?: string;   // Max 200 caractères
  dateLivraison?: string;        // Date au format ISO
  statutFournisseur?: string;    // Statut actuel
}

/**
 * DTO pour l'inscription d'un responsable de stock
 * Correspond à ResponsableStocksDTO côté backend
 */
export interface InscriptionResponsable {
  // Informations de compte
  username: string;              // Min 3, Max 50 caractères
  password: string;              // Min 6 caractères
  
  // Informations personnelles
  nom: string;                   // Min 2, Max 100 caractères
  prenom: string;                // Min 2, Max 100 caractères
  email: string;                 // Email valide
}

/**
 * Type d'inscription disponible
 */
export enum TypeInscription {
  FOURNISSEUR = 'fournisseur',
  RESPONSABLE = 'responsable'
}

/**
 * Réponse après inscription
 */
export interface ReponseInscription {
  id: number;
  username: string;
  nom: string;
  prenom: string;
  email: string;
  message?: string;
}
```

### 📄 `core/models/api-reponse.model.ts`

```typescript
/**
 * Structure d'erreur retournée par l'API
 */
export interface ErreurApi {
  message: string;           // Message d'erreur principal
  type?: string;             // Type d'erreur
  status: number;            // Code HTTP
  errors?: string[];         // Liste des erreurs de validation
}

/**
 * Réponse générique de l'API
 */
export interface ReponseApi<T> {
  data?: T;
  success: boolean;
  message?: string;
  errors?: string[];
}
```

---

## 4. SERVICE D'AUTHENTIFICATION

### 📄 `core/services/auth.service.ts`

```typescript
import { Injectable, signal } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, BehaviorSubject, throwError } from 'rxjs';
import { tap, catchError, map } from 'rxjs/operators';
import { Router } from '@angular/router';

import { 
  Utilisateur, 
  DonneesConnexion, 
  SessionUtilisateur, 
  Role 
} from '../models/utilisateur.model';
import { 
  InscriptionFournisseur, 
  InscriptionResponsable,
  ReponseInscription,
  TypeInscription
} from '../models/inscription.model';
import { ErreurApi } from '../models/api-reponse.model';
import { environment } from '../../../environments/environment';

/**
 * Service centralisé pour la gestion de l'authentification
 * Gère la connexion, l'inscription et la session utilisateur
 */
@Injectable({
  providedIn: 'root'
})
export class AuthService {
  
  // URL de base de l'API backend
  private readonly URL_API = environment.apiUrl;
  
  // URL des endpoints d'authentification
  private readonly URL_CONNEXION = `${this.URL_API}/login`;
  private readonly URL_DECONNEXION = `${this.URL_API}/logout`;
  private readonly URL_INSCRIPTION_FOURNISSEUR = `${this.URL_API}/api/fournisseurs/ajouter`;
  private readonly URL_INSCRIPTION_RESPONSABLE = `${this.URL_API}/api/responsable-stocks/ajouter`;
  
  // Clé de stockage local pour la session
  private readonly CLE_SESSION = 'session_utilisateur';
  
  // Signal pour l'état de connexion (Angular 17+)
  public estConnecte = signal<boolean>(false);
  
  // BehaviorSubject pour l'utilisateur connecté
  private utilisateurActuel$ = new BehaviorSubject<SessionUtilisateur | null>(null);
  
  // Observable public pour l'utilisateur
  public utilisateur$ = this.utilisateurActuel$.asObservable();

  constructor(
    private http: HttpClient,
    private router: Router
  ) {
    // Vérifier si une session existe au chargement
    this.chargerSession();
  }

  /**
   * Connecter un utilisateur avec username et password
   * Utilise le endpoint Form Login de Spring Security
   */
  seConnecter(donnees: DonneesConnexion): Observable<boolean> {
    // Créer le corps de la requête au format x-www-form-urlencoded
    const corpsRequete = new URLSearchParams();
    corpsRequete.set('username', donnees.username);
    corpsRequete.set('password', donnees.password);

    // Headers pour le format de formulaire
    const headers = new HttpHeaders({
      'Content-Type': 'application/x-www-form-urlencoded'
    });

    // Envoyer la requête de connexion
    return this.http.post(this.URL_CONNEXION, corpsRequete.toString(), { 
      headers,
      observe: 'response',  // Observer la réponse complète
      withCredentials: true // Inclure les cookies de session
    }).pipe(
      map(reponse => {
        // Vérifier si la connexion est réussie (status 200)
        if (reponse.status === 200) {
          // Créer la session utilisateur
          const session: SessionUtilisateur = {
            username: donnees.username,
            role: this.extraireRole(donnees.username), // À implémenter
            nom: '',      // Sera récupéré via un endpoint /me
            prenom: '',   // Sera récupéré via un endpoint /me
            email: '',    // Sera récupéré via un endpoint /me
            estConnecte: true
          };
          
          // Sauvegarder la session
          this.sauvegarderSession(session);
          
          return true;
        }
        return false;
      }),
      catchError(erreur => {
        console.error('❌ Erreur de connexion:', erreur);
        return throwError(() => this.traiterErreur(erreur));
      })
    );
  }

  /**
   * Inscrire un nouveau fournisseur
   */
  inscrireFournisseur(donnees: InscriptionFournisseur): Observable<ReponseInscription> {
    return this.http.post<ReponseInscription>(
      this.URL_INSCRIPTION_FOURNISSEUR, 
      donnees,
      { withCredentials: true }
    ).pipe(
      tap(reponse => {
        console.log('✅ Fournisseur inscrit avec succès:', reponse);
      }),
      catchError(erreur => {
        console.error('❌ Erreur inscription fournisseur:', erreur);
        return throwError(() => this.traiterErreur(erreur));
      })
    );
  }

  /**
   * Inscrire un nouveau responsable de stock
   */
  inscrireResponsable(donnees: InscriptionResponsable): Observable<ReponseInscription> {
    return this.http.post<ReponseInscription>(
      this.URL_INSCRIPTION_RESPONSABLE, 
      donnees,
      { withCredentials: true }
    ).pipe(
      tap(reponse => {
        console.log('✅ Responsable inscrit avec succès:', reponse);
      }),
      catchError(erreur => {
        console.error('❌ Erreur inscription responsable:', erreur);
        return throwError(() => this.traiterErreur(erreur));
      })
    );
  }

  /**
   * Déconnecter l'utilisateur actuel
   */
  seDeconnecter(): void {
    // Appeler le endpoint de déconnexion Spring Security
    this.http.post(this.URL_DECONNEXION, {}, { 
      withCredentials: true 
    }).subscribe({
      next: () => {
        this.nettoyerSession();
        this.router.navigate(['/connexion']);
      },
      error: (erreur) => {
        console.error('❌ Erreur lors de la déconnexion:', erreur);
        // Nettoyer la session même en cas d'erreur
        this.nettoyerSession();
        this.router.navigate(['/connexion']);
      }
    });
  }

  /**
   * Vérifier si l'utilisateur est connecté
   */
  verifierConnexion(): boolean {
    return this.estConnecte();
  }

  /**
   * Obtenir l'utilisateur actuel
   */
  obtenirUtilisateurActuel(): SessionUtilisateur | null {
    return this.utilisateurActuel$.value;
  }

  /**
   * Obtenir le rôle de l'utilisateur actuel
   */
  obtenirRole(): Role | null {
    const utilisateur = this.obtenirUtilisateurActuel();
    return utilisateur ? utilisateur.role : null;
  }

  /**
   * Vérifier si l'utilisateur a un rôle spécifique
   */
  aLeRole(role: Role): boolean {
    const roleActuel = this.obtenirRole();
    return roleActuel === role;
  }

  /**
   * Vérifier si l'utilisateur a l'un des rôles spécifiés
   */
  aUnDesRoles(roles: Role[]): boolean {
    const roleActuel = this.obtenirRole();
    return roleActuel ? roles.includes(roleActuel) : false;
  }

  // ========== MÉTHODES PRIVÉES ==========

  /**
   * Sauvegarder la session dans le localStorage
   */
  private sauvegarderSession(session: SessionUtilisateur): void {
    // Stocker dans le localStorage
    localStorage.setItem(this.CLE_SESSION, JSON.stringify(session));
    
    // Mettre à jour les observables
    this.utilisateurActuel$.next(session);
    this.estConnecte.set(true);
    
    console.log('✅ Session sauvegardée:', session);
  }

  /**
   * Charger la session depuis le localStorage
   */
  private chargerSession(): void {
    const sessionJson = localStorage.getItem(this.CLE_SESSION);
    
    if (sessionJson) {
      try {
        const session: SessionUtilisateur = JSON.parse(sessionJson);
        this.utilisateurActuel$.next(session);
        this.estConnecte.set(true);
        console.log('✅ Session chargée:', session);
      } catch (erreur) {
        console.error('❌ Erreur lors du chargement de la session:', erreur);
        this.nettoyerSession();
      }
    }
  }

  /**
   * Nettoyer la session (déconnexion)
   */
  private nettoyerSession(): void {
    localStorage.removeItem(this.CLE_SESSION);
    this.utilisateurActuel$.next(null);
    this.estConnecte.set(false);
    console.log('🧹 Session nettoyée');
  }

  /**
   * Extraire le rôle depuis le username ou un endpoint
   * À IMPLÉMENTER selon votre logique métier
   */
  private extraireRole(username: string): Role {
    // TODO: Appeler un endpoint /api/users/me pour obtenir le rôle réel
    // Pour l'instant, retourner USER par défaut
    return Role.USER;
  }

  /**
   * Traiter les erreurs de l'API
   */
  private traiterErreur(erreur: any): ErreurApi {
    if (erreur.error) {
      return {
        message: erreur.error.message || 'Une erreur est survenue',
        status: erreur.status || 500,
        errors: erreur.error.errors || []
      };
    }
    
    return {
      message: 'Erreur de connexion au serveur',
      status: 0,
      errors: []
    };
  }
}
```

---

## 5. COMPOSANT LOGIN

### 📄 `features/auth/pages/connexion/connexion.component.ts`

```typescript
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../../core/services/auth.service';
import { DonneesConnexion } from '../../../../core/models/utilisateur.model';

/**
 * Composant de connexion
 * Permet à un utilisateur de s'authentifier
 */
@Component({
  selector: 'app-connexion',
  standalone: true,
  imports: [
    CommonModule,           // Directives Angular communes (ngIf, ngFor, etc.)
    ReactiveFormsModule,    // Gestion des formulaires réactifs
    RouterLink             // Navigation entre les routes
  ],
  templateUrl: './connexion.component.html',
  styleUrls: ['./connexion.component.css']
})
export class ConnexionComponent implements OnInit {
  
  // Formulaire de connexion
  formulaireConnexion!: FormGroup;
  
  // État du chargement
  enCoursDeChargement = false;
  
  // Message d'erreur à afficher
  messageErreur: string = '';
  
  // Flag pour afficher/masquer le mot de passe
  afficherMotDePasse = false;

  constructor(
    private fb: FormBuilder,              // Constructeur de formulaires
    private authService: AuthService,     // Service d'authentification
    private router: Router                // Service de navigation
  ) {}

  ngOnInit(): void {
    // Initialiser le formulaire avec les validateurs
    this.initialiserFormulaire();
    
    // Rediriger si déjà connecté
    if (this.authService.verifierConnexion()) {
      this.naviguerVersTableauDeBord();
    }
  }

  /**
   * Initialiser le formulaire de connexion avec les règles de validation
   */
  private initialiserFormulaire(): void {
    this.formulaireConnexion = this.fb.group({
      username: ['', [
        Validators.required,           // Champ obligatoire
        Validators.minLength(3)        // Minimum 3 caractères
      ]],
      password: ['', [
        Validators.required,           // Champ obligatoire
        Validators.minLength(6)        // Minimum 6 caractères
      ]]
    });
  }

  /**
   * Soumettre le formulaire de connexion
   */
  onSubmit(): void {
    // Réinitialiser le message d'erreur
    this.messageErreur = '';
    
    // Vérifier si le formulaire est valide
    if (this.formulaireConnexion.invalid) {
      // Marquer tous les champs comme touchés pour afficher les erreurs
      this.formulaireConnexion.markAllAsTouched();
      return;
    }
    
    // Désactiver le bouton pendant le chargement
    this.enCoursDeChargement = true;
    
    // Récupérer les données du formulaire
    const donnees: DonneesConnexion = this.formulaireConnexion.value;
    
    // Appeler le service d'authentification
    this.authService.seConnecter(donnees).subscribe({
      next: (succes) => {
        if (succes) {
          console.log('✅ Connexion réussie');
          this.naviguerVersTableauDeBord();
        }
      },
      error: (erreur) => {
        // Afficher le message d'erreur
        this.messageErreur = erreur.message || 'Identifiants incorrects';
        console.error('❌ Erreur de connexion:', erreur);
        
        // Réactiver le bouton
        this.enCoursDeChargement = false;
      },
      complete: () => {
        // Réactiver le bouton en cas de succès aussi
        this.enCoursDeChargement = false;
      }
    });
  }

  /**
   * Naviguer vers le tableau de bord selon le rôle
   */
  private naviguerVersTableauDeBord(): void {
    const role = this.authService.obtenirRole();
    
    // Redirection selon le rôle
    switch (role) {
      case 'ADMIN':
        this.router.navigate(['/dashboard/admin']);
        break;
      case 'FOURNISSEUR':
        this.router.navigate(['/dashboard/fournisseur']);
        break;
      case 'RESPONSABLE_STOCK':
        this.router.navigate(['/dashboard/responsable']);
        break;
      default:
        this.router.navigate(['/dashboard']);
        break;
    }
  }

  /**
   * Basculer l'affichage du mot de passe
   */
  togglerMotDePasse(): void {
    this.afficherMotDePasse = !this.afficherMotDePasse;
  }

  /**
   * Vérifier si un champ a une erreur de validation
   */
  champAUneErreur(nomChamp: string, typeErreur: string): boolean {
    const champ = this.formulaireConnexion.get(nomChamp);
    return !!(champ && champ.hasError(typeErreur) && champ.touched);
  }

  /**
   * Obtenir le message d'erreur pour un champ
   */
  obtenirMessageErreurChamp(nomChamp: string): string {
    const champ = this.formulaireConnexion.get(nomChamp);
    
    if (champ?.hasError('required')) {
      return 'Ce champ est obligatoire';
    }
    
    if (champ?.hasError('minlength')) {
      const minLength = champ.errors?.['minlength'].requiredLength;
      return `Minimum ${minLength} caractères requis`;
    }
    
    return '';
  }
}
```

### 📄 `features/auth/pages/connexion/connexion.component.html`

```html
<!-- Conteneur principal de la page de connexion -->
<div class="conteneur-connexion">
  
  <!-- Carte de connexion -->
  <div class="carte-connexion">
    
    <!-- En-tête -->
    <div class="entete-connexion">
      <h1 class="titre">Connexion</h1>
      <p class="sous-titre">Bienvenue ! Connectez-vous à votre compte</p>
    </div>
    
    <!-- Affichage des erreurs globales -->
    <div class="alerte-erreur" *ngIf="messageErreur">
      <svg class="icone-erreur" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 20 20" fill="currentColor">
        <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zM8.28 7.22a.75.75 0 00-1.06 1.06L8.94 10l-1.72 1.72a.75.75 0 101.06 1.06L10 11.06l1.72 1.72a.75.75 0 101.06-1.06L11.06 10l1.72-1.72a.75.75 0 00-1.06-1.06L10 8.94 8.28 7.22z" clip-rule="evenodd" />
      </svg>
      <span>{{ messageErreur }}</span>
    </div>
    
    <!-- Formulaire de connexion -->
    <form [formGroup]="formulaireConnexion" (ngSubmit)="onSubmit()" class="formulaire">
      
      <!-- Champ Username -->
      <div class="groupe-champ">
        <label for="username" class="label">
          Nom d'utilisateur
        </label>
        <input
          type="text"
          id="username"
          formControlName="username"
          class="input"
          [class.input-erreur]="champAUneErreur('username', 'required') || champAUneErreur('username', 'minlength')"
          placeholder="Entrez votre nom d'utilisateur"
          autocomplete="username"
        />
        <!-- Message d'erreur pour le username -->
        <span class="message-erreur" *ngIf="champAUneErreur('username', 'required') || champAUneErreur('username', 'minlength')">
          {{ obtenirMessageErreurChamp('username') }}
        </span>
      </div>
      
      <!-- Champ Password -->
      <div class="groupe-champ">
        <label for="password" class="label">
          Mot de passe
        </label>
        <div class="conteneur-input-password">
          <input
            [type]="afficherMotDePasse ? 'text' : 'password'"
            id="password"
            formControlName="password"
            class="input"
            [class.input-erreur]="champAUneErreur('password', 'required') || champAUneErreur('password', 'minlength')"
            placeholder="Entrez votre mot de passe"
            autocomplete="current-password"
          />
          <!-- Bouton pour afficher/masquer le mot de passe -->
          <button
            type="button"
            class="bouton-toggle-password"
            (click)="togglerMotDePasse()"
            aria-label="Afficher/masquer le mot de passe"
          >
            <!-- Icône œil ouvert -->
            <svg *ngIf="!afficherMotDePasse" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 20 20" fill="currentColor" class="icone">
              <path d="M10 12.5a2.5 2.5 0 100-5 2.5 2.5 0 000 5z" />
              <path fill-rule="evenodd" d="M.664 10.59a1.651 1.651 0 010-1.186A10.004 10.004 0 0110 3c4.257 0 7.893 2.66 9.336 6.41.147.381.146.804 0 1.186A10.004 10.004 0 0110 17c-4.257 0-7.893-2.66-9.336-6.41zM14 10a4 4 0 11-8 0 4 4 0 018 0z" clip-rule="evenodd" />
            </svg>
            <!-- Icône œil barré -->
            <svg *ngIf="afficherMotDePasse" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 20 20" fill="currentColor" class="icone">
              <path fill-rule="evenodd" d="M3.28 2.22a.75.75 0 00-1.06 1.06l14.5 14.5a.75.75 0 101.06-1.06l-1.745-1.745a10.029 10.029 0 003.3-4.38 1.651 1.651 0 000-1.185A10.004 10.004 0 009.999 3a9.956 9.956 0 00-4.744 1.194L3.28 2.22zM7.752 6.69l1.092 1.092a2.5 2.5 0 013.374 3.373l1.091 1.092a4 4 0 00-5.557-5.557z" clip-rule="evenodd" />
              <path d="M10.748 13.93l2.523 2.523a9.987 9.987 0 01-3.27.547c-4.258 0-7.894-2.66-9.337-6.41a1.651 1.651 0 010-1.186A10.007 10.007 0 012.839 6.02L6.07 9.252a4 4 0 004.678 4.678z" />
            </svg>
          </button>
        </div>
        <!-- Message d'erreur pour le password -->
        <span class="message-erreur" *ngIf="champAUneErreur('password', 'required') || champAUneErreur('password', 'minlength')">
          {{ obtenirMessageErreurChamp('password') }}
        </span>
      </div>
      
      <!-- Lien "Mot de passe oublié" (optionnel) -->
      <div class="lien-mot-de-passe-oublie">
        <a href="#" class="lien">Mot de passe oublié ?</a>
      </div>
      
      <!-- Bouton de soumission -->
      <button
        type="submit"
        class="bouton-connexion"
        [disabled]="enCoursDeChargement || formulaireConnexion.invalid"
      >
        <!-- Spinner de chargement -->
        <svg *ngIf="enCoursDeChargement" class="spinner" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
          <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
          <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
        </svg>
        <span>{{ enCoursDeChargement ? 'Connexion...' : 'Se connecter' }}</span>
      </button>
      
    </form>
    
    <!-- Lien vers l'inscription -->
    <div class="pied-formulaire">
      <p class="texte-inscription">
        Pas encore de compte ? 
        <a routerLink="/inscription" class="lien-inscription">S'inscrire</a>
      </p>
    </div>
    
  </div>
  
</div>
```

### 📄 `features/auth/pages/connexion/connexion.component.css`

```css
/* Conteneur principal centré */
.conteneur-connexion {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 1rem;
}

/* Carte de connexion */
.carte-connexion {
  background: white;
  border-radius: 1rem;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
  padding: 2.5rem;
  width: 100%;
  max-width: 28rem;
}

/* En-tête */
.entete-connexion {
  text-align: center;
  margin-bottom: 2rem;
}

.titre {
  font-size: 2rem;
  font-weight: 700;
  color: #1a202c;
  margin-bottom: 0.5rem;
}

.sous-titre {
  color: #718096;
  font-size: 0.95rem;
}

/* Alerte d'erreur */
.alerte-erreur {
  background-color: #fee;
  border: 1px solid #fcc;
  border-radius: 0.5rem;
  padding: 0.75rem 1rem;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  margin-bottom: 1.5rem;
  color: #c53030;
}

.icone-erreur {
  width: 1.25rem;
  height: 1.25rem;
  flex-shrink: 0;
}

/* Formulaire */
.formulaire {
  display: flex;
  flex-direction: column;
  gap: 1.25rem;
}

/* Groupe de champ */
.groupe-champ {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.label {
  font-weight: 600;
  color: #2d3748;
  font-size: 0.95rem;
}

.input {
  padding: 0.75rem 1rem;
  border: 1px solid #cbd5e0;
  border-radius: 0.5rem;
  font-size: 1rem;
  transition: all 0.2s;
  width: 100%;
}

.input:focus {
  outline: none;
  border-color: #667eea;
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

.input-erreur {
  border-color: #fc8181;
}

.input-erreur:focus {
  border-color: #fc8181;
  box-shadow: 0 0 0 3px rgba(252, 129, 129, 0.1);
}

/* Conteneur input password avec bouton */
.conteneur-input-password {
  position: relative;
  display: flex;
  align-items: center;
}

.conteneur-input-password .input {
  padding-right: 3rem;
}

.bouton-toggle-password {
  position: absolute;
  right: 0.75rem;
  background: none;
  border: none;
  cursor: pointer;
  padding: 0.25rem;
  color: #718096;
  transition: color 0.2s;
}

.bouton-toggle-password:hover {
  color: #2d3748;
}

.icone {
  width: 1.25rem;
  height: 1.25rem;
}

/* Message d'erreur */
.message-erreur {
  color: #fc8181;
  font-size: 0.85rem;
  margin-top: 0.25rem;
}

/* Lien mot de passe oublié */
.lien-mot-de-passe-oublie {
  text-align: right;
  margin-top: -0.5rem;
}

.lien {
  color: #667eea;
  font-size: 0.9rem;
  text-decoration: none;
  transition: color 0.2s;
}

.lien:hover {
  color: #764ba2;
  text-decoration: underline;
}

/* Bouton de connexion */
.bouton-connexion {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 0.875rem 1.5rem;
  border: none;
  border-radius: 0.5rem;
  font-size: 1rem;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 0.5rem;
  margin-top: 0.5rem;
}

.bouton-connexion:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 10px 20px rgba(102, 126, 234, 0.3);
}

.bouton-connexion:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

/* Spinner de chargement */
.spinner {
  width: 1.25rem;
  height: 1.25rem;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

/* Pied du formulaire */
.pied-formulaire {
  margin-top: 1.5rem;
  text-align: center;
}

.texte-inscription {
  color: #718096;
  font-size: 0.95rem;
}

.lien-inscription {
  color: #667eea;
  font-weight: 600;
  text-decoration: none;
  transition: color 0.2s;
}

.lien-inscription:hover {
  color: #764ba2;
  text-decoration: underline;
}

/* Responsive */
@media (max-width: 640px) {
  .carte-connexion {
    padding: 1.5rem;
  }
  
  .titre {
    font-size: 1.5rem;
  }
}
```

---

## 6. COMPOSANT REGISTER

### 📄 `features/auth/pages/inscription/inscription.component.ts`

```typescript
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule, AbstractControl, ValidationErrors } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../../core/services/auth.service';
import { 
  InscriptionFournisseur, 
  InscriptionResponsable,
  TypeInscription 
} from '../../../../core/models/inscription.model';

/**
 * Composant d'inscription
 * Permet à un utilisateur de créer un compte (Fournisseur ou Responsable de Stock)
 */
@Component({
  selector: 'app-inscription',
  standalone: true,
  imports: [
    CommonModule,           // Directives Angular communes
    ReactiveFormsModule,    // Gestion des formulaires réactifs
    RouterLink             // Navigation entre les routes
  ],
  templateUrl: './inscription.component.html',
  styleUrls: ['./inscription.component.css']
})
export class InscriptionComponent implements OnInit {
  
  // Formulaire d'inscription
  formulaireInscription!: FormGroup;
  
  // Type d'inscription sélectionné
  typeInscription: TypeInscription = TypeInscription.FOURNISSEUR;
  
  // Énumération exposée au template
  TypeInscription = TypeInscription;
  
  // État du chargement
  enCoursDeChargement = false;
  
  // Message d'erreur
  messageErreur: string = '';
  
  // Message de succès
  messageSucces: string = '';
  
  // Flag pour afficher/masquer le mot de passe
  afficherMotDePasse = false;
  
  // Flag pour afficher/masquer la confirmation du mot de passe
  afficherConfirmationMotDePasse = false;

  constructor(
    private fb: FormBuilder,              // Constructeur de formulaires
    private authService: AuthService,     // Service d'authentification
    private router: Router                // Service de navigation
  ) {}

  ngOnInit(): void {
    // Initialiser le formulaire
    this.initialiserFormulaire();
  }

  /**
   * Initialiser le formulaire selon le type d'inscription
   */
  private initialiserFormulaire(): void {
    // Champs communs à tous les types d'inscription
    const champsCommuns = {
      username: ['', [
        Validators.required,
        Validators.minLength(3),
        Validators.maxLength(50)
      ]],
      password: ['', [
        Validators.required,
        Validators.minLength(6)
      ]],
      confirmationPassword: ['', [
        Validators.required
      ]],
      nom: ['', [
        Validators.required,
        Validators.minLength(2),
        Validators.maxLength(100)
      ]],
      prenom: ['', [
        Validators.required,
        Validators.minLength(2),
        Validators.maxLength(100)
      ]],
      email: ['', [
        Validators.required,
        Validators.email
      ]]
    };
    
    // Champs spécifiques aux fournisseurs
    const champsFournisseur = {
      nomFournisseur: ['', [
        Validators.required,
        Validators.minLength(2),
        Validators.maxLength(100)
      ]],
      contactFournisseur: ['', [
        Validators.required
      ]],
      adresseFournisseur: ['', [
        Validators.maxLength(200)
      ]],
      dateLivraison: [''],
      statutFournisseur: ['']
    };
    
    // Créer le formulaire selon le type
    if (this.typeInscription === TypeInscription.FOURNISSEUR) {
      this.formulaireInscription = this.fb.group(
        { ...champsCommuns, ...champsFournisseur },
        { validators: this.validateurMotsDePasse }  // Validateur personnalisé
      );
    } else {
      this.formulaireInscription = this.fb.group(
        champsCommuns,
        { validators: this.validateurMotsDePasse }  // Validateur personnalisé
      );
    }
  }

  /**
   * Validateur personnalisé pour vérifier que les mots de passe correspondent
   */
  private validateurMotsDePasse(control: AbstractControl): ValidationErrors | null {
    const password = control.get('password');
    const confirmationPassword = control.get('confirmationPassword');
    
    if (password && confirmationPassword && password.value !== confirmationPassword.value) {
      confirmationPassword.setErrors({ motDePasseNonIdentique: true });
      return { motDePasseNonIdentique: true };
    }
    
    return null;
  }

  /**
   * Changer le type d'inscription
   */
  changerTypeInscription(type: TypeInscription): void {
    this.typeInscription = type;
    this.messageErreur = '';
    this.messageSucces = '';
    this.initialiserFormulaire();
  }

  /**
   * Soumettre le formulaire d'inscription
   */
  onSubmit(): void {
    // Réinitialiser les messages
    this.messageErreur = '';
    this.messageSucces = '';
    
    // Vérifier la validité du formulaire
    if (this.formulaireInscription.invalid) {
      this.formulaireInscription.markAllAsTouched();
      return;
    }
    
    // Activer le chargement
    this.enCoursDeChargement = true;
    
    // Appeler le service d'inscription selon le type
    if (this.typeInscription === TypeInscription.FOURNISSEUR) {
      this.inscrireFournisseur();
    } else {
      this.inscrireResponsable();
    }
  }

  /**
   * Inscrire un fournisseur
   */
  private inscrireFournisseur(): void {
    // Récupérer les données du formulaire
    const donnees: InscriptionFournisseur = {
      username: this.formulaireInscription.value.username,
      password: this.formulaireInscription.value.password,
      nom: this.formulaireInscription.value.nom,
      prenom: this.formulaireInscription.value.prenom,
      email: this.formulaireInscription.value.email,
      nomFournisseur: this.formulaireInscription.value.nomFournisseur,
      contactFournisseur: this.formulaireInscription.value.contactFournisseur,
      adresseFournisseur: this.formulaireInscription.value.adresseFournisseur,
      dateLivraison: this.formulaireInscription.value.dateLivraison,
      statutFournisseur: this.formulaireInscription.value.statutFournisseur
    };
    
    // Appeler le service
    this.authService.inscrireFournisseur(donnees).subscribe({
      next: (reponse) => {
        this.messageSucces = 'Inscription réussie ! Redirection vers la connexion...';
        console.log('✅ Inscription fournisseur réussie:', reponse);
        
        // Rediriger vers la connexion après 2 secondes
        setTimeout(() => {
          this.router.navigate(['/connexion']);
        }, 2000);
      },
      error: (erreur) => {
        this.messageErreur = erreur.message || 'Une erreur est survenue lors de l\'inscription';
        console.error('❌ Erreur inscription fournisseur:', erreur);
        this.enCoursDeChargement = false;
      }
    });
  }

  /**
   * Inscrire un responsable de stock
   */
  private inscrireResponsable(): void {
    // Récupérer les données du formulaire
    const donnees: InscriptionResponsable = {
      username: this.formulaireInscription.value.username,
      password: this.formulaireInscription.value.password,
      nom: this.formulaireInscription.value.nom,
      prenom: this.formulaireInscription.value.prenom,
      email: this.formulaireInscription.value.email
    };
    
    // Appeler le service
    this.authService.inscrireResponsable(donnees).subscribe({
      next: (reponse) => {
        this.messageSucces = 'Inscription réussie ! Redirection vers la connexion...';
        console.log('✅ Inscription responsable réussie:', reponse);
        
        // Rediriger vers la connexion après 2 secondes
        setTimeout(() => {
          this.router.navigate(['/connexion']);
        }, 2000);
      },
      error: (erreur) => {
        this.messageErreur = erreur.message || 'Une erreur est survenue lors de l\'inscription';
        console.error('❌ Erreur inscription responsable:', erreur);
        this.enCoursDeChargement = false;
      }
    });
  }

  /**
   * Basculer l'affichage du mot de passe
   */
  togglerMotDePasse(): void {
    this.afficherMotDePasse = !this.afficherMotDePasse;
  }

  /**
   * Basculer l'affichage de la confirmation du mot de passe
   */
  togglerConfirmationMotDePasse(): void {
    this.afficherConfirmationMotDePasse = !this.afficherConfirmationMotDePasse;
  }

  /**
   * Vérifier si un champ a une erreur
   */
  champAUneErreur(nomChamp: string, typeErreur: string): boolean {
    const champ = this.formulaireInscription.get(nomChamp);
    return !!(champ && champ.hasError(typeErreur) && champ.touched);
  }

  /**
   * Obtenir le message d'erreur pour un champ
   */
  obtenirMessageErreurChamp(nomChamp: string): string {
    const champ = this.formulaireInscription.get(nomChamp);
    
    if (!champ || !champ.touched) {
      return '';
    }
    
    if (champ.hasError('required')) {
      return 'Ce champ est obligatoire';
    }
    
    if (champ.hasError('minlength')) {
      const minLength = champ.errors?.['minlength'].requiredLength;
      return `Minimum ${minLength} caractères requis`;
    }
    
    if (champ.hasError('maxlength')) {
      const maxLength = champ.errors?.['maxlength'].requiredLength;
      return `Maximum ${maxLength} caractères autorisés`;
    }
    
    if (champ.hasError('email')) {
      return 'Email invalide';
    }
    
    if (champ.hasError('motDePasseNonIdentique')) {
      return 'Les mots de passe ne correspondent pas';
    }
    
    return '';
  }
}
```

**(Suite dans le prochain message - fichier trop long)**

---

Je continue avec le template HTML et le CSS du composant inscription, puis les autres fichiers nécessaires.


