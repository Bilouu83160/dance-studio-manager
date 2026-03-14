/**
 * GESTIONNAIRES D'ÉVÉNEMENTS (EVENT LISTENERS)
 * Relie les interactions utilisateur notamment des clics aux fonctions de traitement.
 */

// Déclenche la recherche filtrée lors du clic sur le bouton "Rechercher"
buttonSearch.addEventListener('click', () => {
  // On récupère les valeurs actuelles des inputs au moment du clic
  search(firstName.value, lastName.value, telephone.value, email.value);
});

// Déclenche l'affichage de tous les membres
buttonSearchAll.addEventListener('click', () => {
  searchAll();
});

// Déclenche la mise à jour (PUT) d'un membre existant
buttonPut.addEventListener('click', () => {
  putMember(
    firstNamePut.value,
    lastNamePut.value,
    telephonePut.value,
    emailPut.value,
    datePut.value,
    datePutNaissance.value,
    creneaux.value,
    idToPut.value
  );
});

// Déclenche la création (POST) d'un nouvel adhérent
buttonPost.addEventListener('click', () => {
  postMember(
    firstNamePost.value,
    lastNamePost.value,
    telephonePost.value,
    emailPost.value,
    datePost.value,
    dateNaissancePost.value,
    creneauxPost.value
  );
});
