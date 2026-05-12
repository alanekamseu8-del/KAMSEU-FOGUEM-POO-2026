/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.repository;

import ipplanmanager.model.ResultatVLSM;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FichierPlanRepository {

    /**
     * Sauvegarde le plan d'adressage complet dans un fichier CSV.
     * Inclut désormais les hôtes demandés et la marge technique.
     */
    public void sauvegarderPlanCSV(ArrayList<ResultatVLSM> resultats, String cheminFichier) throws IOException {
        // Initialisation du flux d'écriture [cite: 511]
        FileWriter writer = new FileWriter(cheminFichier);

        // Écriture de l'en-tête du fichier CSV 
        writer.write("Nom;AdresseReseau;CIDR;Masque;HotesDemandes;Capacite;Marge\n");

        // Parcours de la liste des résultats pour l'exportation [cite: 516]
        for (ResultatVLSM resultat : resultats) {
            writer.write(
                resultat.getNomBesoin() + ";" +        
                resultat.getAdresseReseau() + ";" +    
                resultat.getCidr() + ";" +             
                resultat.getMasqueDecimal() + ";" +    
                resultat.getHotesDemandes() + ";" +     
                resultat.getCapacite() + ";" +         
                resultat.getMarge() + "\n"            
            );
        }

        // Fermeture du fichier [cite: 531]
        writer.close();
    }
}
