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
import java.util.ArrayList;
public class MoteurRecommandation {
    private ArrayList<RegleRecommandation> regles; 
    public MoteurRecommandation() {
        regles = new ArrayList<>();
    }
    public void ajouterRegle(RegleRecommandation regle) {
        if (regle != null) {
            regles.add(regle);
        }
    }
    public ArrayList<Recommandation> analyserVLANs(ArrayList<VLAN> vlans) {
        ArrayList<Recommandation> recommandations = new ArrayList<>();
        
        for (VLAN vlan : vlans) {
            for (RegleRecommandation regle : regles) {
                Recommandation rec = regle.analyser(vlan);
                if (rec != null) {
                    recommandations.add(rec);
                }
            }
        }
        return recommandations;
    }
    public void afficherRecommandations(ArrayList<Recommandation> recommandations) {
        System.out.println("===== RAPPORT DE RECOMMANDATIONS RÉSEAU =====");
        
        if (recommandations == null || recommandations.isEmpty()) {
            System.out.println("Aucune recommandation particulière");
            return;
        }

        for (Recommandation recommandation : recommandations) {
            recommandation.afficher();
        }
        System.out.println("=============================================");
    }
}
