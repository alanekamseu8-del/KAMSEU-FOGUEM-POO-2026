/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

import java.util.ArrayList; // [cite: 250]

/**
 * Classe chargée de gérer la collection des VLANs de l'infrastructure.
 */
public class GestionnaireVLAN {
    // Liste stockant tous les VLANs [cite: 253]
    private ArrayList<VLAN> vlans;

    // Constructeur : initialise la liste vide [cite: 255, 257]
    public GestionnaireVLAN() {
        vlans = new ArrayList<>();
    }

    /**
     * Ajoute un nouveau VLAN à la gestion[cite: 259].
     */
    public void ajouterVLAN(VLAN vlan) {
        vlans.add(vlan);
    }

    /**
     * Affiche les détails de tous les VLANs enregistrés[cite: 261, 263].
     */
    public void afficherTousLesVLANS() {
        for (VLAN vlan : vlans) {
            vlan.afficher(); // Appelle la méthode afficher de la classe VLAN [cite: 264]
            System.out.println(); 
        }
    }

    /**
     * Recherche un VLAN par son identifiant numérique[cite: 269].
     * @return Le VLAN trouvé ou null s'il n'existe pas[cite: 280].
     */
    public VLAN rechercherVLAN(int id) {
        for (VLAN vlan : vlans) {
            if (vlan.getId() == id) { // [cite: 273]
                return vlan;
            }
        }
        return null;
    }

    /**
     * Retourne le nombre total de VLANs créés[cite: 282, 283].
     */
    public int obtenirNombreVLANs() {
        return vlans.size();
    }

    /**
     * Affiche tous les VLANs dont la capacité dépasse 100 hôtes[cite: 444, 446].
     * Cette méthode identifie les réseaux de grande taille.
     */
    public void afficherVLANsCritiques() {
        System.out.println("===== VLAN CRITIQUE DÉTECTÉ ====="); // [cite: 448]
        
        for (VLAN vlan : vlans) {
            // On vérifie la capacité via le ResultatVLSM associé au VLAN [cite: 227]
            if (vlan.getReseauAssocie() != null) {
                int capacite = vlan.getReseauAssocie().getCapacite();
                
                if (capacite > 100) { // Condition demandée : > 100 hôtes [cite: 446]
                    System.out.println("VLAN " + vlan.getId() + " " + vlan.getNom() + " : " 
                                       + capacite + " hôtes");
                }
            }
        }
    }
} 

