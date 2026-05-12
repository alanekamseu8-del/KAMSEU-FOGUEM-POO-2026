/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.service;

import ipplanmanager.console.ConsoleService;
import ipplanmanager.exception.AdresseIPInvalideException;
import ipplanmanager.exception.ChevauchementReseauException;
import ipplanmanager.exception.ConflitVLANException;
import ipplanmanager.model.BesoinReseau;
import ipplanmanager.model.VLAN;
import ipplanmanager.model.ResultatVLSM;
import ipplanmanager.model.Recommandation;
import ipplanmanager.repository.FichierPlanRepository;
import java.util.ArrayList;
import java.io.IOException;

public class ApplicationIPPlanManager {
    // Déclaration des services et outils
    private final ConsoleService console;
    private  MoteurVLSM moteurVLSM;
    private  GestionnaireVLAN gestionVLAN;
    private  ValidateurPlanAdressage validateur;
    private  MoteurRecommandation moteurRecommandation;
    private  FichierPlanRepository fichierRepository;
    private  RapportService rapportService;

    // Constructeur : Initialisation de tous les objets [cite: 387, 389]
    public ApplicationIPPlanManager() {
        this.console = new ConsoleService();
        this.moteurVLSM = new MoteurVLSM();
        this.gestionVLAN = new GestionnaireVLAN();
        this.validateur = new ValidateurPlanAdressage();
        this.moteurRecommandation = new MoteurRecommandation();
        this.fichierRepository = new FichierPlanRepository();
        this.rapportService = new RapportService();
    }

    // Lancement du menu principal [cite: 393, 626]
    public void demarrer() {
        int choix;
        do {
            console.afficherMenu();
            choix = console.saisirEntier("Choix : ");

            if (choix == 1) {
                executerGenerationComplet();
            }
        } while (choix != 2);
        System.out.println("Fermeture de l'application.");
    }

    // Cœur de l'application : exécution de la chaîne de traitement [cite: 399, 619]
    private void executerGenerationComplet() {
        try {
            // 1. Saisie des informations de base [cite: 564]
            String nomProjet = console.saisirTexte("Nom du projet réseau : ");
            String adresseDepart = console.saisirTexte("Adresse réseau de départ : ");
            ArrayList<BesoinReseau> besoins = console.saisirBesoins();

            // 2. Génération du plan VLSM [cite: 194, 619]
            ArrayList<ResultatVLSM> resultats = moteurVLSM.genererPlan(adresseDepart, besoins);

            // 3. Attribution automatique des VLANs [cite: 436, 619]
            genererVLANS(resultats);

            // 4. Validation technique et Recommandations [cite: 619]
            validateur.valider(resultats);
            ArrayList<Recommandation> recs = moteurRecommandation.genererRecommandations(resultats);

            // 5. Affichage et Sauvegarde [cite: 619]
            afficherResultats(resultats);
            sauvegarderResultats(nomProjet, besoins, resultats, recs);
            
            System.out.println("\n>>> Succès : Le plan a été généré et sauvegardé dans le dossier 'exports'.");

        } catch (ConflitVLANException e) {
            System.out.println("Erreur VLAN : " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Erreur de fichier : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Une erreur critique est survenue : " + e.getMessage());
        }
    }

    // Création automatique des VLANs (ex: 10, 20, 30...) [cite: 436, 437]
    private void genererVLANS(ArrayList<ResultatVLSM> resultats) throws ConflitVLANException {
        int numeroVLAN = 10;
        for (ResultatVLSM res : resultats) {
            VLAN vlan = new VLAN(numeroVLAN, res.getNomBesoin());
            gestionVLAN.ajouterVLAN(vlan);
            numeroVLAN += 10;
        }
    }

    // Affichage console des résultats [cite: 455, 590]
    private void afficherResultats(ArrayList<ResultatVLSM> resultats) {
        System.out.println("\n--- PLAN D'ADRESSAGE GÉNÉRÉ ---");
        for (ResultatVLSM res : resultats) {
            res.vocher(); // Utilise la méthode d'affichage de ResultatVLSM [cite: 149]
        }
    }

    // Sauvegarde des fichiers CSV et du rapport TXT [cite: 463, 611]
    private void sauvegarderResultats(String nomProjet, ArrayList<BesoinReseau> besoins, 
                                     ArrayList<ResultatVLSM> resultats, 
                                     ArrayList<Recommandation> recs) throws IOException {
        String cheminBase = "exports/" + nomProjet;
        
        // Sauvegarde CSV (via Repository) [cite: 508]
        fichierRepository.sauvegarderPlanCSV(resultats, cheminBase + "_plan.csv");
        
        // Sauvegarde du Rapport complet (via RapportService) 
        rapportService.genererRapport(nomProjet, resultats, recs, cheminBase + "_rapport.txt");
    }
}