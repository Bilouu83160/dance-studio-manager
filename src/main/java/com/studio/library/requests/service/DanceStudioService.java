package com.studio.library.requests.service;
import com.studio.library.requests.dto.DanceStudioDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.studio.library.requests.model.DanceStudioEntity;
import com.studio.library.requests.persistence.DanceStudioRepository;
import java.util.List;
import java.util.Objects;
/**
 * Service gérant la logique métier des adhérents du studio de danse.
 * Cette couche fait le lien entre les contrôleurs (API) et la persistance (Base de données).
 * * @author Bilouu83160
 */
@Service
@RequiredArgsConstructor
@Transactional // Garantit que les opérations en base sont atomiques
public class DanceStudioService {

    private final DanceStudioRepository repository;

    /**
     * Récupère la liste de tous les membres ayant un abonnement valide.
     * @return Liste d'entités DanceStudioEntity
     */
    public List<DanceStudioEntity> getAllMembers(){
        return this.repository.getAllMembersSub();
    }

    /**
     * Recherche un membre spécifique par son identifiant unique.
     * @param id Identifiant du membre
     * @return L'entité trouvée
     * @throws ResponseStatusException 404 si l'ID n'existe pas
     */
    public DanceStudioEntity getMemberById(Integer id){
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND
                ,"Membre introuvable")) ;
    }

    /**
     * Ajoute un nouvel adhérent en base de données.
     * @param newMember DTO contenant les informations de création
     * @return L'entité sauvegardée avec son ID généré
     */
    public DanceStudioEntity addMember(DanceStudioDTO.PostInput newMember){
        DanceStudioEntity entity = new DanceStudioEntity();

        // BeanUtils permet de copier les champs du DTO vers l'Entity automatiquement
        BeanUtils.copyProperties(newMember, entity);

        return repository.save(entity);
    }

    /**
     * Met à jour partiellement un membre existant .
     * Seuls les champs non nuls du DTO seront modifiés.
     * * @param id Identifiant du membre à modifier
     * @param memberUpdate DTO contenant les modifications
     * @return L'entité mise à jour
     */
    public DanceStudioEntity updateMember(Integer id, DanceStudioDTO.PutInput memberUpdate ) {
        // 1. Vérification de l'existence du membre
        DanceStudioEntity member = repository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, " ID Introuvable"
        ));

        // 2. Mise à jour conditionnelle des champs
        if (memberUpdate.getFirstName() != null) member.setFirstName(memberUpdate.getFirstName());
        if (memberUpdate.getLastName() != null) member.setLastName(memberUpdate.getLastName());
        if (memberUpdate.getDateEndSub() != null) member.setDateEndSub(memberUpdate.getDateEndSub());
        if (memberUpdate.getTelephoneNumber() != null) member.setTelephoneNumber(memberUpdate.getTelephoneNumber());
        if (memberUpdate.getEmail() != null) member.setEmail(memberUpdate.getEmail());
        if (memberUpdate.getCreneaux() != null) member.setCreneaux(memberUpdate.getCreneaux());

        return repository.save(member);
    }

    /**
     * Supprime un membre de la base de données.
     * @param id Identifiant du membre à supprimer
     */
    public void deleteMember(Integer id){
        DanceStudioEntity member = repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "ID INTROUVABLE"));

        repository.delete(member);
    }

    /**
     * Logique de recherche multicritère.
     * Priorise les recherches précises avant de passer à la recherche globale (OR).
     * * @return Liste des membres correspondants
     * @throws ResponseStatusException 404 si aucun critère n'est fourni
     */
    public List<DanceStudioEntity> searchMembers(String firstName,
                                                 String lastName,
                                                 String telephoneNumber,
                                                 String email){

        // Recherche par 4 critères (Précision maximale)
        if(Objects.nonNull(firstName) && Objects.nonNull(lastName) &&
                Objects.nonNull(telephoneNumber) && Objects.nonNull(email)){
            return repository.getMembersByFirstLastTelMail(firstName, lastName,
                    telephoneNumber,email);
        }
        // Recherche par 3 critères
        else if(Objects.nonNull(firstName) && Objects.nonNull(lastName) && Objects.nonNull(telephoneNumber)){
            return repository.getMembersByFirstLastTelephone(firstName, lastName, telephoneNumber);
        }
        // Recherche par Nom et Prénom
        else if(Objects.nonNull(firstName) && Objects.nonNull(lastName)){
            return repository.getMembersByFirstLastName(firstName, lastName);
        }
        // Recherche globale (si au moins un champ est rempli)
        else if(Objects.nonNull(firstName) || Objects.nonNull(lastName) ||
                Objects.nonNull(telephoneNumber) || Objects.nonNull(email)){
            return repository.getMemberByAnyField(firstName, lastName, telephoneNumber, email);
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Recherche introuvable !");
    }
}
