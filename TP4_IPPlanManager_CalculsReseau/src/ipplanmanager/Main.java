/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 * @author ALANE WILFRID
 * TP4 : Tests complets des capacités, masques et classes réseau.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Initialisation de l'infrastructure
        InfrastructureReseau infra = new InfrastructureReseau("Labo Tests Reseau YFY");

        System.out.println("====================================================");
        System.out.println("   DÉBUT DES TESTS AUTOMATIQUES (TP4 SECTION 14)   ");
        System.out.println("====================================================\n");

        // 2. Création de plusieurs réseaux avec différents CIDR (Section 14)
     
        ReseauIP r1 = new ReseauIP("192.168.10.0", 24, "LAN Bureautique");
        
        // Test Classe B avec grand réseau
        ReseauIP r2 = new ReseauIP("172.16.0.0", 12, "Backbone Interne");
        
      
        ReseauIP r3 = new ReseauIP("10.0.0.0", 8, "Cloud Privé");
        
        // Test de masques spécifiques (CIDR 25 à 28 - Section 8.3)
        ReseauIP r4 = new ReseauIP("192.168.1.128", 26, "Sous-réseau WiFi Invité");
        ReseauIP r5 = new ReseauIP("10.50.0.0", 30, "Lien Point-à-Point (WAN)");

        // 3. Ajout des réseaux via des objets SousReseau (Section 12.2)
        infra.ajouterSousReseau(new SousReseau("SR-ADMIN", r1));
        infra.ajouterSousReseau(new SousReseau("SR-CORE", r2));
        infra.ajouterSousReseau(new SousReseau("SR-WIFI", r3));
        infra.ajouterSousReseau(new SousReseau("SR-GUEST", r4));
        infra.ajouterSousReseau(new SousReseau("SR-WAN", r5));

       
        // On vérifie : Classe, Masque décimal et Capacité [cite: 321, 329]
        infra.afficher();

        // 5. Test manuel de la méthode estReseauPrive (Section 15)
        System.out.println("\n====================================================");
        System.out.println("   VÉRIFICATION DES ADRESSES PRIVÉES (SECTION 15)   ");
        System.out.println("====================================================");
        
        testerPrive("10.0.0.5");
        testerPrive("172.20.10.1");
        testerPrive("192.168.1.1");
        testerPrive("8.8.8.8"); // Devrait être false
    }

    /**
     * Méthode utilitaire de test pour la propreté du code
     */
    public static void testerPrive(String ip) {
        boolean resultat = CalculateurReseau.estReseauPrive(ip);
        System.out.println("L'adresse " + ip + " est privée ? -> " + (resultat ? "OUI" : "NON"));
    }
}

