/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author ALANE WILFRID
 */
public class ResultatVLSM {
 private String nomBesoin;
    private String adresseReseau;
    private int cidr;
    private String masqueDecimal;
    private int capacite;
    
    // Nouveaux attributs demandés
    private String premiereAdresseUtilisable;
    private String derniereAdresseUtilisable;

    // Constructeur mis à jour [cite: 191-196]
    public ResultatVLSM(String nomBesoin, String adresseReseau, int cidr, 
                        String masqueDecimal, int capacite, 
                        String premiereAdresseUtilisable, String derniereAdresseUtilisable) {
        this.nomBesoin = nomBesoin;
        this.adresseReseau = adresseReseau;
        this.cidr = cidr;
        this.masqueDecimal = masqueDecimal;
        this.capacite = capacite;
        this.premiereAdresseUtilisable = premiereAdresseUtilisable;
        this.derniereAdresseUtilisable = derniereAdresseUtilisable;
    }

    // Accesseurs (Getters) [cite: 209-224]
    public String getNomBesoin() { return nomBesoin; }
    public String getAdresseReseau() { return adresseReseau; }
    public int getCidr() { return cidr; }
    public String getMasqueDecimal() { return masqueDecimal; }
    public int getCapacite() { return capacite; }
    
    public String getPremiereAdresseUtilisable() { 
        return premiereAdresseUtilisable; 
    }
    
    public String getDerniereAdresseUtilisable() { 
        return derniereAdresseUtilisable; 
        
    }

    public void afficher() {
        System.out.println(nomBesoin + " -> " + adresseReseau + "/" + cidr);
        System.out.println("   Masque : " + masqueDecimal + " | Capacité : " + capacite + " hôtes");
        System.out.println("   Plage  : " + premiereAdresseUtilisable + " à " + derniereAdresseUtilisable);
        System.out.println("---------------------------------------------------------");
    }
}   

