
public class SchedaAllenamento {

    private String nome;
    private String disciplina;
    private double tempo[];
    private int numgiri;

    public SchedaAllenamento(String nome, String disc, int maxgiri) {
        this.disciplina = disc;
        this.nome = nome;
        this.numgiri = 0;
        this.tempo = new double[maxgiri];
    }

    public String setNome() {
        return this.nome;
    }

    public void getNome(String nome) {
        this.nome = nome;
    }

    public void getDisc(String disc) {
        this.disciplina = disc;
    }

    public String setDisc() {
        return this.disciplina;
    }

    public boolean regGiro(double sec) {
        if(this.numgiri < this.tempo.length) {
            this.tempo[this.numgiri] = sec;
            this.numgiri++;
            return false;
        } else {
            System.out.println("Non si puo' aggiungere il tempo, il numero dei giri e' stato raggiunto.");
            return true;
        }
    }

    public double tempoTot() {
        double tot = 0;

        for(int i = 0; i < this.numgiri; i++) {
            tot += this.tempo[i];
        }

        return tot;
    }

    public double tempoMed() {
        if(this.numgiri == 0) {
            return 0.0;
        }

        return tempoTot() / this.numgiri;
    }

    public double tempoMigl() {
        if(this.numgiri == 0) {
            return 0.0;
        }

        double migliore = this.tempo[0];

        for(int i = 1; i < this.numgiri; i++) {
            if(this.tempo[i] < migliore) {
                migliore = this.tempo[i];
            }
        }

        return migliore;
    }

    public void tempoMod(int x, double newsec) {
        if(x > 0 && x <= this.numgiri) {
            this.tempo[x - 1] = newsec;
        } else {
            System.out.println("Numero del giro non valido.");
        }
    }

    public void visualizza() {
        System.out.println("Atleta:" + this.nome
                + "\nDisciplina:" + this.disciplina
                + "\nGiri:" + this.numgiri + "/" + this.tempo.length);
    }
}
