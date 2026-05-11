/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.service;

/**
 *
 * @author ALANE WILFRID
 */



import ipplanmanager.model.BesoinReseau; 
import ipplanmanager.model.ResultatVLSM;
import ipplanmanager.exception.ReseauInsuffisantException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class MoteurVLSM {


    public ArrayList<ResultatVLSM> genererPlan(String adresseDepart, int cidrDepart, ArrayList<BesoinReseau> besoins) 
            throws ReseauInsuffisantException {
        
        ArrayList<ResultatVLSM> resultats = new ArrayList<>();

        // --- AJOUT : VERIFICATION DE LA CAPACITÉ DU RÉSEAU DE DÉPART ---
        long capaciteParent = (long) Math.pow(2, 32 - cidrDepart);
        long totalRequis = 0;
        
        for (BesoinReseau b : besoins) {
            int cidrB = CalculateurReseau.calculerCidrPourHotes(b.getNombreHotes());
            totalRequis += CalculateurReseau.calculerTailleBloc(cidrB);
        }

        if (totalRequis > capaciteParent) {
            throw new ReseauInsuffisantException("Réseau insuffisant : Le réseau /" + cidrDepart + 
                " offre " + capaciteParent + " IPs, mais vos besoins demandent " + totalRequis + " IPs.");
        }
 
        // Tri des besoins par taille décroissante (indispensable pour VLSM)
        Collections.sort(besoins, new Comparator<BesoinReseau>() {
            @Override
            public int compare(BesoinReseau b1, BesoinReseau b2) {
                return b2.getNombreHotes() - b1.getNombreHotes();
            }
        });

        int adresseCourante = CalculateurReseau.convertirIpEnEntier(adresseDepart);

        for (BesoinReseau besoin : besoins) {
            int cidr = CalculateurReseau.calculerCidrPourHotes(besoin.getNombreHotes());
            String adresseReseauStr = CalculateurReseau.convertirEntierEnIp(adresseCourante);

            // MISE À JOUR : Ajout de besoin.getNombreHotes() comme 2ème argument
            resultats.add(new ResultatVLSM(
                besoin.getNom(),
                besoin.getNombreHotes(), // <--- ARGUMENT AJOUTÉ ICI
                adresseReseauStr,
                cidr,
                CalculateurReseau.obtenirMasqueDecimal(cidr),
                CalculateurReseau.calculerNombreHotes(cidr),
                CalculateurReseau.calculerPremiereAdresseUtilisable(adresseReseauStr),
                CalculateurReseau.calculerDerniereAdresseUtilisable(adresseReseauStr, cidr)
            ));

            adresseCourante += CalculateurReseau.calculerTailleBloc(cidr);
        }

        return resultats;
    }
}   

