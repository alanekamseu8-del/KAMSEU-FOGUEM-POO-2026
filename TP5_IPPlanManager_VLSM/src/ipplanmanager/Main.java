/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author ALANE WILFRID
 */
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== IPPlan-Manager : Tests Multi-Scénarios =====");

        // --- SCÉNARIO 1 : Besoins initiaux du TP ---
        ArrayList<BesoinReseau> scenario1 = new ArrayList<>();
        scenario1.add(new BesoinReseau("TECHNIQUE", 120));
        scenario1.add(new BesoinReseau("WIFI", 80));
        scenario1.add(new BesoinReseau("ADMINISTRATION", 50));
        scenario1.add(new BesoinReseau("SERVEURS", 20));
        scenario1.add(new BesoinReseau("DIRECTION", 10));
        
        executerEtAfficher("1. Scénario Standard (192.168.1.0)", "192.168.1.0", scenario1);

        // --- SCÉNARIO 2 : Petite Entreprise ---
        ArrayList<BesoinReseau> scenario2 = new ArrayList<>();
        scenario2.add(new BesoinReseau("WIFI_INVITES", 40));
        scenario2.add(new BesoinReseau("LABORATOIRE", 40));
        scenario2.add(new BesoinReseau("ADMIN", 25));
        scenario2.add(new BesoinReseau("COMPTABILITE", 12));
        scenario2.add(new BesoinReseau("SERVEURS", 8));
        
        executerEtAfficher("2. Petite Entreprise (192.168.10.0)", "192.168.10.0", scenario2);

        // --- SCÉNARIO 3 : Campus ---
        ArrayList<BesoinReseau> scenario3 = new ArrayList<>();
        scenario3.add(new BesoinReseau("ETUDIANTS", 500));
        scenario3.add(new BesoinReseau("PERSONNEL", 120));
        scenario3.add(new BesoinReseau("LABORATOIRE", 60));
        
        executerEtAfficher("3. Campus (10.0.0.0)", "10.0.0.0", scenario3);
    }

    /**
     * Cette méthode centralise l'exécution pour éviter de répéter le code
     */
    public static void executerEtAfficher(String nomTest, String ipDepart, ArrayList<BesoinReseau> besoins) {
        System.out.println("\n--- " + nomTest + " ---");
        
        MoteurVLSM moteur = new MoteurVLSM();
        ArrayList<ResultatVLSM> resultats = moteur.genererPlan(ipDepart, besoins);

        for (ResultatVLSM r : resultats) {
            r.afficher();
        }
    }
}   

