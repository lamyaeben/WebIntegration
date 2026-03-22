package Bankserver;


public class Comptes {

    private int solde;
    private String name;

    public Comptes() {
    }
    public Comptes(int b, String s) {
        this.solde = b;
        this.name = s;
    }
    public int getSolde() {
        return solde;
    }
    public String getName() {
        return name;
    }
}
