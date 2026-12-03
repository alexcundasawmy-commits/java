public class Parallelepipedo extends Rettangolo {
    private double profondita;
    public Parallelepipedo(double base, double altezza, double profondita) {
        super(base, altezza);
        this.profondita=profondita;
    }
    public double CalcolaArea(){
        double Area;
        Area=2*((base*altezza)+(base*this.profondita)+(altezza*this.profondita));
        return Area;
    }
    public double CalcolaVolume(){
        double volume;
        volume=base*altezza*this.profondita;
        return volume;
    }
    public void getProfondita(double prof){
        this.profondita=prof;
    }
    public double setProfondita(){
        return this.profondita;
    }
}
