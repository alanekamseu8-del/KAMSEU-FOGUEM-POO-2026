/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author ALANE WILFRID
 */
public class Main {


    public static void main(String[] args) {
        System.out.println("===== TP2: Tests Avancés Encapsulation =====");

        AdresseIP ipValide = new AdresseIP("172.16.0.1");
        AdresseIP ipInvalide = new AdresseIP(""); 

        InterfaceReseau eth0 = new InterfaceReseau("Interface_WAN", ipValide); 
        InterfaceReseau eth1 = new InterfaceReseau(null, ipInvalide); 

      
        Equipement routeur = new Equipement("Routeur_Principal", "Cisco", eth0); 
        Equipement serveur = new Equipement("Serveur_Data", "Linux", eth1);
        Equipement switchTech = new Equipement(null, null, null); 

       
        System.out.println("\n--- Modification des équipements existants ---");
        
     
        serveur.setNom("Serveur_Production"); 
        serveur.setType("Windows Server"); 
        
        
        eth1.setNom("eth1"); 
        eth1.activer(); 

     
        ReseauIP lan = new ReseauIP("192.168.10.0", 24, "LAN Bureautique"); 
        
       
        ReseauIP guest = new ReseauIP("10.0.0.0", 45, null); 

        
        System.out.println("\n--- État Final des Équipements ---");
        routeur.afficher(); 
        System.out.println("---------------------------------");
        serveur.afficher();
        System.out.println("---------------------------------");
        switchTech.afficher();

        System.out.println("\n--- État Final des Réseaux ---");
        lan.afficher(); 
        System.out.println("---------------------------------");
        guest.afficher(); 
        // Test de la méthode estAdresseLocale
AdresseIP ipLocale = new AdresseIP("192.168.1.50");
AdresseIP ipPublique = new AdresseIP("8.8.8.8");

System.out.println("L'adresse " + ipLocale.getValeur() + " est locale ? " + ipLocale.estAdresseLocale()); 
// Devrait afficher true

System.out.println("L'adresse " + ipPublique.getValeur() + " est locale ? " + ipPublique.estAdresseLocale()); 
// Devrait afficher false
    }
}  