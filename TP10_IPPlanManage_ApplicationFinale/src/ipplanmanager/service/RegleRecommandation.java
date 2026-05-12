/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ipplanmanager.service;

/**
 *
 * @author ALANE WILFRID
 */
 import ipplanmanager.model.Recommandation;
import ipplanmanager.model.VLAN;
public interface RegleRecommandation {
    Recommandation analyser(VLAN vlan);
}
