package com.studio.library.requests.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.studio.library.requests.model.DanceStudioEntity;

import java.lang.Integer;
import java.util.List;

/**
 * Interface d'accès aux données pour les adhérents.
 * Étend JpaRepository pour bénéficier des méthodes CRUD standards.
 * Contient des requêtes personnalisées en JPQL pour la recherche multicritère.
 * * @author Bilouu83160
 */
@Repository

public interface DanceStudioRepository extends JpaRepository<DanceStudioEntity, Integer> {

    /**
     * Récupère tous les membres dont l'abonnement est actif (isValid = true).
     * @return Une liste d'entités filtrées.
     */
    @Query("SELECT d FROM DanceStudioEntity d WHERE d.isValid = true")
    public List<DanceStudioEntity> getAllMembersSub();

    /**
     * Recherche précise combinant Prénom ET Nom.
     * Utilise LOWER et LIKE pour une recherche insensible à la casse commençant par les caractères saisis.
     * @param f Début du prénom
     * @param l Début du nom
     * @return Liste des membres correspondants.
     */
    @Query("SELECT d FROM DanceStudioEntity d WHERE LOWER(d.firstName) LIKE LOWER(CONCAT(:f,'%'))" +
            " AND LOWER(d.lastName) LIKE LOWER(CONCAT(:l , '%') ) AND d.isValid = true ")
    public List<DanceStudioEntity> getMembersByFirstLastName(@Param("f") String f, @Param("l") String l);

    /**
     * Recherche avancée combinant Prénom, Nom ET Téléphone.
     */
    @Query("SELECT d FROM DanceStudioEntity d WHERE LOWER(d.firstName) LIKE LOWER(CONCAT(:f, '%') )AND " +
            "LOWER(d.lastName) LIKE LOWER(CONCAT(:l, '%') ) AND LOWER(d.telephoneNumber) LIKE LOWER(CONCAT(" +
            ":t, '%') ) AND d.isValid = true ")
    public List<DanceStudioEntity> getMembersByFirstLastTelephone(@Param("f") String f,
                                                                  @Param("l") String l,
                                                                  @Param("t") String t);

    /**
     * Recherche ultra-précise par Prénom, Nom, Téléphone ET Email.
     * C'est le niveau de filtrage le plus élevé.
     */
    @Query("SELECT d FROM DanceStudioEntity d WHERE LOWER(d.firstName) LIKE LOWER(CONCAT(:f ,'%')) AND " +
            "LOWER(d.lastName) LIKE LOWER(CONCAT(:l, '%')) AND LOWER(d.telephoneNumber) LIKE LOWER(CONCAT(:t, '%') )" +
            "AND LOWER(d.email) LIKE LOWER(CONCAT(:e, '%')) AND d.isValid = true")
    public List<DanceStudioEntity> getMembersByFirstLastTelMail(@Param("f") String f, @Param("l") String l,
                                                                @Param("t") String t, @Param("e") String e);

    /**
     * Recherche "floue" ou globale (OR).
     * Retourne un membre si AU MOINS l'un des champs correspond à la recherche.
     * Très utile pour une barre de recherche unique dans l'interface.
     */
    @Query("SELECT d FROM DanceStudioEntity d WHERE (LOWER(d.firstName) LIKE LOWER(CONCAT(:f, '%') )OR " +
            "LOWER(d.lastName) LIKE LOWER(CONCAT(:l, '%') ) OR LOWER(d.telephoneNumber) LIKE LOWER(CONCAT(" +
            ":t, '%') ) OR LOWER(d.email) LIKE LOWER(CONCAT(:e, '%') )) AND d.isValid = true ")
    public List<DanceStudioEntity> getMemberByAnyField(@Param("f") String f, @Param("l") String l,
                                                       @Param("t") String t, @Param("e") String e);

}