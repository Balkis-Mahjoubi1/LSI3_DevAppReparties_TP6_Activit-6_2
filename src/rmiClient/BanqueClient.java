package rmiClient;

import javax.naming.Context;
import javax.naming.InitialContext;

import metier.Compte;
import rmiService.IBanque;

public class BanqueClient {

    public static void main(String[] args) {
        try {
            // Initialisation du contexte JNDI
            Context ctx = new InitialContext();

            // Récupération du stub distant
            IBanque stub = (IBanque) ctx.lookup("BANQUE");

            System.out.println("Connexion au service RMI réussie !");

            // Test de conversion
            double res = stub.convertir(100);
            System.out.println(" 100 EUR = " + res + " MAD");

            // Test de consultation d’un compte
            Compte c = stub.consulterCompte(5);
            System.out.println(" Compte reçu : " + c);

        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
