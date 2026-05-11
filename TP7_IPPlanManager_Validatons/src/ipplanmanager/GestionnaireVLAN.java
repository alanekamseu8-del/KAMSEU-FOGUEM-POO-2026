/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

import java.util.ArrayList;


public class GestionnaireVLAN {
    // Liste stockant tous les VLANs
    private ArrayList<VLAN> vlans;

    // Constructeur : initialise la liste vide
    public GestionnaireVLAN() {
        vlans = new ArrayList<>();
    }

    /**
     * Ajoute un nouveau VLAN après avoir vérifié l'absence de conflit d'identifiant.
     * @throws ConflitVLANException si l'ID est déjà utilisé[cite: 261, 284].
     */
    public void ajouterVLAN(VLAN vlan) throws ConflitVLANException {
        // Vérification de sécurité
        if (vlan == null) { 
            return; 
        }

        // Parcours de la liste existante pour détecter les doublons 
        for (VLAN v : vlans) { 
            if (v.getId() == vlan.getId()) { 
                // Si l'identifiant est déjà utilisé, on lève l'exception [cite: 285]
                throw new ConflitVLANException("Conflit VLAN : l'identifiant " 
                        + vlan.getId() + " est déjà utilisé."); 
            }
        }
        vlans.add(vlan); 
    }
    public void afficherTousLesVLANS() {
        for (VLAN vlan : vlans) {
            vlan.afficher();
            System.out.println(); 
        }
    }

    
    public VLAN rechercherVLAN(int id) {
        for (VLAN vlan : vlans) {
            if (vlan.getId() == id) {
                return vlan;
            }
        }
        return null;
    }

    /**
     * Retourne le nombre total de VLANs créés.
     */
    public int obtenirNombreVLANs() {
        return vlans.size();
    }

   
    public void afficherVLANsCritiques() {
        System.out.println("===== VLAN CRITIQUE DÉTECTÉ =====");
        
        for (VLAN vlan : vlans) {
            if (vlan.getReseauAssocie() != null) {
                int capacite = vlan.getReseauAssocie().getCapacite();
                
                if (capacite > 100) {
                    System.out.println("VLAN " + vlan.getId() + " " + vlan.getNom() + " : " 
                                       + capacite + " hôtes");
                }
            }
        }
    }
}
