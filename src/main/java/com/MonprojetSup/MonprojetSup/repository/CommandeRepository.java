package com.MonprojetSup.MonprojetSup.repository;

import com.MonprojetSup.MonprojetSup.entity.Commandes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<Commandes, Long> {

}
