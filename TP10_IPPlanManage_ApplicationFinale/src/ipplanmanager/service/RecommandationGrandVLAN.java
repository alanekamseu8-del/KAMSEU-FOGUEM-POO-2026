/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.service;

import ipplanmanager.model.Recommandation;
import ipplanmanager.model.VLAN;
import ipplanmanager.service.RegleRecommandation;

/**
 * Règle pour détecter les VLANs de grande taille.
 * @author ALANE WILFRID
 */
public class RecommandationGrandVLAN implements RegleRecommandation {

    @Override
    public Recommandation analyser(VLAN vlan) {
        // On vérifie si un réseau est associé et si sa capacité dépasse 200 hôtes
        if (vlan.getReseauAssocie() != null && vlan.getReseauAssocie().getCapacite() > 200) {
            return new Recommandation(
                "VLAN de grande taille",
                "MOYENNE",
                "Le VLAN " + vlan.getNom() + " possède une grande capacité. Il faut surveiller le trafic de broadcast."
            );
        }
        return null;
    }
}
