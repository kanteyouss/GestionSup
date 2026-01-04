package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.dto.CommandeDTO2;
import com.MonprojetSup.MonprojetSup.entity.User;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionCommandeNonTrouve;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.CommandeRepository;
import com.MonprojetSup.MonprojetSup.entity.Commandes;
import com.MonprojetSup.MonprojetSup.dto.CommandeDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CommandeService {
    private final CommandeRepository commandeRepository;

    private CommandeDTO toDTO(Commandes c) {
        if (c == null) return null;
        return new CommandeDTO(
                c.getIdCommande(),
              c.getProduit().getIdProduit(),
                c.getStatutCommande(),
                c.getFournisseurs().getIdFournisseur(),
                c.getResponsableStocks().getIdResponsable(),
                c.getQuantiteCommande(),
                c.getUnitaireCommande()
        );
    }
    private CommandeDTO2 toDTORetour(Commandes c) {
        if (c == null) return null;

        String emailFournisseur = null;
        String nomResponsable = null;

        // Récupérer email du fournisseur depuis User
        if (c.getFournisseurs() != null && c.getFournisseurs().getUser() != null) {
            emailFournisseur = c.getFournisseurs().getUser().getEmail();
        }

        // Récupérer nom complet du responsable depuis User
        if (c.getResponsableStocks() != null && c.getResponsableStocks().getUser() != null) {
            User user = c.getResponsableStocks().getUser();
            nomResponsable = user.getPrenom() + " " + user.getNom();
        }

        return new CommandeDTO2(
                c.getProduit().getNomProduit(),
                c.getFournisseurs().getNomFournisseur(),
                emailFournisseur,
                nomResponsable,
                c.getQuantiteCommande(),
                c.getUnitaireCommande()
        );
    }

    private Commandes toEntity(CommandeDTO dto) {
        Commandes c = new Commandes();
        c.setIdCommande(dto.getIdCommande());
        c.setDateCommande(java.time.LocalDate.now());
        c.setStatutCommande(dto.getStatutCommande());
        if (dto.getIdFournisseur() != null) {
            com.MonprojetSup.MonprojetSup.entity.Fournisseurs f = new com.MonprojetSup.MonprojetSup.entity.Fournisseurs();
            f.setIdFournisseur(dto.getIdFournisseur());
            c.setFournisseurs(f);
        }
        if (dto.getIdResponsableAchat() != null) {
            com.MonprojetSup.MonprojetSup.entity.ResponsableStocks r = new com.MonprojetSup.MonprojetSup.entity.ResponsableStocks();
            r.setIdResponsable(dto.getIdResponsableAchat());
            c.setResponsableStocks(r);
        }
        return c;
    }

    public CommandeDTO2 create(CommandeDTO dto) {
        Commandes c = toEntity(dto);
        Commandes saved = commandeRepository.save(c);
        return toDTORetour(saved);
    }

    public List<CommandeDTO2> findAll() throws ExceptionCommandeNonTrouve {
        List<Commandes> commandes = commandeRepository.findAll();
        if (commandes.isEmpty()) {
            throw new ExceptionCommandeNonTrouve("Aucune commande trouvée");
        }
        return commandes.stream().map(this::toDTORetour).toList();
    }

    public CommandeDTO2 findById(Long id) throws ExceptionCommandeNonTrouve {
        Optional<Commandes> commandeOptional = commandeRepository.findById(id);
        if (commandeOptional.isEmpty()) {
            throw new ExceptionCommandeNonTrouve("Aucune commande correspondant à l'ID " + id);
        }
        return toDTORetour(commandeOptional.get());
    }

    public CommandeDTO2 update(Long id, CommandeDTO dto) throws ExceptionCommandeNonTrouve {
        Optional<Commandes> commandeOptional = commandeRepository.findById(id);
        if (commandeOptional.isEmpty()) {
            throw new ExceptionCommandeNonTrouve("Aucune commande correspondant à l'ID " + id);
        }

        Commandes c = commandeOptional.get();
        c.setStatutCommande(dto.getStatutCommande());
        c.setQuantiteCommande(dto.getQuantiteCommande());
        c.setUnitaireCommande(dto.getUnitaireCommande());

        if (dto.getIdFournisseur() != null) {
            com.MonprojetSup.MonprojetSup.entity.Fournisseurs f = new com.MonprojetSup.MonprojetSup.entity.Fournisseurs();
            f.setIdFournisseur(dto.getIdFournisseur());
            c.setFournisseurs(f);
        } else {
            c.setFournisseurs(null);
        }
        if (dto.getIdResponsableAchat() != null) {
            com.MonprojetSup.MonprojetSup.entity.ResponsableStocks r = new com.MonprojetSup.MonprojetSup.entity.ResponsableStocks();
            r.setIdResponsable(dto.getIdResponsableAchat());
            c.setResponsableStocks(r);
        } else {
            c.setResponsableStocks(null);
        }
        Commandes saved = commandeRepository.save(c);
        return toDTORetour(saved);
    }

    public String delete(Long id) throws ExceptionCommandeNonTrouve {
        Optional<Commandes> commandeOptional = commandeRepository.findById(id);
        if (commandeOptional.isEmpty()) {
            throw new ExceptionCommandeNonTrouve("Aucune commande correspondant à l'ID " + id);
        }
        commandeRepository.delete(commandeOptional.get());
        return "Commande supprimée avec succès";
    }

    public Page<CommandeDTO2> findPage(int page, int size) throws ExceptionCommandeNonTrouve {
        PageRequest pr = PageRequest.of(page, size);
        Page<Commandes> commandePage = commandeRepository.findAll(pr);
        if (commandePage.isEmpty()) {
            throw new ExceptionCommandeNonTrouve("Aucune commande trouvée pour la page " + (page + 1));
        }
        return commandePage.map(this::toDTORetour);
    }

    public Long count() throws ExceptionCommandeNonTrouve {
        Long count = commandeRepository.count();
        if (count == 0) {
            throw new ExceptionCommandeNonTrouve("Aucune commande trouvée");
        }
        return count;
    }
}
