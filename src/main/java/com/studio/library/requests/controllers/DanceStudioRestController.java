package com.studio.library.requests.controllers;

import com.studio.library.requests.dto.DanceStudioDTO;
import com.studio.library.requests.model.DanceStudioEntity;
import com.studio.library.requests.service.DanceStudioService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
/**
 * Contrôleur REST pour la gestion des adhérents du studio de danse.
 * Expose les points d'entrée de l'API permettant le CRUD et la recherche.
 * * @author Bilouu83160
 */
@Validated
@RestController
@CrossOrigin(origins = "*") // Autorise les requêtes provenant de n'importe quel domaine (Front-end)
@RequestMapping("/api/v1/adherents")
@Transactional
@RequiredArgsConstructor
public class DanceStudioRestController {

    private final DanceStudioService service;

    /**
     * Récupère la liste complète des membres actifs.
     * @return Liste de tous les adhérents (isValid = true)
     */
    @GetMapping()
    public List<DanceStudioEntity> getAllMembers(){
        return this.service.getAllMembers();
    }

    /**
     * Récupère un membre spécifique via son identifiant unique.
     * @param id Identifiant de l'adhérent
     * @return ResponseEntity contenant l'entité
     */
    @GetMapping("/{id}")
    public ResponseEntity<DanceStudioEntity> getMemberById(@PathVariable Integer id){
        DanceStudioEntity member = service.getMemberById(id);
        return ResponseEntity.ok(member);
    }

    /**
     * Met à jour partiellement les informations d'un adhérent.
     * @param id    Identifiant du membre à modifier
     * @param input DTO contenant les champs à mettre à jour
     * @return L'adhérent mis à jour
     */
    @PutMapping("/{id}")
    public ResponseEntity<DanceStudioEntity> updateMember(@PathVariable Integer id, @RequestBody DanceStudioDTO.PutInput input ){
        DanceStudioEntity optinalMemberUpdate = service.updateMember(id, input);
        return ResponseEntity.ok(optinalMemberUpdate);
    }

    /**
     * Crée un nouvel adhérent après validation des données.
     * @param newMember DTO validé par @Valid (contraintes de format)
     * @return L'adhérent créé avec son statut 200 OK
     */
    @PostMapping("/post")
    public ResponseEntity<DanceStudioEntity> addMember(@Valid @RequestBody DanceStudioDTO.PostInput newMember){
        DanceStudioEntity savedMember = service.addMember(newMember);
        return ResponseEntity.ok(savedMember);
    }

    /**
     * Supprime un adhérent de la base de données.
     * @param id Identifiant du membre à supprimer
     * @return Réponse vide avec le statut 204 No Content en cas de succès
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Integer id){
        service.deleteMember(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Recherche dynamique d'adhérents via des paramètres de requête.
     * Tous les paramètres sont optionnels.
     * * @param firstName       Filtre par prénom
     * @param lastName        Filtre par nom
     * @param telephoneNumber Filtre par téléphone
     * @param email           Filtre par adresse email
     * @return Liste des membres correspondants
     */
    @GetMapping("/search")
    public List<DanceStudioEntity> searchMembers(@RequestParam(required = false) String firstName,
                                                 @RequestParam(required = false) String lastName,
                                                 @RequestParam(required = false) String telephoneNumber,
                                                 @RequestParam(required = false) String email){
        return service.searchMembers(firstName, lastName, telephoneNumber, email);
    }

}