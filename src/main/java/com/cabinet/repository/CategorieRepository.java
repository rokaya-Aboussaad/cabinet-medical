package com.cabinet.repository;

import com.cabinet.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** Interface pour accéder à la table categorie en base */
@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    java.util.Optional<Categorie> findByNomCategorie(String nomCategorie);
}
