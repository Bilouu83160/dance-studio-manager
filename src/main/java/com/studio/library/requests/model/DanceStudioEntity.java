package com.studio.library.requests.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
* Represente un adhérent du studio de danse dans la base de données.
* Elle gère notamment les coordonnées de l'adhérent (ou ex adhérent), l'état de l'abonnement de membre
* @author Bilouu83160
* @version 1.0
* */
//Creation de la table users qui contiendra les colones qui contiendront les infos des utilisateurs
@Table(name="USERS", uniqueConstraints = {
        @UniqueConstraint(columnNames = "EMAIL"),
        @UniqueConstraint(columnNames = "TELEPHONE_NUMBER")
})
//Initialisation de lombok et de Entity
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data

//Creation de la classe DanceStudioEntity
public class DanceStudioEntity {
    /**Spring générera automatiquement un id dans la BDD notamment grace a @Id et @GeneratedValue*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**@Column Creation de la colonne prénom,
     * @Size définit les limites de caractères.
     * @NotBlank empêche la validation de chaînes composées uniquement d'espaces.*/
    @Size(min = 3, max = 16)
    @Column(name="FIRST_NAME")
    @NotBlank(message = "Remplissez ce champ")
    private String firstName;

    @Size(min = 3, max = 16)
    @NotBlank(message = "Remplissez ce champ")
    @Column(name="LAST_NAME")
    private String lastName;

    /**
     * @JsonFormat définit le format de lecture/écriture du JSON.
     * Ici : Année-Mois-Jour (ex: 1995-12-25).
     */
    @Column(name="DATE_OF_BIRTH")
    @JsonFormat(pattern= "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    /**
     * Numéro de téléphone de l'adhérent.
     * @Pattern : Utilise une expression régulière pour valider le format français (10 chiffres).
     * @Column(unique = true) : Empêche d'avoir deux adhérents avec le même numéro.
     */
    @NotBlank(message = "Remplissez ce champ")
    @Column(name="TELEPHONE_NUMBER", unique = true)
    @Pattern(regexp= "^0[1-9][0-9]{8}$", message = "Le numéro doit commencer par 0 et contenir 10 chiffres")
    private String telephoneNumber;

    /**
     * Adresse email de contact.
     * @Email : Vérifie la présence d'un '@' et d'un nom de domaine valide.
     * @Column(unique = true) : Contrainte SQL pour garantir l'unicité du compte.
     */
    @Size(min = 6, max = 36)
    @NotBlank(message = "Remplissez ce champ")
    @Column(name = "EMAIL", unique = true)
    @Email(message = "Email invalide")
    private String email;

    /**
     * Date de fin de l'adhésion.
     * Ce champ est crucial pour déterminer si l'accès au studio est autorisé.
     */
    @NotNull(message = "Date invalide")
    @Column(name= "DATE_SUBSCRIBE")
    @JsonFormat(pattern= "yyyy-MM-dd")
    private LocalDate dateEndSub;

    /**
     * Liste des créneaux horaires choisis par l'adhérent (ex: Lundi 18h-19h).
     */
    @Size(min = 10, max = 108)
    @Column(name="CRENEAUX")
    @NotBlank(message = "N'oubliez pas de saisir les créneaux")
    private String creneaux;

    /**
     * Indicateur de validité de l'abonnement.
     * true = abonnement en cours, false = expiré.
     */
    @Column(name="IS_VALID")
    private boolean isValid;

    /**
     * Méthode de calcul automatique de l'état de l'abonnement.
     * Elle compare la date actuelle (LocalDate.now()) avec la date de fin (dateEndSub).
     * S'exécute avant l'insertion (@PrePersist) et la mise à jour (@PreUpdate).
     */
    @PrePersist
    @PreUpdate
    public void calculateDate(){
        this.isValid = !dateEndSub.isBefore(LocalDate.now());
    }



}

