public class Main {
    public static void main(String[] args) {
        String[] opzioni = {"Calcola area Rettangolo","Calcola superficie Parallelepipedo"};
        int scelta;
        do {
            scelta = InputUtility.mostraMenu("MENU FIGURE GEOMETRICHE","Esci",opzioni);
            switch (scelta) {
                case 1:
                    double base = InputUtility.leggiDouble("Inserisci la base: ");
                    double altezza = InputUtility.leggiDouble("Inserisci l'altezza: ");
                    Rettangolo r = new Rettangolo(base, altezza);
                    System.out.println("Area: " + r.calcolaArea());
                    r.calcolaPerimetro();
                    r.calcolaDiagonale();
                    break;
                case 2:
                    double b = InputUtility.leggiDouble("Inserisci la base: ");
                    double h = InputUtility.leggiDouble("Inserisci l'altezza: ");
                    double p = InputUtility.leggiDouble("Inserisci la profondità: ");
                    Parallelepipedo par = new Parallelepipedo(b, h, p);
                    System.out.println("Superficie: " + par.calcolaArea()+"\nProf");
                    break;
                case 0:
                    System.out.println("Programma terminato.");
                    break;
                default:
                    System.out.println("Scelta non valida.");
            }
        } while (scelta != 0);
    }
}

