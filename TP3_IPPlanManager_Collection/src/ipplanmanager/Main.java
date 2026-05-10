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
        InsfrastructureReseau infrastructure = new InsfrastructureReseau("Infrastructure YFY");
        ReseauIP reseauAdmin = new ReseauIP("192.168.1.0", 24, "Réseau admintration"); 
        ReseauIP reseauTech = new ReseauIP("192.168.2.0", 24, "Réseau technique"); 
        SousReseau admin = new SousReseau("ADMIN", reseauAdmin); 
        SousReseau tech = new SousReseau("TECH", reseauTech); 
        infrastructure.ajouterSousReseau(admin);
        infrastructure.ajouterSousReseau(tech);
        AdresseIP ip1 = new AdresseIP("192.168.1.1");
        AdresseIP ip2 = new AdresseIP("10.0.0.1");

        InterfaceReseau eth0 = new InterfaceReseau("eth0", ip1); 
        InterfaceReseau eth1 = new InterfaceReseau("eth1", ip2); 
        
        eth0.activer();
        eth1.activer();

     
        Equipement routeur = new Equipement("R1 EDGE", "Routeur"); 

        routeur.ajouterInterface(eth0);
        routeur.ajouterInterface(eth1);

        infrastructure.ajouterEquipement(routeur);

        infrastructure.afficher();
     // --- AJOUTS DEMANDÉS À L'ÉTUDIANT ---

// 1. Création d'un Switch avec plusieurs interfaces
Equipement switchPrincipal = new Equipement("SW-CORE-01", "Switch");
InterfaceReseau port1 = new InterfaceReseau("Gigabit0/1", new AdresseIP("192.168.1.2"));
InterfaceReseau port2 = new InterfaceReseau("Gigabit0/2", new AdresseIP("192.168.1.3"));
port1.activer();
port2.activer();
switchPrincipal.ajouterInterface(port1);
switchPrincipal.ajouterInterface(port2);
infrastructure.ajouterEquipement(switchPrincipal);

// 2. Création d'un Serveur avec plusieurs interfaces
Equipement serveurWeb = new Equipement("SRV-WEB-01", "Serveur");
InterfaceReseau eth0Srv = new InterfaceReseau("eth0", new AdresseIP("192.168.2.10"));
InterfaceReseau eth1Srv = new InterfaceReseau("eth1", new AdresseIP("192.168.2.11"));
eth0Srv.activer();
eth1Srv.activer();
serveurWeb.ajouterInterface(eth0Srv);
serveurWeb.ajouterInterface(eth1Srv);
infrastructure.ajouterEquipement(serveurWeb);

// 3. Création d'un troisième sous-réseau (WiFi)
ReseauIP reseauWifiIP = new ReseauIP("192.168.3.0", 24, "Réseau Sans Fil");
SousReseau wifi = new SousReseau("WiFi", reseauWifiIP);
infrastructure.ajouterSousReseau(wifi);

infrastructure.afficher(); 
// test 15 "travail supplémentaire"
infrastructure.rechercherEquipement("R1 EDGE");  // Devrait l'afficher
infrastructure.rechercherEquipement("PC-Inconnu"); // Devrait afficher "introuvable"


    }
}    
