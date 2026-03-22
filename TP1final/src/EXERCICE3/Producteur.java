package EXERCICE3;

public class Producteur implements Runnable {
    private File<Integer> file;

    public Producteur(File<Integer> file) {
        this.file = file;
    }

    public void run() {
        int valeur = 0;
        try {
            while (true) {
                file.Deposit(valeur++);
                Thread.sleep(800);
            }
        } catch (InterruptedException e) {  
        }
    }
}