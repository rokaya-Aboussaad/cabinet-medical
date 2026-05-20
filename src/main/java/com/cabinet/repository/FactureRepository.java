package com.cabinet.repository;

import com.cabinet.model.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FactureRepository extends JpaRepository<Facture, Long> {

    /** Compter les factures pour générer FAC001, FAC002, etc. */
    long count();
}
