
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class InputUtility {

    private static BufferedReader reader =
        new BufferedReader(new InputStreamReader(System.in));
    public static int mostraMenu(String titolo, String voceZero, String[] opzioni) {

        System.out.println("\n================================");
        System.out.println(" " + titolo.toUpperCase());
        System.out.println("================================");

        for (int i = 0; i < opzioni.length; i++) {
            System.out.println((i + 1) + ". " + opzioni[i]);
        }

        System.out.println("0. " + voceZero);
        System.out.println("================================");

        return leggiIntero("Scegli un'opzione: ");
    }
    public static int leggiIntero(String messaggio) {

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
                System.out.println("Errore di lettura.");
            }

        } while (!valido);

        return numero;
    }
    public static float leggiFloat(String messaggio) {

        float numero = 0;
        boolean valido = false;

        do {
            System.out.print(messaggio);

            try {
                String valore = reader.readLine().trim().replace(',', '.');
                numero = Float.parseFloat(valore);
                valido = true;

            } catch (NumberFormatException e) {
                System.out.println("Errore: inserisci un numero float.");

            } catch (IOException e) {
                System.out.println("Errore di lettura.");
            }

        } while (!valido);

        return numero;
    }
    public static double leggiDouble(String messaggio) {

        double numero = 0;
        boolean valido = false;

        do {
            System.out.print(messaggio);

            try {
                String valore = reader.readLine().trim().replace(',', '.');
                numero = Double.parseDouble(valore);
                valido = true;

            } catch (NumberFormatException e) {
                System.out.println("Errore: inserisci un numero double.");

            } catch (IOException e) {
                System.out.println("Errore di lettura.");
            }

        } while (!valido);

        return numero;
    }
}

