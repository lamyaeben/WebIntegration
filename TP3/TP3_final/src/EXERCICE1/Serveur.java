package EXERCICE1;


	import java.rmi.Naming;
	import java.rmi.registry.LocateRegistry;

	public class Serveur {

	    public static void main(String[] args) {
	        try {
	            LocateRegistry.createRegistry(1099);

	            FIBO obj = new FIBO();

	            Naming.rebind("FibonacciService", obj);

	            System.out.println("Serveur prêt...");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
