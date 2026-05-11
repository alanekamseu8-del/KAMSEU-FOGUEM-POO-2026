/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.repository;

import ipplanmanager.model.ResultatVLSM;
import ipplanmanager.model.VLAN;
import ipplanmanager.model.Recommandation;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Classe responsable de la sauvegarde des résultats dans des fichiers. [cite: 154]
 * Elle est placée dans le package ipplanmanager.repository. [cite: 155]
 */
public class FichierPlanRepository {

    /**
     * Enregistre les résultats VLSM dans un fichier CSV. [cite: 245]
     */
    public void sauvegarderPlanCSV(ArrayList<ResultatVLSM> resultats, String cheminFichier) throws IOException {
        FileWriter writer = new FileWriter(cheminFichier); 
        // Entête du fichier CSV [cite: 180]
        writer.write("Nom;AdresseReseau;CIDR;Capacite\n"); 
        
        for (ResultatVLSM resultat : resultats) { 
            writer.write(resultat.getNomBesoin() + ";"
                    + resultat.getAdresseReseau() + ";"
                    + resultat.getCidr() + ";"
                    + resultat.getCapacite() + "\n"); 
        }
        writer.close(); 
    }

    /**
     * Enregistre les VLANs dans un fichier CSV. [cite: 246]
     */
    public void sauvegarderVLANsCSV(ArrayList<VLAN> vlans, String cheminFichier) throws IOException {
        FileWriter writer = new FileWriter(cheminFichier); 
        // Entête du fichier CSV [cite: 195]
        writer.write("ID;Nom;AdresseReseau;CIDR;Capacite\n"); 
        
        for (VLAN vlan : vlans) { 
            if (vlan.getReseauAssocie() != null) { 
                writer.write(vlan.getId() + ";"
                        + vlan.getNom() + ";"
                        + vlan.getReseauAssocie().getAdresseReseau() + ";"
                        + vlan.getReseauAssocie().getCidr() + ";"
                        + vlan.getReseauAssocie().getCapacite() + "\n"); 
            }
        }
        writer.close(); 
    }

    /**
     * Enregistre les recommandations dans un fichier texte. [cite: 248]
     */
    public void sauvegarderRecommandations(ArrayList<Recommandation> recommandations, String cheminFichier) throws IOException {
        FileWriter writer = new FileWriter(cheminFichier); 
        writer.write("===== RECOMMANDATIONS IPPLAN-MANAGER =====\n\n"); 
        
        if (recommandations.isEmpty()) { 
            writer.write("Aucune recommandation particulière.\n"); 
        } else {
            for (Recommandation recommandation : recommandations) { 
                writer.write("[" + recommandation.getPriorite() + "] "
                        + recommandation.getTitre() + " : "
                        + recommandation.getMessage() + "\n"); 
            }
        }
        writer.close(); 
    }
}