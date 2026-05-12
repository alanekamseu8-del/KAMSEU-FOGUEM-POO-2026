/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.service;

import ipplanmanager.model.Recommandation;
import ipplanmanager.model.VLAN;
import ipplanmanager.model.ResultatVLSM; // Import important
import java.util.ArrayList;

/**
 * @author ALANE WILFRID
 */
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

    /**
     * AJOUTE CETTE MÉTHODE : C'est celle que ApplicationIPPlanManager cherche
     */
    public ArrayList<Recommandation> genererRecommandations(ArrayList<ResultatVLSM> resultats) {
        ArrayList<Recommandation> recommandations = new ArrayList<>();
        
        // Exemple de règle simple pour éviter le vide
        for (ResultatVLSM res : resultats) {
            if (res.getCapacite() > 200) {
                recommandations.add(new Recommandation("Optimisation", 
                    "Le réseau " + res.getNomBesoin() + " est large. Envisagez de le segmenter."));
            }
        }
        
        // Si tu as des règles spécifiques, tu peux les appeler ici
        return recommandations;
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
            // Assure-toi que la classe Recommandation possède la méthode afficher() ou utilise System.out
            System.out.println("- " + recommandation.getDescription());
        }
        System.out.println("=============================================");
    }
}