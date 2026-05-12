/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager.main;

import ipplanmanager.service.ApplicationIPPlanManager;

/**
 * Classe principale qui sert de point d'entrée à l'application IPPlan-Manager.
 * Elle est volontairement courte pour séparer le lancement de la logique métier.
 */
public class Main {

    public static void main(String[] args) {
        // Initialisation de l'orchestrateur de l'application
        ApplicationIPPlanManager application = new ApplicationIPPlanManager();
        
        // Lancement du menu et de la logique globale
        application.demarrer();
    }
}
