/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.service;

import ipplanmanager.model.BesoinReseau;
import ipplanmanager.model.ResultatVLSM;
import ipplanmanager.service.CalculateurReseau;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Moteur de calcul VLSM (Variable Length Subnet Masking).
 * Organise et calcule les sous-réseaux en fonction des besoins en hôtes.
 */
public class MoteurVLSM {

    public ArrayList<ResultatVLSM> genererPlan(String adresseDepart, ArrayList<BesoinReseau> besoins) {
        ArrayList<ResultatVLSM> resultats = new ArrayList<>();

        // 1. Tri des besoins par nombre d'hôtes décroissant (stratégie VLSM standard) [cite: 200, 202]
        Collections.sort(besoins, new Comparator<BesoinReseau>() {
            @Override
            public int compare(BesoinReseau b1, BesoinReseau b2) {
                return b2.getNombreHotes() - b1.getNombreHotes(); 
            }
        });

        // 2. Conversion de l'adresse de départ en entier pour faciliter les calculs [cite: 204, 209]
        int adresseCourante = CalculateurReseau.convertirIpEnEntier(adresseDepart); 

        // 3. Boucle de génération des sous-réseaux [cite: 211]
        for (BesoinReseau besoin : besoins) {
            // Calcul du CIDR nécessaire pour le nombre d'hôtes demandés [cite: 211, 213]
            int cidr = CalculateurReseau.calculerCidrPourHotes(besoin.getNombreHotes()); 
            
            // Calcul de la capacité réelle du sous-réseau et du masque décimal [cite: 214, 216, 218]
            int capacite = CalculateurReseau.calculerNombreHotes(cidr); 
            String masque = CalculateurReseau.obtenirMasqueDecimal(cidr); 
            
            // Récupération de l'adresse réseau actuelle sous forme de String [cite: 219, 223]
            String adresseReseau = CalculateurReseau.convertirEntierEnIp(adresseCourante); 

            // Création de l'objet résultat avec les nouvelles informations (hôtes demandés inclus) [cite: 181, 225, 231]
            ResultatVLSM resultat = new ResultatVLSM(
                besoin.getNom(),
                adresseReseau,
                cidr,
                masque,
                capacite,
                besoin.getNombreHotes() 
            );

            resultats.add(resultat); 

            // Calcul de l'adresse suivante en ajoutant la taille du bloc [cite: 243, 244]
            adresseCourante = adresseCourante + CalculateurReseau.calculerTailleBloc(cidr); 
        }

        return resultats; 
    }
}
