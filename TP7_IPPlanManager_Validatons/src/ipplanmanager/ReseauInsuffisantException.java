/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 * Exception déclenchée lorsque les besoins dépassent la capacité du réseau.
 * @author ALANE WILFRID
 */
public class ReseauInsuffisantException extends Exception {
    
    public ReseauInsuffisantException(String message) {
        super(message);
    }
}
