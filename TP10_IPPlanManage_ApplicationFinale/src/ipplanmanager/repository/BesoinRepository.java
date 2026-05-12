/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.repository;

import ipplanmanager.model.BesoinReseau;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Classe responsable du chargement et de la sauvegarde des besoins réseau.
 */
public class BesoinRepository {

    /**
     * Lit un fichier CSV et transforme chaque ligne en objet BesoinReseau.
     */
    public ArrayList<BesoinReseau> chargerBesoins(String cheminFichier) throws IOException {
        ArrayList<BesoinReseau> besoins = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(cheminFichier))) {
            // Lecture de la première ligne (l'entête) pour l'ignorer
            String ligne = reader.readLine();
            
            // Lecture des lignes de données
            while ((ligne = reader.readLine()) != null) {
                // Découpage de la ligne par le séparateur point-virgule
                String[] colonnes = ligne.split(";");
                
                if (colonnes.length == 2) {
                    String nom = colonnes[0];
                    int hotes = Integer.parseInt(colonnes[1].trim());
                    besoins.add(new BesoinReseau(nom, hotes));
                }
            }
        }
        return besoins;
    }

    /**
     * Sauvegarde la liste des besoins dans un fichier CSV avec en-tête.
     * @param besoins La liste des besoins à enregistrer
     * @param cheminFichier Chemin du fichier de destination
     * @throws IOException Si une erreur d'écriture survient
     */
    public void sauvegarderBesoins(ArrayList<BesoinReseau> besoins, String cheminFichier) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier))) {
            // 1. Écriture de l'en-tête pour rester cohérent avec la méthode chargerBesoins
            writer.write("Nom;NombreHotes");
            writer.newLine();

            // 2. Écriture des données
            for (BesoinReseau besoin : besoins) {
                String ligne = besoin.getNom() + ";" + besoin.getNombreHotes();
                writer.write(ligne);
                writer.newLine();
            }
            writer.flush();
        }
    }
}
