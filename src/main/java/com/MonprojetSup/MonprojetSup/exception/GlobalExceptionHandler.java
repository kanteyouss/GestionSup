package com.MonprojetSup.MonprojetSup.exception;

import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    // Gestion des erreurs de validation (@Valid)
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        List<String> errors = new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.add(fieldName + ": " + errorMessage);
        });

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "message", "Erreurs de validation",
                        "errors", errors,
                        "status", HttpStatus.BAD_REQUEST.value()
                ));
    }

    // Gestion des erreurs de type de paramètre (ex: String au lieu de Long)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String parameterName = ex.getName();
        String requiredType = ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "Unknown";
        Object value = ex.getValue();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "message", "Le paramètre '" + parameterName + "' doit être de type '" + requiredType + "'.",
                        "valeurRecue", value != null ? value.toString() : "null",
                        "parametre", parameterName,
                        "status", HttpStatus.BAD_REQUEST.value()
                ));
    }

    // Gestion des exceptions personnalisées - Catégorie
    @ExceptionHandler(ExceptionCategorieNonTrouve.class)
    public ResponseEntity<Map<String, Object>> handleCategorieNonTrouve(ExceptionCategorieNonTrouve ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "type", "Catégorie non trouvée",
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    // Gestion des exceptions personnalisées - Produit
    @ExceptionHandler(ExceptionProduitNonTrouve.class)
    public ResponseEntity<Map<String, Object>> handleProduitNonTrouve(ExceptionProduitNonTrouve ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "type", "Produit non trouvé",
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    // Gestion des exceptions personnalisées - Commande
    @ExceptionHandler(ExceptionCommandeNonTrouve.class)
    public ResponseEntity<Map<String, Object>> handleCommandeNonTrouve(ExceptionCommandeNonTrouve ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "type", "Commande non trouvée",
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    // Gestion des exceptions personnalisées - Fournisseur
    @ExceptionHandler(ExceptionFournisseurNonTrouve.class)
    public ResponseEntity<Map<String, Object>> handleFournisseurNonTrouve(ExceptionFournisseurNonTrouve ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "type", "Fournisseur non trouvé",
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    // Gestion des exceptions personnalisées - Notification
    @ExceptionHandler(ExceptionNotificationNonTrouvee.class)
    public ResponseEntity<Map<String, Object>> handleNotificationNonTrouvee(ExceptionNotificationNonTrouvee ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "type", "Notification non trouvée",
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    // Gestion des exceptions personnalisées - Responsable Stock
    @ExceptionHandler(ExceptionResponsableStockNonTrouve.class)
    public ResponseEntity<Map<String, Object>> handleResponsableStockNonTrouve(ExceptionResponsableStockNonTrouve ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "type", "Responsable de stock non trouvé",
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    // Gestion des exceptions personnalisées - Historique Vente
    @ExceptionHandler(ExceptionHistoriqueVenteNonTrouve.class)
    public ResponseEntity<Map<String, Object>> handleHistoriqueVenteNonTrouve(ExceptionHistoriqueVenteNonTrouve ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "type", "Historique de vente non trouvé",
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    // Gestion des exceptions personnalisées - User
    @ExceptionHandler(ExceptionUserNonTrouve.class)
    public ResponseEntity<Map<String, Object>> handleUserNonTrouve(ExceptionUserNonTrouve ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "type", "Utilisateur non trouvé",
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    // Gestion des autres exceptions non prévues
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneralException(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                        "message", "Une erreur interne est survenue",
                        "details", ex.getMessage(),
                        "status", HttpStatus.INTERNAL_SERVER_ERROR.value()
                ));
    }
}
