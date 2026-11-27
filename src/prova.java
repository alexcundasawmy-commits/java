
public class prova {

    public static void main(String[] args) {

        String nome;
        String disciplina;
        int giri;
        int risp;
        double sec;
        double x;
        double y;
        double z;

        SchedaAllenamento atleta;

        nome = Utility.leggiStringa("Inserisci il nome dell'atleta: ");

        disciplina = Utility.leggiStringa("Inserisci la sua disciplina: ");

        giri = Utility.leggiIntero("Inserisci il numero massimo dei giri che puo' fare: ");

        atleta = new SchedaAllenamento(nome, disciplina, giri);

        do {

            System.out.println("\n00) Esci");
            System.out.println("01) Registra nuovo giro");
            System.out.println("02) Visualizza dettagli dell'atleta");
            System.out.println("03) Visualizza statistiche sui giri");
            System.out.println("04) Modifica il tempo di un giro");

            risp = Utility.leggiInteroRange("Scegli un'opzione: ", 0, 4);

            if (risp == 0) {

                System.out.println("Stiamo uscendo...");

            } else if (risp == 1) {

                sec = Utility.leggiDouble("Inserisci il tempo del giro: ");
                atleta.regGiro(sec);

            } else if (risp == 2) {

                atleta.visualizza();

            } else if (risp == 3) {

                x = atleta.tempoTot();
                y = atleta.tempoMigl();
                z = atleta.tempoMed();

                System.out.println("Il tempo totale e': " + x
                        + "\nIl tempo migliore e': " + y
                        + "\nIl tempo medio e': " + z);

            } else if (risp == 4) {

                giri = Utility.leggiIntero("Quale giro vuoi modificare? ");

                sec = Utility.leggiDouble("Inserisci il nuovo tempo del giro: ");

                atleta.tempoMod(giri, sec);

            }

        } while (risp != 0);
    }
}
