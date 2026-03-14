/**
 * Script de gestion de l'interface utilisateur pour le Dance Studio.
 * Gère les appels asynchrones (Fetch API) vers le backend Spring Boot.
 * * @author Bilouu83160
 * @version 1.0
 */




//fonction asynchrone retournant tout les Adherents
const searchAll = async() => {
  //gestion d'erreur avec try/catch
  try {
    const response = await fetch(`http://localhost:8080/api/v1/adherents`)
    if(!response.ok) throw new Error("Aucune membre trouvé !");

    const data = await response.json();
    //Invocation de la fonction permettant d'ajouter en HTML les adherents trouvés
    displayMembers(data, "results");
  }catch(error){
    console.log(error);
  }

}

//Fonction asynchrone retournant l'adherant en fonction des critères de recherches
const search = async (firstName, lastName, telephone, email) => {
  // Utilisation de la classe URLSearchParams() pour permettre la recherche dans l'API
  //Comme demandé en backEnd, recherche par attiruts pas besoin d'entrer l'objet complet, facilitant la recherche
  const params = new URLSearchParams();

  //la methode append permet l'ajout des valeur dans le lien fetch

  if(firstName) params.append("firstName", firstName);
  if(lastName) params.append ("lastName", lastName);
  if(telephone) params.append("telephoneNumber", telephone);
  if(email) params.append("email", email);

  try{
    const response = await fetch(`http://localhost:8080/api/v1/adherents/search?${params}`);


    if(!response.ok) throw new Error("Erreur 404");

    const data = await response.json();
    displayMembers(data);
    console.log(data);

    //creation d'un petit changement visuel du bouton avec setTimeout
    //Verification avant tout si les données JSON ne sont pas vides
    //si oui alors le txt du btn devient Aucun resultats
    if(data.length === 0){
      buttonSearch.textContent = 'Aucun résultat';
      setTimeout(() => {
        buttonSearch.textContent = 'Rechercher';


      },1500)
    }

    //Sinon le txt du btn devient recherche réussie
    else{
    buttonSearch.textContent = 'Recherche réussie✅';
    setTimeout(() => {
      buttonSearch.textContent = 'Rechercher';
    },2000)
  }


  }catch(error){
    catchErrorGet.textContent = error.message;
    setTimeout(() =>{
      catchErrorGet.textContent = ""
    },2500)
  }

}

//Fonction du changement d'info d'un adherant existant
const putMember = async (firstName, lastName, telephone, email, date, dateNaissance, creneaux, id) => {


//Recuperation de l'objet complet (comme demander dans la couche Métier coté backend)
  const body = {};
  if(firstName) body.firstName = firstName;
  if(lastName) body.lastName = lastName;
  if(telephone) body.telephoneNumber = telephone;
  if(email) body.email = email;
  if(date) body.dateEndSub = date;
  if(dateNaissance) body.dateOfBirth = dateNaissance;
  if(creneaux) body.creneaux = creneaux;


  try {
    const response = await fetch(`http://localhost:8080/api/v1/adherents/${id}?`, {
      //Précision de la type de requete effectuée (obligatoire sauf pour GET)
      method: 'PUT',
      //Precision du format de donée
      headers: {
        'Content-type': 'application/json'
      },
      //stringify transforme l'objet body en texte JSON l'inverse de parse
      body: JSON.stringify(body)
    });
    if(!response.ok) throw new Error('Impossible d\'uptdate');

    buttonPut.textContent = 'Réussi !';

    setTimeout(() => {
      buttonPut.textContent = 'Mettre à jour';
    },1500)


    let data = await response.json();
    data = [data];
    displayMembers(data, "resultPut");
    console.log(data);
    clearInputs();
    setTimeout(() => {
      container.innerHTML = '';
    }, 7000)



  }catch (error){
    catchErrorPut.textContent = error.message;
    setTimeout(() =>{
      catchError.textContent = ""
    },2500)
  }

}

const displayMembers = (members, resultDiv) => {
  const container = document.getElementById(resultDiv);
  container.innerHTML = "";



  members.forEach(member => {
    const card = document.createElement("div");
    card.id = `member-${member.id}`;
    card.classList.add("user");
    card.innerHTML = ` <p> ID : ${member.id}</p>
                       <p>PRENOM :  ${member.firstName}</p>
                       <p>NOM :  ${member.lastName}</p>
                       <p>TEL:   ${member.telephoneNumber}</p>
                       <p>MAIL: ${member.email}</p>
                       <p>FIN D'ABONNEMENT:  ${member.dateEndSub}</p>
                       <p>CRENEAUX CHOISIS:  ${member.creneaux}</p>
                       `;

    const deleteButton = document.createElement("button");
    deleteButton.id = member.id;
    deleteButton.textContent = 'Supprimer l\'adhérent';
    deleteButton.addEventListener('click', () => {

      deleteUser(deleteButton.id, deleteButton);


    })
    container.appendChild(card);
    card.appendChild(deleteButton);
  })

}

const postMember = async (firstName, lastName, telephone,email, date, dateOfBirth, creneaux) => {
  const body = {};
  if(firstName) body.firstName = firstName;
  if(lastName) body.lastName = lastName;
  if(telephone) body.telephoneNumber = telephone;
  if(email) body.email = email;
  if(date) body.dateEndSub = date;
  if(dateOfBirth) body.dateOfBirth = dateOfBirth;
  if(creneaux) body.creneaux = creneaux;

  try{
    //await attend la réponse a la requete
    const response = await fetch(`http://localhost:8080/api/v1/adherents/post`, {
      method: 'POST',
      headers: {
        'Content-type': 'application/json'
      },
      body: JSON.stringify(body)
    });
    if(response.status === 409) throw new Error("Un email ou un numéro de téléphone saisi existe deja !")
    if(!response.ok) throw new Error("Erreur avec l'API, vérifiez que vous avez bien remplis les champs requis, sinon rapprochez vous d'un developpeur");

    clearInputs();

    buttonPost.textContent = 'Requête éffectuée ✅';

    setTimeout(() =>{

      buttonPost.textContent = 'Ajoutez l\'adhérent';

    }, 1500)

    let data = await response.json();
    data = [data];
    displayMembers(data, "resultPost");
    setTimeout(() => {
      resultPost.innerHTML = '';
    }, 7000)



  }catch(error){
    console.log(body);
    catchError.textContent = error.message;
    setTimeout(() =>{
      catchError.textContent = ""
    },2500)


  }


}

//fonction qui permet de clears les inputs
const clearInputs = () => {
  const inputs = document.querySelectorAll("input, textarea");

  inputs.forEach(input =>{
    input.value = "";
  })
}

//fonction permettant de delete un utilisateur
const deleteUser = async (id,deleteButton) => {


  try{

    const response = await fetch(`http://localhost:8080/api/v1/adherents/delete/${id}`, {
      method: 'DELETE'
    })

    if(response.status === 404) throw new Error("L'ID est introuvable");
    if(!response.ok) throw new Error("Une erreur est surevnue avec le serveur");

    deleteButton.textContent = 'Supression réussie !'


    setTimeout(() =>{
      //Reaparition de la liste de tout les utilisateurs enregistrés de la BDD
      searchAll();
      deleteButton.textContent='Supprimer l\'adhérent';
    }, 2000)

  }catch(error){

    deleteButton.textContent = error.message;

  }
}
