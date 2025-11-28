package com.MonprojetSup.MonprojetSup.repository;

import com.MonprojetSup.MonprojetSup.entity.Categories;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CategorieRepository extends JpaRepository<Categories, Long> {

    @Query("SELECT c FROM Categories c WHERE c.nomCategorie = :nomCategorie")
    Optional<Categories> findByNomCategorie(String nomCategorie);
    @Query("SELECT c FROM Categories c WHERE c.nomCategorie LIKE %:nomCategorie%")
    List<Categories> findByNomCategorie2(@Param("nomCategorie") String nomCategorie);

    @Query("SELECT COUNT (c) FROM Categories c")
    Long countCategories();

    @Query("SELECT c FROM Categories c ORDER BY c.dateCreation DESC")
    List<Categories> trierCategorieRecent();

}
