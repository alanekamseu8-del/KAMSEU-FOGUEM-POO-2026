/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author ALANE WILFRID
 */
public class CalculateurReseau {

    // Calcule le nombre d'hôtes utilisables pour un CIDR donné [cite: 265-281]
    public static int calculerNombreHotes(int cidr) {
        if (cidr < 0 || cidr > 32) {
            return 0; 
        }
        int bitsHotes = 32 - cidr; 
        if (bitsHotes == 0) {
            return 1; 
        }
        return (int) Math.pow(2, bitsHotes) - 2;
    }

    // Détermine le plus petit CIDR capable de contenir un nombre d'hôtes [cite: 283-291]
    public static int calculerCidrPourHotes(int nombreHotes) {
        for (int cidr = 32; cidr >= 0; cidr--) { 
            int capacite = calculerNombreHotes(cidr); 
            if (capacite >= nombreHotes) { 
                return cidr; 
            }
        }
        return -1; 
    }

    public static String obtenirMasqueDecimal(int cidr) {
        int masque = 0xffffffff << (32 - cidr); 
        int octet1 = (masque >>> 24) & 255; 
        int octet2 = (masque >>> 16) & 255; 
        int octet3 = (masque >>> 8) & 255; 
        int octet4 = masque & 255; 
        return octet1 + "." + octet2 + "." + octet3 + "." + octet4; 
    }

  
    public static int convertirIpEnEntier(String ip) {
        String[] parties = ip.split("\\."); 
        int resultat = 0; 
        for (int i = 0; i < 4; i++) { 
            resultat = resultat * 256 + Integer.parseInt(parties[i]); 
        }
        return resultat; 
    }
    public static String convertirEntierEnIp(int valeur) {
        int octet1 = (valeur >>> 24) & 255; 
        int octet2 = (valeur >>> 16) & 255; 
        int octet3 = (valeur >>> 8) & 255;
        int octet4 = valeur & 255; 
        return octet1 + "." + octet2 + "." + octet3 + "." + octet4; 
    }
// --- AJOUTS DANS CALCULATEURRESEAU ---

/**
 * Calcule la première adresse utilisable d'un sous-réseau.
 * Règle : Adresse Réseau + 1
 */
public static String calculerPremiereAdresseUtilisable(String adresseReseau) {
    int adresseEntier = convertirIpEnEntier(adresseReseau);
    return convertirEntierEnIp(adresseEntier + 1);
}

/**
 * Calcule la dernière adresse utilisable d'un sous-réseau.
 * Règle : Adresse de Broadcast - 1
 */
public static String calculerDerniereAdresseUtilisable(String adresseReseau, int cidr) {
    int adresseEntier = convertirIpEnEntier(adresseReseau);
    int tailleBloc = calculerTailleBloc(cidr);
    
    // L'adresse de broadcast est la dernière adresse du bloc
    int adresseBroadcast = adresseEntier + tailleBloc - 1;
    
    // La dernière utilisable est juste avant le broadcast
    return convertirEntierEnIp(adresseBroadcast - 1);
}

    public static int calculerTailleBloc(int cidr) {
        return (int) Math.pow(2, 32 - cidr); 
    }
    }

