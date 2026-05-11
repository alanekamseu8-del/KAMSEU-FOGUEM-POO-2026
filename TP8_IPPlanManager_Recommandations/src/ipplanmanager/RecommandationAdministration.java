/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 * Règle de recommandation pour les réseaux d'administration.
 */
public class RecommandationAdministration implements RegleRecommandation {

    @Override
    public Recommandation analyser(VLAN vlan) {
        String nom = vlan.getNom().toUpperCase();
        
        // Détecte si le nom contient "ADMIN" ou "ADMINISTRATION"
        if (nom.contains("ADMIN") || nom.contains("ADMINISTRATION")) {
            return new Recommandation(
                "Sécurisation Administration", 
                "ÉLEVÉE", 
                "Le VLAN " + vlan.getNom() + " doit être strictement réservé aux administrateurs réseau."
            );
        }
        
        return null;
    }
}
