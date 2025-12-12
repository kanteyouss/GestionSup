package com.MonprojetSup.MonprojetSup.exception.exceptionGobal;

import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionCategorieNonTrouve;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionCommandeNonTrouve;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionFournisseurNonTrouve;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionHistoriqueVenteNonTrouve;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionNotificationNonTrouvee;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionProduitNonTrouve;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionResponsableStockNonTrouve;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionUserNonTrouve;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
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
public class ExceptionGlobal extends ResponseEntityExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(ExceptionGlobal.class);

    @ExceptionHandler(ExceptionCategorieNonTrouve.class)
    public ResponseEntity<Map<String,Object>> handleExceptionCategorieNonTrouve(ExceptionCategorieNonTrouve ex) {
        logger.warn("ExceptionCategorieNonTrouve: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }


    @ExceptionHandler(ExceptionCommandeNonTrouve.class)
    public ResponseEntity<Map<String,Object>> handleExceptionCommandeNonTrouve(ExceptionCommandeNonTrouve ex) {
        logger.warn("ExceptionCommandeNonTrouve: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    @ExceptionHandler(ExceptionFournisseurNonTrouve.class)
    public ResponseEntity<Map<String,Object>> handleExceptionFournisseurNonTrouve(ExceptionFournisseurNonTrouve ex) {
        logger.warn("ExceptionFournisseurNonTrouve: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    @ExceptionHandler(ExceptionHistoriqueVenteNonTrouve.class)
    public ResponseEntity<Map<String,Object>> handleExceptionHistoriqueVenteNonTrouve(ExceptionHistoriqueVenteNonTrouve ex) {
        logger.warn("ExceptionHistoriqueVenteNonTrouve: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    @ExceptionHandler(ExceptionNotificationNonTrouvee.class)
    public ResponseEntity<Map<String,Object>> handleExceptionNotificationNonTrouvee(ExceptionNotificationNonTrouvee ex) {
        logger.warn("ExceptionNotificationNonTrouvee: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    @ExceptionHandler(ExceptionProduitNonTrouve.class)
    public ResponseEntity<Map<String,Object>> handleExceptionProduitNonTrouve(ExceptionProduitNonTrouve ex) {
        logger.warn("ExceptionProduitNonTrouve: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    @ExceptionHandler(ExceptionResponsableStockNonTrouve.class)
    public ResponseEntity<Map<String,Object>> handleExceptionResponsableStockNonTrouve(ExceptionResponsableStockNonTrouve ex) {
        logger.warn("ExceptionResponsableStockNonTrouve: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }

    @ExceptionHandler(ExceptionUserNonTrouve.class)
    public ResponseEntity<Map<String,Object>> handleExceptionUserNonTrouve(ExceptionUserNonTrouve ex) {
        logger.warn("ExceptionUserNonTrouve: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message", ex.getMessage(),
                        "status", HttpStatus.NOT_FOUND.value()
                ));
    }




//    @ExceptionHandler(HttpMessageNotReadableException.class)
//    public ResponseEntity<Map<String,Object>> hanleHttpMessageNoteadabl(HttpMessageNotReadableException ex) {
//        logger.debug("Request body not readable: {}", ex.getMessage());
//        return ResponseEntity
//                .status(HttpStatus.BAD_REQUEST)
//                .body(Map.of(
//                        "message", "Corps de la requête invalide ou mal formé",
//                        "detail", ex.getMessage(),
//                        "status", HttpStatus.BAD_REQUEST.value()
//                ));
//    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String,Object>> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
        logger.debug("MethodArgumentTypeMismatchException: {}", ex.getMessage());
        String message = String.format("Le paramètre '%s' doit être de type '%s'.",
                ex.getName(), ex.getRequiredType().getSimpleName());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "message", message,
                        "valeurRecue", ex.getValue(),
                        "parametre", ex.getName(),
                        "status", HttpStatus.BAD_REQUEST.value()
                ));
    }


    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request)
 {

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


    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleAllExceptions(Exception ex) {
        logger.error("Unhandled exception: ", ex);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                        "message", "Une erreur interne est survenue",
                        "detail", ex.getMessage(),
                        "status", HttpStatus.INTERNAL_SERVER_ERROR.value()
                ));
    }

}
