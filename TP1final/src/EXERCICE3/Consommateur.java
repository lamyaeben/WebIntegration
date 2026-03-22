package EXERCICE3;

public class Consommateur implements Runnable {
    private File<Integer> file;

    public Consommateur(File<Integer> file) {
        this.file = file;
    }

    public void run() {
        try {
            while (true) {
                Integer valeur = file.retirer();
                System.out.println("Consommé : " + valeur);
                Thread.sleep(800);
                
            }
        } catch (InterruptedException e) {
       
        }
    }
}