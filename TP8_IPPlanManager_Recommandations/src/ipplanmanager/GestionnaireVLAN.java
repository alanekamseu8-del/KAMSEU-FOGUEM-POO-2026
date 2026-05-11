/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

import java.util.ArrayList;

/**
 * Gère la collection de VLANs du plan d'adressage.
 * Permet l'ajout, la recherche et l'accès aux données pour le moteur de recommandations.
 */
public class GestionnaireVLAN {
    // Liste stockant tous les VLANs [cite: 333]
    private ArrayList<VLAN> vlans;

    // Constructeur : initialise la liste vide
    public GestionnaireVLAN() {
        vlans = new ArrayList<>();
    }

    /**
     * Retourne la collection interne des VLANs.
     * Cette méthode permet au moteur de recommandations de parcourir tous les VLANs[cite: 341, 346].
     */
    public ArrayList<VLAN> getVlans() {
        return vlans; // [cite: 342, 343]
    }

    /**
     * Ajoute un nouveau VLAN après avoir vérifié l'absence de conflit d'identifiant.
     * @throws ConflitVLANException si l'ID est déjà utilisé.
     */
    public void ajouterVLAN(VLAN vlan) throws ConflitVLANException {
        if (vlan == null) { 
            return; 
        }

        // Parcours pour détecter les doublons d'ID [cite: 4]
        for (VLAN v : vlans) { 
            if (v.getId() == vlan.getId()) { 
                throw new ConflitVLANException("Conflit VLAN : l'identifiant " 
                        + vlan.getId() + " est déjà utilisé."); 
            }
        }
        vlans.add(vlan); 
    }

    /**
     * Affiche les détails de tous les VLANs présents dans le gestionnaire.
     */
    public void afficherTousLesVLANS() {
        for (VLAN vlan : vlans) {
            vlan.afficher();
            System.out.println(); 
        }
    }

    /**
     * Recherche un VLAN spécifique par son identifiant.
     */
    public VLAN rechercherVLAN(int id) {
        for (VLAN vlan : vlans) {
            if (vlan.getId() == id) {
                return vlan;
            }
        }
        return null;
    }

    /**
     * Retourne le nombre total de VLANs enregistrés.
     */
    public int obtenirNombreVLANs() {
        return vlans.size();
    }
}