/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.main;

import ipplanmanager.exception.ConflitVLANException;
import ipplanmanager.exception.ReseauInsuffisantException;
import ipplanmanager.model.BesoinReseau;
import ipplanmanager.model.Recommandation;
import ipplanmanager.model.ResultatVLSM;
import ipplanmanager.model.VLAN;
import ipplanmanager.repository.BesoinRepository;
import ipplanmanager.repository.FichierPlanRepository;
import ipplanmanager.service.GestionnaireVLAN;
import ipplanmanager.service.MoteurRecommandation;
import ipplanmanager.service.MoteurVLSM;
import ipplanmanager.service.RapportService;
import ipplanmanager.service.RecommandationGrandVLAN;
import ipplanmanager.service.RecommandationServeurs;
import ipplanmanager.service.RecommandationWifiInvite;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Classe principale pour le TP9 - Scénario PME.
 * @author ALANE WILFRID
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("===== IPPlan-Manager : Test Scénario PME =====");

        // Définition des chemins de fichiers pour le scénario PME
        String fichierBesoins = "exports/besoins_pme.csv";
        String fichierPlan = "exports/plan_pme.csv";
        String fichierVlans = "exports/vlans_pme.csv";
        String fichierRecommandations = "exports/recom_pme.txt";
        String fichierRapport = "exports/rapport_pme.txt";

        // Initialisation des outils
        BesoinRepository besoinRepository = new BesoinRepository();
        FichierPlanRepository fichierPlanRepository = new FichierPlanRepository();
        RapportService rapportService = new RapportService();

        try {
            // --- ÉTAPE 0 : CRÉATION ET SAUVEGARDE DES BESOINS PME ---
            System.out.println("1. Préparation des données PME...");
            ArrayList<BesoinReseau> listePME = new ArrayList<>();
            listePME.add(new BesoinReseau("ADMINISTRATION", 50));
            listePME.add(new BesoinReseau("COMPTABILITE", 20));
            listePME.add(new BesoinReseau("WIFI_INVITES", 80));
            listePME.add(new BesoinReseau("SERVEURS", 15));
            listePME.add(new BesoinReseau("VOIP", 40));

            // Utilisation de la nouvelle méthode de sauvegarde
            besoinRepository.sauvegarderBesoins(listePME, fichierBesoins);
            System.out.println("   Fichier créé : " + fichierBesoins);

            // --- ÉTAPE 1 : CHARGEMENT DES DONNÉES ---
            ArrayList<BesoinReseau> besoinsCibles = besoinRepository.chargerBesoins(fichierBesoins);

            // --- ÉTAPE 2 : CALCUL VLSM ---
            System.out.println("2. Calcul du plan d'adressage VLSM...");
            MoteurVLSM moteurVLSM = new MoteurVLSM();
            // On utilise le réseau 10.10.0.0 avec un masque /16
            ArrayList<ResultatVLSM> resultats = moteurVLSM.genererPlan("10.10.0.0", 16, besoinsCibles);

            // --- ÉTAPE 3 : GESTION DES VLANS ---
            GestionnaireVLAN gestionnaireVLAN = new GestionnaireVLAN();
            int numeroVLAN = 10;
            for (ResultatVLSM res : resultats) {
                VLAN vlan = new VLAN(numeroVLAN, res.getNomBesoin(), res, "VLAN_" + res.getNomBesoin());
                gestionnaireVLAN.ajouterVLAN(vlan);
                numeroVLAN += 10;
            }

            // --- ÉTAPE 4 : ANALYSE ET RECOMMANDATIONS ---
            System.out.println("3. Analyse des règles de sécurité...");
            MoteurRecommandation moteurRecommandation = new MoteurRecommandation();
            moteurRecommandation.ajouterRegle(new RecommandationWifiInvite());
            moteurRecommandation.ajouterRegle(new RecommandationServeurs());
            moteurRecommandation.ajouterRegle(new RecommandationGrandVLAN());

            ArrayList<Recommandation> recommandations = moteurRecommandation.analyserVLANs(gestionnaireVLAN.getVlans());

            // --- ÉTAPE 5 : PERSISTANCE DES RÉSULTATS ---
            System.out.println("4. Sauvegarde des rapports dans /exports...");
            fichierPlanRepository.sauvegarderPlanCSV(resultats, fichierPlan);
            fichierPlanRepository.sauvegarderVLANsCSV(gestionnaireVLAN.getVlans(), fichierVlans);
            fichierPlanRepository.sauvegarderRecommandations(recommandations, fichierRecommandations);
            
            // Génération du rapport final complet
            rapportService.genererRapportComplet(besoinsCibles, resultats, gestionnaireVLAN.getVlans(), recommandations, fichierRapport);

            System.out.println("\nTraitement terminé avec succès !");
            System.out.println("Rapport disponible ici : " + fichierRapport);

        } catch (IOException e) {
            System.err.println("Erreur d'entrée/sortie : " + e.getMessage());
        } catch (ConflitVLANException e) {
            System.err.println("Erreur de configuration VLAN : " + e.getMessage());
        } catch (ReseauInsuffisantException e) {
            System.err.println("Erreur de capacité : " + e.getMessage());
        }
    }
}