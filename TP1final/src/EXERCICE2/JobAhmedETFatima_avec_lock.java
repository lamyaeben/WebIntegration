package EXERCICE2;
import java.util.concurrent.locks.ReentrantLock;

public class JobAhmedETFatima_avec_lock implements Runnable {
	Compte compte ;
	private String nom ;
	private ReentrantLock lock ;
	
	public JobAhmedETFatima_avec_lock (Compte comptecommun ,String name, ReentrantLock lock ) {
		this.compte= comptecommun ;
		this.nom = name;
		this.lock = lock;
	}
	
	public void run() {
		for (int i = 0; i < 10; i++) { 
	        doRetrait(10);              
	    }}
	public void doRetrait(int montant) {
		try {
			lock.lock();
		if(compte.getsolde()<montant) {
			   System.out.println(nom + "solde insuffisant");
		   }
		   else { 
			Thread.sleep(200); 
			System.out.println(nom + " retire " + montant);
            compte.retirer(montant);}
		}catch(Exception e ) {} 
		finally {lock.unlock();}	
	}	
}
