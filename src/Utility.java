import java.io.*;

public class Utility{
    public static int leggiIntero(String messaggio) {
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        int numero = 0;
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                numero = Integer.parseInt(reader.readLine().trim());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Errore: inserisci un intero.");
            } catch (IOException e) {
                System.out.println("Errore: " + e.getMessage());
            }
        } while (!valido);
        return numero;
    }
    public static int mostraMenu(String titolo, String voceZero, String[] opzioni) {
        System.out.println("\n===========================================");
        System.out.println(" " + titolo.toUpperCase());
        System.out.println("===========================================");
        for (int i = 0; i < opzioni.length; i++) {
            System.out.println((i + 1) + ". " + opzioni[i]);
        }
        System.out.println("0. " + voceZero);
        System.out.println("===========================================");
        return leggiIntero("Scegli un'opzione: ");
    }

}