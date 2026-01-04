package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.entity.User;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionFournisseurNonTrouve;
import com.MonprojetSup.MonprojetSup.repository.UserRepository;
import com.MonprojetSup.MonprojetSup.security.Role;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.FournisseursRepository;
import com.MonprojetSup.MonprojetSup.entity.Fournisseurs;
import com.MonprojetSup.MonprojetSup.dto.FournisseurDTO;
import com.MonprojetSup.MonprojetSup.dto.FournisseurDTO2;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class FournisseursService {
    private final FournisseursRepository fournisseursRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final NotificationsService notificationsService;

    private FournisseurDTO toDTO(Fournisseurs f) {
        if (f == null) return null;

        FournisseurDTO dto = FournisseurDTO.builder()
                .idFournisseur(f.getIdFournisseur())
                .nomFournisseur(f.getNomFournisseur())
                .contactFournisseur(f.getContactFournisseur())
                .adresseFournisseur(f.getAdresseFournisseur())
                .dateLivraison(f.getDateLivraison())
                .statutFournisseur(f.getStatutFournisseur())
                .build();

        // Ajouter les infos User si disponibles
        if (f.getUser() != null) {
            dto.setNom(f.getUser().getNom());
            dto.setPrenom(f.getUser().getPrenom());
            dto.setEmail(f.getUser().getEmail());
            dto.setUsername(f.getUser().getUsername());
        }

        return dto;
    }


    public FournisseurDTO ajouterFournisseur(FournisseurDTO2 dto) {
        log.info("🔄 Création d'un fournisseur avec authentification: {}", dto.getNomFournisseur());

        // Créer le compte User
        log.info("🔐 Création du compte utilisateur: {}", dto.getUsername());

        User user = User.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(Role.FOURNISSEUR)
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .email(dto.getEmail())
                .build();

        user = userRepository.save(user);
        log.info("✅ User créé avec ID: {} - {} {} ({})", user.getId(), user.getPrenom(), user.getNom(), user.getEmail());

        // Créer le fournisseur
        Fournisseurs fournisseur = Fournisseurs.builder()
                .user(user)
                .nomFournisseur(dto.getNomFournisseur())
                .contactFournisseur(dto.getContactFournisseur())
                .adresseFournisseur(dto.getAdresseFournisseur())
                .dateLivraison(dto.getDateLivraison())
                .statutFournisseur(dto.getStatutFournisseur())
                .build();

        Fournisseurs saved = fournisseursRepository.save(fournisseur);
        log.info("✅ Fournisseur créé avec l'ID: {}", saved.getIdFournisseur());

        // Envoyer email de bienvenue
        try {
            notificationsService.envoyerEmailSimple(
                user.getId(),
                "🎉 Bienvenue sur MonprojetSup !",
                String.format(
                    "Nous sommes ravis de vous accueillir en tant que fournisseur.\n\n" +
                    "Votre compte a été créé avec succès.\n" +
                    "Nom d'utilisateur : %s\n" +
                    "Rôle : FOURNISSEUR\n\n" +
                    "Vous pouvez maintenant vous connecter et commencer à gérer vos informations.",
                    user.getUsername()
                )
            );
            log.info("📧 Email de bienvenue envoyé à: {}", user.getEmail());
        } catch (Exception e) {
            log.error("❌ Erreur lors de l'envoi de l'email de bienvenue: {}", e.getMessage());
        }

        return toDTO(saved);
    }

    public List<FournisseurDTO> findAll() throws ExceptionFournisseurNonTrouve {
        List<Fournisseurs> fournisseurs = fournisseursRepository.findAll();
        if (fournisseurs.isEmpty()) {
            throw new ExceptionFournisseurNonTrouve("Aucun fournisseur trouvé");
        }
        return fournisseurs.stream().map(this::toDTO).toList();
    }

    public FournisseurDTO findById(Long id) throws ExceptionFournisseurNonTrouve {
        Optional<Fournisseurs> fournisseurOptional = fournisseursRepository.findById(id);
        if (fournisseurOptional.isEmpty()) {
            throw new ExceptionFournisseurNonTrouve("Aucun fournisseur correspondant à l'ID " + id);
        }
        return toDTO(fournisseurOptional.get());
    }

    public FournisseurDTO update(Long id, FournisseurDTO dto) throws ExceptionFournisseurNonTrouve {
        Optional<Fournisseurs> fournisseurOptional = fournisseursRepository.findById(id);
        if (fournisseurOptional.isEmpty()) {
            throw new ExceptionFournisseurNonTrouve("Aucun fournisseur correspondant à l'ID " + id);
        }

        Fournisseurs f = fournisseurOptional.get();
        f.setNomFournisseur(dto.getNomFournisseur());
        f.setContactFournisseur(dto.getContactFournisseur());
        f.setAdresseFournisseur(dto.getAdresseFournisseur());
        f.setDateLivraison(dto.getDateLivraison());
        f.setStatutFournisseur(dto.getStatutFournisseur());

        // Mettre à jour les infos User si disponibles
        if (f.getUser() != null && dto.getEmail() != null) {
            User user = f.getUser();
            if (dto.getNom() != null) user.setNom(dto.getNom());
            if (dto.getPrenom() != null) user.setPrenom(dto.getPrenom());
            if (dto.getEmail() != null) user.setEmail(dto.getEmail());
            userRepository.save(user);
        }

        Fournisseurs saved = fournisseursRepository.save(f);
        return toDTO(saved);
    }

    public String delete(Long id) throws ExceptionFournisseurNonTrouve {
        Optional<Fournisseurs> fournisseurOptional = fournisseursRepository.findById(id);
        if (fournisseurOptional.isEmpty()) {
            throw new ExceptionFournisseurNonTrouve("Aucun fournisseur correspondant à l'ID " + id);
        }
        fournisseursRepository.delete(fournisseurOptional.get());
        return "Fournisseur supprimé avec succès";
    }

    public List<FournisseurDTO> findPage(int page, int size) throws ExceptionFournisseurNonTrouve {
        PageRequest pr = PageRequest.of(page, size);
        Page<Fournisseurs> fournisseurPage = fournisseursRepository.findAll(pr);
        if (fournisseurPage.isEmpty()) {
            throw new ExceptionFournisseurNonTrouve("Aucun fournisseur trouvé pour la page " + (page + 1));
        }
        return fournisseurPage.getContent().stream().map(this::toDTO).toList();
    }

    public Long count() throws ExceptionFournisseurNonTrouve {
        Long count = fournisseursRepository.count();
        if (count == 0) {
            throw new ExceptionFournisseurNonTrouve("Aucun fournisseur trouvé");
        }
        return count;
    }
}
