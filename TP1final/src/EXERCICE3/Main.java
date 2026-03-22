package EXERCICE3;


	public class Main {

	    public static void main(String[] args) {
	        File<Integer> file = new File<>(5);
	        Thread prod1 = new Thread(new Producteur(file));
	        Thread prod2 = new Thread(new Producteur(file));
	        Thread cons1 = new Thread(new Consommateur(file));
	        Thread cons2 = new Thread(new Consommateur(file));
	        prod1.start();
	        prod2.start();
	        cons1.start();
	        cons2.start();
	        
	    }
	}
