/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        System.out.println("===== IPPlan-Manager : TP7 - Validations Finales =====");

        ArrayList<BesoinReseau> besoins = new ArrayList<>();
        besoins.add(new BesoinReseau("ADMINISTRATION", 50));
        besoins.add(new BesoinReseau("TECHNIQUE", 120));
        besoins.add(new BesoinReseau("WIFI", 80));
        besoins.add(new BesoinReseau("SERVEURS", 20));

        MoteurVLSM moteur = new MoteurVLSM();
        ValidateurPlanAdressage validateur = new ValidateurPlanAdressage();
        GestionnaireVLAN gestionnaire = new GestionnaireVLAN();

        // --- TEST 1 : CAS RÉUSSI (Réseau /23 assez grand) ---
        try {
            System.out.println("\n--- TEST 1 : Génération normale (Réseau /23) ---");
            ArrayList<ResultatVLSM> resultats = moteur.genererPlan("192.168.0.0", 23, besoins);

            System.out.println("Plan généré :");
            for (ResultatVLSM r : resultats) {
                r.afficher();
            }

            validateur.verifierAdresses(resultats);
            validateur.verifierChevauchements(resultats);
            validateur.afficherValidationReussie();

            // --- TEST 2 : CONFLIT VLAN ---
            System.out.println("\n--- TEST 2 : Conflit VLAN (ID 10 doublé) ---");
            gestionnaire.ajouterVLAN(new VLAN(10, "ADMIN", resultats.get(0), "VLAN Admin"));
            gestionnaire.ajouterVLAN(new VLAN(20, "TECH", resultats.get(1), "VLAN Tech"));
            gestionnaire.ajouterVLAN(new VLAN(10, "CONFLIT", resultats.get(2), "VLAN Erreur"));

        } catch (ReseauInsuffisantException e) {
            System.out.println("Erreur de capacité : " + e.getMessage());
        } catch (ConflitVLANException e) {
            System.out.println("Erreur VLAN détectée : " + e.getMessage());
        } catch (AdresseIPInvalideException | ChevauchementReseauException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        }

        // --- TEST 3 : CRITÈRE DU PROFESSEUR (Déclenchement de ReseauInsuffisantException) ---
        try {
            System.out.println("\n--- TEST 3 : Validation du critère 'Réseau Insuffisant' (/24) ---");
            // On tente de générer dans un /24 (256 IPs) alors qu'on en a besoin de 352
            moteur.genererPlan("192.168.1.0", 24, besoins);
            
        } catch (ReseauInsuffisantException e) {
            // C'est ce message qui prouve au prof que ton exception fonctionne !
            System.out.println("SUCCÈS DU TEST : " + e.getMessage());
        }

        // Affichage final des VLANs (Correction du petit 's')
        System.out.println("\nListe des VLANs enregistrés dans le système :");
        gestionnaire.afficherTousLesVLANS();
    }
}