package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.dto.previsionDemade.PrevisionDemandeDTO2;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.PrevisonDemandeRepository;
import com.MonprojetSup.MonprojetSup.entity.PrevisonDemande;
import com.MonprojetSup.MonprojetSup.dto.previsionDemade.PrevisonDemandeDTO;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrevisonDemandeService {
    private final PrevisonDemandeRepository previsionDemandeRepository;

    private PrevisonDemandeDTO toDTO(PrevisonDemande e) {
        if (e == null) return null;
        return new PrevisonDemandeDTO(e.getIdPrevisonDemande(),e.getDatePrevision().toString(), e.getQuantitePrevue());
    }
    private PrevisionDemandeDTO2 toDTOparametre(PrevisonDemande e) {
        if (e == null) return null;
        return new PrevisionDemandeDTO2(e.getDatePrevision().toString(), e.getQuantitePrevue());
    }

    private PrevisonDemande toEntity(PrevisonDemandeDTO dto) {
        PrevisonDemande e = new PrevisonDemande();
        e.setIdPrevisonDemande(dto.getIdPrevisonDemande());
        e.setDatePrevision(LocalDate.parse(dto.getDatePrevision()));
        e.setQuantitePrevue(dto.getQuantitePrevue());
        return e;
    }

    public PrevisionDemandeDTO2 ajouterPrevisionDemande(PrevisonDemandeDTO dto) {
        PrevisonDemande e = toEntity(dto);
        PrevisonDemande saved = previsionDemandeRepository.save(e);
        return toDTOparametre(saved);
    }

    public List<PrevisionDemandeDTO2> AffcherPrevisionDemande() {
        return previsionDemandeRepository.findAll().stream().map(previsonDemande -> new PrevisionDemandeDTO2(
                previsonDemande.getDatePrevision().toString(),
                previsonDemande.getQuantitePrevue()
        )).toList();
    }

    public PrevisionDemandeDTO2 AffcherPrevisionDemandeParID(Long id) {
        PrevisonDemande e = previsionDemandeRepository.findById(id).orElseThrow(() -> new RuntimeException("PrevisionDemande non trouvée"));
        return toDTOparametre(e);
    }

    public PrevisonDemandeDTO update(Long id, PrevisonDemandeDTO dto) {
        PrevisonDemande e = previsionDemandeRepository.findById(id).orElseThrow(() -> new RuntimeException("PrevisionDemande non trouvée"));
        e.setDatePrevision(LocalDate.parse(dto.getDatePrevision()));
        e.setQuantitePrevue(dto.getQuantitePrevue());
        PrevisonDemande saved = previsionDemandeRepository.save(e);
        return toDTO(saved);
    }

    public String delete(Long id) {
        PrevisonDemande e = previsionDemandeRepository.findById(id).orElseThrow(() -> new RuntimeException("PrevisionDemande non trouvée"));
        previsionDemandeRepository.delete(e);
        return "PrevisionDemande supprimée";
    }

    public Page<PrevisionDemandeDTO2> AfficherPagePrevisionDemade(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        return previsionDemandeRepository.findAll(pageRequest).map(previsonDemande -> new PrevisionDemandeDTO2(
                previsonDemande.getDatePrevision().toString(),
                previsonDemande.getQuantitePrevue()
        ));
    }
}
