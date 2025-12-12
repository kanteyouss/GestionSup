package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionFournisseurNonTrouve;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.FournisseursRepository;
import com.MonprojetSup.MonprojetSup.entity.Fournisseurs;
import com.MonprojetSup.MonprojetSup.dto.FournisseurDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FournisseursService {
    private final FournisseursRepository fournisseursRepository;

    private FournisseurDTO toDTO(Fournisseurs f) {
        if (f == null) return null;
        return new FournisseurDTO(
                f.getIdFournisseur(),
                f.getNomFournisseur(),
                f.getContactFournisseur(),
                f.getAdresseFournisseur(),
                f.getDateLivraison(),
                f.getStatutFournisseur(),
                f.getEmailFournisseur()
        );
    }

    private Fournisseurs toEntity(FournisseurDTO dto) {
        Fournisseurs f = new Fournisseurs();
        f.setIdFournisseur(dto.getIdFournisseur());
        f.setNomFournisseur(dto.getNomFournisseur());
        f.setContactFournisseur(dto.getContactFournisseur());
        f.setAdresseFournisseur(dto.getAdresseFournisseur());
        f.setDateLivraison(dto.getDateLivraison());
        f.setStatutFournisseur(dto.getStatutFournisseur());
        f.setEmailFournisseur(dto.getEmailFournisseur());
        return f;
    }

    public FournisseurDTO create(FournisseurDTO dto) {
        Fournisseurs f = toEntity(dto);
        Fournisseurs saved = fournisseursRepository.save(f);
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
        f.setEmailFournisseur(dto.getEmailFournisseur());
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
