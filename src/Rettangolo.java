
public class Rettangolo {
	//attributi
	float base;
	float altezza;
	//metodi
	public void getBase(float prof){
        this.base=prof;
    }
    public double setBase(){
        return this.base;
    }
	public void getAltezza(float prof){
        this.altezza=prof;
    }
    public double setAltezza(){
        return this.altezza;
    }
	public Rettangolo(double base, double altezza) {
        this.base = (float) base;
        this.altezza = (float) altezza;
    }
	public float calcolaArea() {
		float area=base*altezza;
		return area;
	}
	
	public void calcolaPerimetro() {
		float perimetro=base*2+altezza*2;
		System.out.println("il perimetro e': "+perimetro);
	}
	
	public void calcolaDiagonale() {
		float diagonale= (float) Math.sqrt(Math.pow(base, 2)+Math.pow(altezza, 2));
		System.out.println("La diagonale e': "+diagonale);
	}
	
}
