package com.studio.library.requests.dto;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * Data Transfer Objects (DTO) pour la communication avec l'API.
 * Cette classe contient des classes internes statiques pour isoler
 * les données de création (POST) et de mise à jour (PUT).
 * * @author Bilouu83160
 */

public class DanceStudioDTO {
    /**
     * DTO utilisé pour la mise à jour d'un adhérent existant.
     * Permet de valider les données entrantes avant modification en base.
     */
    @NoArgsConstructor
    @AllArgsConstructor
    @Data
    public static class PutInput{


        @Size(min = 3, max = 16)
        @NotBlank(message = "Remplissez ce champ")
        private String firstName;

        @Size(min = 3, max = 16)
        @NotBlank(message = "Remplissez ce champ")
        private String lastName;

        @JsonFormat(pattern= "yyyy-MM-dd")
        private LocalDate dateOfBirth;


        @NotBlank(message = "Remplissez ce champ")
        @Pattern(regexp= "^0[1-9][0-9]{8}$", message = "Le numéro doit commencer par 0 et contenir 10 chiffres")
        private String telephoneNumber;

        @Size(min = 6, max = 36)
        @NotBlank(message = "Remplissez ce champ")
        @Email(message = "Email invalide")
        private String email;

        @NotNull(message = "Date invalide")
        @JsonFormat(pattern= "yyyy-MM-dd")
        private LocalDate dateEndSub;

        @Size(min = 10, max = 108)
        @NotBlank(message = "n'oublies pas de saisir les créneaux associés au membre")
        private String creneaux;

    }
    /**
     * DTO utilisé pour la création d'un nouvel adhérent.
     * Assure que toutes les contraintes de format (Email, Téléphone, Taille)
     * sont respectées dès l'entrée de la requête.
     */
    @NoArgsConstructor
    @AllArgsConstructor
    @Data
    public static class PostInput{

        @Size(min = 3, max = 16)
        @NotBlank(message = "Remplissez ce champ")
        private String firstName;

        @Size(min = 3, max = 16)
        @NotBlank(message = "Remplissez ce champ")
        private String lastName;


        @JsonFormat(pattern= "yyyy-MM-dd")
        private LocalDate dateOfBirth;


        @NotBlank(message = "Remplissez ce champ")
        @Pattern(regexp= "^0[1-9][0-9]{8}$", message = "Le numéro doit commencer par 0 et contenir 10 chiffres")
        private String telephoneNumber;

        @Size(min = 6, max = 36)
        @NotBlank(message = "Remplissez ce champ")
        @Email(message = "Email invalide")
        private String email;

        @NotNull(message = "Date invalide")
        @JsonFormat(pattern= "yyyy-MM-dd")
        private LocalDate dateEndSub;

        @Size(min = 10, max = 108)
        @NotBlank(message = "n'oublies pas de saisir les créneaux associés au membre")
        private String creneaux;

    }



}
