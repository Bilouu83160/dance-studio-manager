/**
 * Sélection des éléments du DOM.
 * Ce fichier centralise toutes les références aux balises HTML
 * pour faciliter les interactions dans le script.
 * * @author Bilouu83160
 */

// --- SECTION : RECHERCHE (GET) ---
const buttonSearchAll = document.getElementById("searchAll");
const firstName = document.getElementById("firstName");
const lastName = document.getElementById("lastName");
const telephone = document.getElementById("telephone");
const email = document.getElementById("email");
const buttonSearch = document.getElementById("submit");

// --- SECTION : MISE À JOUR (PUT) ---
const idToPut = document.getElementById("idPut"); // Identifiant cible
const firstNamePut = document.getElementById("firstNamePut");
const lastNamePut = document.getElementById("lastNamePut");
const telephonePut = document.getElementById("telephonePut");
const emailPut = document.getElementById("emailPut");
const datePut = document.getElementById("datePut");
const datePutNaissance = document.getElementById("datePutNaissance");
const creneaux = document.getElementById("creneauxPut");
const buttonPut = document.getElementById("submitPut");

// --- SECTION : AJOUT (POST) ---
const firstNamePost = document.getElementById("firstNamePost");
const lastNamePost = document.getElementById("lastNamePost");
const telephonePost = document.getElementById("telephonePost");
const emailPost = document.getElementById("emailPost");
const datePost = document.getElementById("datePost");
const dateNaissancePost = document.getElementById("datePostNaissance");
const creneauxPost = document.getElementById("creneauxPost");
const buttonPost = document.getElementById("submitPost");

// --- ZONES D'AFFICHAGE ET GESTION DES ERREURS ---
const container = document.getElementById("resultPut"); // Container de retour pour UPDATE
const resultPost = document.getElementById("resultPost"); // Container de retour pour CREATE
const catchError = document.getElementById("catchError"); // Erreurs générales
const catchErrorPut = document.getElementById("catchErrorPut"); // Erreurs spécifiques UPDATE
const catchErrorGet = document.getElementById("catchErrorGet"); // Erreurs spécifiques SEARCH
