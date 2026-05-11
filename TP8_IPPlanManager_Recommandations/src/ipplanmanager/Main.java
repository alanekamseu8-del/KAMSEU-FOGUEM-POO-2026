/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

import java.util.ArrayList;

/**
 * Classe Main finale pour le TP8.
 * Orchestre la génération VLSM et l'analyse par le moteur de recommandations.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("===== IPPlan-Manager : Rapport de Recommandations Final (TP8) =====");

        // 1. Définition du scénario de test demandé
        ArrayList<BesoinReseau> besoins = new ArrayList<>();
        besoins.add(new BesoinReseau("ADMINISTRATION", 50));
        besoins.add(new BesoinReseau("WIFI_INVITES", 120));
        besoins.add(new BesoinReseau("SERVEURS", 20));
        besoins.add(new BesoinReseau("CAMERAS", 80));
        besoins.add(new BesoinReseau("VOIP", 60));

        MoteurVLSM moteurVLSM = new MoteurVLSM();
        GestionnaireVLAN gestionnaireVLAN = new GestionnaireVLAN();
        int numeroVLAN = 10;

        try {
            // Utilisation du CIDR /23 pour supporter les 330 hôtes du scénario
            // L'adresse de départ est 192.168.0.0
            ArrayList<ResultatVLSM> resultats = moteurVLSM.genererPlan("192.168.0.0", 23, besoins);

            for (ResultatVLSM resultat : resultats) {
                // Création et ajout des VLANs dans le gestionnaire
                VLAN vlan = new VLAN(numeroVLAN, resultat.getNomBesoin(), resultat, "VLAN " + resultat.getNomBesoin());
                gestionnaireVLAN.ajouterVLAN(vlan);
                numeroVLAN += 10;
            }

            // 2. Affichage du plan d'adressage technique
            System.out.println("\n--- Plan d'adressage VLSM généré ---");
            gestionnaireVLAN.afficherTousLesVLANS();

            // 3. Configuration du Moteur de Recommandations (Polymorphisme)
            MoteurRecommandation moteurRec = new MoteurRecommandation();
            
            // Ajout de toutes les règles implémentées
            moteurRec.ajouterRegle(new RecommandationWifiInvite());
            moteurRec.ajouterRegle(new RecommandationServeurs());
            moteurRec.ajouterRegle(new RecommandationGrandVLAN());
            moteurRec.ajouterRegle(new RecommandationAdministration());
            moteurRec.ajouterRegle(new RecommandationMargeAdresse());

            // 4. Analyse des VLANs et affichage du rapport final
            System.out.println("\n--- Rapport d'Audit et Recommandations ---");
            ArrayList<Recommandation> recommandations = moteurRec.analyserVLANs(gestionnaireVLAN.getVlans());
            moteurRec.afficherRecommandations(recommandations);

        } catch (ConflitVLANException e) {
            System.err.println("Erreur de configuration : " + e.getMessage());
        } catch (ReseauInsuffisantException e) {
            System.err.println("Erreur de capacité : " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Une erreur inattendue est survenue : " + e.getMessage());
        }
    }
}