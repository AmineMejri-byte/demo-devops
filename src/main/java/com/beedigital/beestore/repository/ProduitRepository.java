
package com.beedigital.beestore.repository;

import com.beedigital.beestore.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findByActifTrue();

    List<Produit> findByCategorieIgnoreCase(String categorie);

    List<Produit> findByNomContainingIgnoreCase(String keyword);

    @Query("SELECT p FROM Produit p WHERE p.prix BETWEEN :min AND :max")
    List<Produit> findByPrixBetween(
            @Param("min") Double min,
            @Param("max") Double max
    );

    List<Produit> findByStock(Integer stock);
}
