/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 * Classe représentant le résultat d'un calcul VLSM.
 * Modifiée pour inclure le besoin initial afin de permettre l'analyse des marges.
 */
public class ResultatVLSM {
    private String nomBesoin;
    private String adresseReseau;
    private int cidr;
    private String masqueDecimal;
    private int capacite; // Capacité totale du sous-réseau calculé
    private int hotesDemandes; // BESOIN INITIAL (ex: 120 hôtes)
    
    private String premiereAdresseUtilisable;
    private String derniereAdresseUtilisable;

    // Constructeur mis à jour avec hotesDemandes en 2ème position
    public ResultatVLSM(String nomBesoin, int hotesDemandes, String adresseReseau, int cidr, 
                        String masqueDecimal, int capacite, 
                        String premiereAdresseUtilisable, String derniereAdresseUtilisable) {
        this.nomBesoin = nomBesoin;
        this.hotesDemandes = hotesDemandes; // Très important pour RecommandationMargeAdresse
        this.adresseReseau = adresseReseau;
        this.cidr = cidr;
        this.masqueDecimal = masqueDecimal;
        this.capacite = capacite;
        this.premiereAdresseUtilisable = premiereAdresseUtilisable;
        this.derniereAdresseUtilisable = derniereAdresseUtilisable;
    }

    // Accesseurs (Getters)
    public String getNomBesoin() { return nomBesoin; }
    
    // CE GETTER SUPPRIME L'ERREUR DANS RECOMMANDATIONMARGEADRESSE
    public int getHotesDemandes() { return hotesDemandes; }
    
    public String getAdresseReseau() { return adresseReseau; }
    public int getCidr() { return cidr; }
    public String getMasqueDecimal() { return masqueDecimal; }
    public int getCapacite() { return capacite; }
    public String getPremiereAdresseUtilisable() { return premiereAdresseUtilisable; }
    public String getDerniereAdresseUtilisable() { return derniereAdresseUtilisable; }

    public void afficher() {
        System.out.println(nomBesoin + " (Demandé: " + hotesDemandes + ") -> " + adresseReseau + "/" + cidr);
        System.out.println("   Masque : " + masqueDecimal + " | Capacité : " + capacite + " hôtes");
        System.out.println("   Plage  : " + premiereAdresseUtilisable + " à " + derniereAdresseUtilisable);
        System.out.println("---------------------------------------------------------");
    }
}