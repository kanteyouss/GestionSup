package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.entity.User;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionResponsableStockNonTrouve;
import com.MonprojetSup.MonprojetSup.repository.UserRepository;
import com.MonprojetSup.MonprojetSup.security.Role;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.ResponsableStocksRepository;
import com.MonprojetSup.MonprojetSup.entity.ResponsableStocks;
import com.MonprojetSup.MonprojetSup.dto.ResponsableStocksDTO;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResponsableStocksService {
    private final ResponsableStocksRepository responsableStocksRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final NotificationsService notificationsService;

    private ResponsableStocksDTO toDTO(ResponsableStocks r) {
        if (r == null) return null;

        ResponsableStocksDTO dto = ResponsableStocksDTO.builder()
                .idResponsable(r.getIdResponsable())
                .build();

        // Ajouter les infos User si disponibles
        if (r.getUser() != null) {
            dto.setUsername(r.getUser().getUsername());
            dto.setNom(r.getUser().getNom());
            dto.setPrenom(r.getUser().getPrenom());
            dto.setEmail(r.getUser().getEmail());
        }

        return dto;
    }

    private ResponsableStocks toEntity(ResponsableStocksDTO dto) {
        ResponsableStocks r = new ResponsableStocks();
        r.setIdResponsable(dto.getIdResponsable());
        return r;
    }

    public ResponsableStocksDTO create(ResponsableStocksDTO dto) {
        log.info(" Création d'un responsable de stock: {} {}", dto.getPrenom(), dto.getNom());

        // Créer le compte User
        log.info("Création du compte utilisateur: {}", dto.getUsername());

        User user = User.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(Role.RESPONSABLE_STOCK)
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .email(dto.getEmail())
                .build();

        user = userRepository.save(user);
        log.info("✅ User créé avec ID: {} - {} {} ({})", user.getId(), user.getPrenom(), user.getNom(), user.getEmail());

        // Créer le responsable de stock
        ResponsableStocks responsable = ResponsableStocks.builder()
                .user(user)
                .build();

        ResponsableStocks saved = responsableStocksRepository.save(responsable);
        log.info("✅ Responsable de stock créé avec l'ID: {}", saved.getIdResponsable());

        // Envoyer email de bienvenue
        try {
            notificationsService.envoyerEmailSimple(
                user.getId(),
                "Bienvenue sur MonprojetSup !",
                String.format(
                    "Nous sommes ravis de vous accueillir en tant que Responsable de Stock.\n\n" +
                    "Votre compte a été créé avec succès.\n" +
                    "Nom d'utilisateur : %s\n" +
                    "Rôle : RESPONSABLE_STOCK\n\n" +
                    "Vous pouvez maintenant vous connecter et commencer à gérer les stocks.",
                    user.getUsername()
                )
            );
            log.info(" Email de bienvenue envoyé à: {}", user.getEmail());
        } catch (Exception e) {
            log.error("❌ Erreur lors de l'envoi de l'email de bienvenue: {}", e.getMessage());
        }

        return toDTO(saved);
    }

    public List<ResponsableStocksDTO> findAll() throws ExceptionResponsableStockNonTrouve {
        List<ResponsableStocks> responsables = responsableStocksRepository.findAll();
        if (responsables.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock trouvé");
        }
        return responsables.stream().map(this::toDTO).toList();
    }

    public ResponsableStocksDTO findById(Long id) throws ExceptionResponsableStockNonTrouve {
        Optional<ResponsableStocks> responsableOptional = responsableStocksRepository.findById(id);
        if (responsableOptional.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock correspondant à l'ID " + id);
        }
        return toDTO(responsableOptional.get());
    }

    public ResponsableStocksDTO update(Long id, ResponsableStocksDTO dto) throws ExceptionResponsableStockNonTrouve {
        Optional<ResponsableStocks> responsableOptional = responsableStocksRepository.findById(id);
        if (responsableOptional.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock correspondant à l'ID " + id);
        }
        
        ResponsableStocks r = responsableOptional.get();

        // Mettre à jour les infos User si disponibles
        if (r.getUser() != null) {
            User user = r.getUser();
            if (dto.getNom() != null) user.setNom(dto.getNom());
            if (dto.getPrenom() != null) user.setPrenom(dto.getPrenom());
            if (dto.getEmail() != null) user.setEmail(dto.getEmail());
            userRepository.save(user);
        }

        ResponsableStocks saved = responsableStocksRepository.save(r);
        return toDTO(saved);
    }

    public String delete(Long id) throws ExceptionResponsableStockNonTrouve {
        Optional<ResponsableStocks> responsableOptional = responsableStocksRepository.findById(id);
        if (responsableOptional.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock correspondant à l'ID " + id);
        }
        responsableStocksRepository.delete(responsableOptional.get());
        return "Responsable de stock supprimé avec succès";
    }

    public List<ResponsableStocksDTO> findPage(int page, int size) throws ExceptionResponsableStockNonTrouve {
        PageRequest pr = PageRequest.of(page, size);
        Page<ResponsableStocks> responsablePage = responsableStocksRepository.findAll(pr);
        if (responsablePage.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock trouvé pour la page " + (page + 1));
        }
        return responsablePage.getContent().stream().map(this::toDTO).toList();
    }

    public Long count() throws ExceptionResponsableStockNonTrouve {
        Long count = responsableStocksRepository.count();
        if (count == 0) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock trouvé");
        }
        return count;
    }
}
