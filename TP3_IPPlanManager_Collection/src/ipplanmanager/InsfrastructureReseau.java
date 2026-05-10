/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author ALANE WILFRID
 */
import java.util.ArrayList; 
public class InsfrastructureReseau {
    private String nom;

    private ArrayList<Equipement> equipements;
    private ArrayList<SousReseau> sousReseaux;


    public InsfrastructureReseau(String nom) {
        this.nom = nom;
        equipements = new ArrayList<>();
        sousReseaux = new ArrayList<>();
    }

    public void ajouterEquipement(Equipement equipement) {
        equipements.add(equipement); 
    }

    public void ajouterSousReseau(SousReseau sousReseau) {
        sousReseaux.add(sousReseau); 
    }

    public void afficherEquipements() {
        for (Equipement equipement : equipements) {
            equipement.afficher();
            System.out.println(); 
        }
    }

    public void afficherSousReseaux() {
        for (SousReseau sousReseau : sousReseaux) {
            sousReseau.afficher();
            System.out.println(); 
        }
    }
    
    public void afficher() {
        System.out.println("Infrastructure : " + nom);
        System.out.println();
        System.out.println("===== SOUS-RESEAUX =====");
        afficherSousReseaux();
        System.out.println();
        System.out.println("===== EQUIPEMENTS =====");
        afficherEquipements();
        /**
 * Recherche un équipement par son nom dans la liste des équipements.
 * Si l'équipement est trouvé, affiche ses détails.
 * Sinon, affiche un message d'erreur.
 */
 }       
public void rechercherEquipement(String nom) {
    boolean trouve = false;

    // Parcours de la liste des équipements 
    for (Equipement equipement : equipements) {
        if (equipement.getNom().equalsIgnoreCase(nom)) {
            System.out.println("----- Equipement trouvé -----");
            equipement.afficher(); // Affiche les informations si trouvé 
            trouve = true;
            break; // On arrête la boucle dès qu'on a trouvé
        }
    }

    // Si après avoir parcouru toute la liste on n'a rien trouvé 
    if (!trouve) {
        System.out.println("Equipement \"" + nom + "\" introuvable."); 
    }

    }
}  

