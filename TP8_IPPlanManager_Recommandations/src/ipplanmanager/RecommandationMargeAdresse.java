/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 * Règle de recommandation pour la marge d'évolution.
 * Elle compare la capacité offerte par le masque calculé au besoin initial.
 */
public class RecommandationMargeAdresse implements RegleRecommandation {

    @Override
    public Recommandation analyser(VLAN vlan) {
        // On récupère le résultat VLSM associé au VLAN
        ResultatVLSM res = vlan.getReseauAssocie();

        if (res != null) {
            int capaciteOfferte = res.getCapacite();
            int besoinInitial = res.getHotesDemandes();
            int margeRestante = capaciteOfferte - besoinInitial;

            // Critère : si la marge est inférieure à 10 adresses (seuil ajustable)
            // ou si la marge représente moins de 10% de la capacité totale
            if (margeRestante < 10) {
                return new Recommandation(
                    "Marge d'évolution faible",
                    "MOYENNE",
                    "Le VLAN " + vlan.getNom() + " n'a que " + margeRestante + 
                    " adresses de marge. Pensez à augmenter la taille si le parc doit grandir."
                );
            }
        }
        
        return null;
    }
}