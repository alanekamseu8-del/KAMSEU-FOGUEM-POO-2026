/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.model;

/**
 * Classe représentant le résultat du calcul VLSM pour un besoin spécifique.
 * Elle contient les informations d'adressage et permet de calculer la marge d'hôtes.
 */
public class ResultatVLSM {
    private String nomBesoin;
    private String adresseReseau;
    private int cidr;
    private String masqueDecimal;
    private int capacite;
    private int hotesDemandes;

    // Constructeur complet 
    public ResultatVLSM(String nomBesoin, String adresseReseau, int cidr, 
                        String masqueDecimal, int capacite, int hotesDemandes) {
        this.nomBesoin = nomBesoin;
        this.adresseReseau = adresseReseau;
        this.cidr = cidr;
        this.masqueDecimal = masqueDecimal;
        this.capacite = capacite;
        this.hotesDemandes = hotesDemandes;
    }

    // Getters pour accéder aux propriétés 
    public String getNomBesoin() {
        return nomBesoin;
    }

    public String getAdresseReseau() {
        return adresseReseau;
    }

    public int getCidr() {
        return cidr;
    }

    public String getMasqueDecimal() {
        return masqueDecimal;
    }

    public int getCapacite() {
        return capacite;
    }

    public int getHotesDemandes() {
        return hotesDemandes;
    }

    /**
     * Calcule la marge d'adresses disponibles (Capacité - Hotes demandés)[cite: 146].
     */
    public int getMarge() {
        return capacite - hotesDemandes;
    }

    /**
     * Affiche les détails du résultat dans la console[cite: 149, 156, 179].
     */
    public void afficher() {
        System.out.println(nomBesoin + " -> " + adresseReseau + "/" + cidr + 
                           " | Masque : " + masqueDecimal + 
                           " | Demandés : " + hotesDemandes + 
                           " | Capacité : " + capacite + 
                           " | Marge : " + getMarge());
    }

    public void vocher() {
        
    }
}