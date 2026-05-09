/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanger;

/**
 *
 * @author ALANE WILFRID
 */
public class Main {
   
    public static void main(String[] args) {
       
        System.out.println("===== IPPlan-Manager: TP1 =====");
        System.out.println("Découverte des premières classes du projet");
        System.out.println("===============================");


        ReseauIP reseauPrincipal = new ReseauIP("192.168.1.0", 24, "Réseau principal du laboratoire IRT");
        ReseauIP reseauSecondaire = new ReseauIP("10.0.0.0", 20, "Réseau WiFi Invités");


        AdresseIP ipR1 = new AdresseIP("192.168.1.1");
        AdresseIP ipSrv = new AdresseIP("192.168.1.10");
        AdresseIP ipPc1 = new AdresseIP("192.168.1.50");
        AdresseIP ipSw = new AdresseIP("192.168.1.2");
        AdresseIP ipAp = new AdresseIP("192.168.1.3");
        AdresseIP ipPcSupp = new AdresseIP("10.0.0.15");


        InterfaceReseau intR1 = new InterfaceReseau("eth0", ipR1);
        intR1.activer();

        InterfaceReseau intSrv = new InterfaceReseau("eth0", ipSrv);
        intSrv.activer();


        InterfaceReseau intPc1 = new InterfaceReseau("wlan0", ipPc1);


        InterfaceReseau intSw = new InterfaceReseau("gig0/1", ipSw);
        intSw.activer();

        InterfaceReseau intAp = new InterfaceReseau("eth0", ipAp);
        intAp.activer();

        InterfaceReseau intPcSupp = new InterfaceReseau("wlan0", ipPcSupp);
        intPcSupp.activer();


        InterfaceReseau intSansIP = new InterfaceReseau("eth1", null);
        intSansIP.activer();


        Equipement routeur = new Equipement("R1 EDGE", "Routeur", intR1);
        Equipement serveur = new Equipement("SRV DNS", "Serveur", intSrv);
        Equipement client = new Equipement("PC_ADMIN", "Poste client", intPc1);
        

        Equipement switchPrincipal = new Equipement("SW_COEUR", "Switch", intSw);
        Equipement pointAcces = new Equipement("AP_ETAGE1", "Point d'accès WiFi", intAp);
        Equipement clientSupp = new Equipement("LAPTOP_PRO", "Poste client", intPcSupp);
        Equipement equipementTest = new Equipement("TEST_BENCH", "Station de test", intSansIP);


        System.out.println("----- RÉSEAUX CRÉÉS -----");
        reseauPrincipal.afficher();
        System.out.println();
        reseauSecondaire.afficher();

        System.out.println("\n----- DÉTAILS DES ÉQUIPEMENTS -----");


        routeur.afficher();
        System.out.println();
        serveur.afficher();
        System.out.println();
        client.afficher();
        System.out.println();


        switchPrincipal.afficher();
        System.out.println();
        pointAcces.afficher();
        System.out.println();
        clientSupp.afficher();
        System.out.println();
        equipementTest.afficher(); 
    }
}