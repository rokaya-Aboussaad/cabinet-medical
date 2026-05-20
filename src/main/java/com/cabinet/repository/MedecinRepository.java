package com.cabinet.repository;

import com.cabinet.model.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedecinRepository extends JpaRepository<Medecin, Long> {

    /** Trouver les médecins d'une catégorie (utile pour la facturation) */
    List<Medecin> findByCategorieId(Long categorieId);
}
