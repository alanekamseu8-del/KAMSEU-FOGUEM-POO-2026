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
  public class RecommandationWifiInvite implements RegleRecommandation {
    @Override
    public Recommandation analyser(VLAN vlan) {
        // La détection est insensible à la casse grâce à toUpperCase() [cite: 230, 255]
        if (vlan.getNom().toUpperCase().contains("WIFI")) {
            return new Recommandation(
                "Isolation du WiFi", 
                "ÉLEVÉE", 
                "Le VLAN " + vlan.getNom() + " doit être isolé des VLANs internes sensibles." 
            );
        }
        
        // Retourne null si aucune recommandation n'est nécessaire pour ce VLAN [cite: 206, 241]
        return null;
    }
}  

