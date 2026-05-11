/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.service;

/**
 *
 * @author ALANE WILFRID
 */
import ipplanmanager.model.Recommandation;
import ipplanmanager.model.VLAN;
import ipplanmanager.service.RegleRecommandation;

 public class RecommandationServeurs implements RegleRecommandation {
    @Override
    public Recommandation analyser(VLAN vlan) {
        // Vérifie si le nom du VLAN contient le mot "SERVEUR" [cite: 270, 273]
        if (vlan.getNom().toUpperCase().contains("SERVEUR")) {
            return new Recommandation(
                "Protection du VLAN Serveurs", // Titre [cite: 283]
                "ÉLEVÉE",                      // Priorité [cite: 282]
                "Le VLAN " + vlan.getNom() + " doit être protégé par des ACL et surveillé en priorité." // Message [cite: 286, 287]
            );
        }
        
    
        return null;
    }
}   

