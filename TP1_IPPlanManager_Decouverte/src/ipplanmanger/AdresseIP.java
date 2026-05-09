/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanger;

/**
 *
 * @author ALANE WILFRID
 */
public class AdresseIP {
  String valeur;
    public AdresseIP(String valeur) {
        this.valeur = valeur;
    }
    public void afficher() {
        System.out.println("Adresse IP : " + valeur);
    }   
}
