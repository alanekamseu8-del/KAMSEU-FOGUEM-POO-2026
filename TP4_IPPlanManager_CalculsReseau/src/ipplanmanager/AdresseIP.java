/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author ALANE WILFRID
 */
public class AdresseIP {
  private String valeur;

    public AdresseIP(String valeur) {
        setValeur(valeur);
    }

    public String getValeur() {
        return valeur;
    }

    public void setValeur(String valeur) {
        if (valeur == null || valeur.isEmpty()) {
            System.out.println("Erreur: adresse IP invalide.");
            this.valeur = "0.0.0.0";
        } else {
            this.valeur = valeur;
        }
    }

    /**
     * Vérifie si l'adresse est une adresse locale (commence par 192.)
     * @return true si locale, false sinon
     */
    public boolean estAdresseLocale() {
        if (this.valeur != null && this.valeur.startsWith("192.")) {
            return true; 
        }
        return false; 
    }

    public void afficher() {
        System.out.println("Adresse IP : " + valeur);
    }
}    
  

