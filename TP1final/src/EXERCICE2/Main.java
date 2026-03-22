package EXERCICE2;

import java.util.concurrent.locks.ReentrantLock;

public class Main {

	public static void main(String[] args) {
		 // Main1();
		 Main2();		 }
		public static void Main1() {
        Compte compteCommun = new Compte();

        JobAhmedEtFatima j1 = new JobAhmedEtFatima(compteCommun, "Ahmed");
        Thread Ahmed = new Thread(j1);
        JobAhmedEtFatima j2 = new JobAhmedEtFatima(compteCommun, "Fatima");
        Thread Fatima = new Thread(j2);
        Ahmed.start();
        Fatima.start();
		}
			
		public static void Main2() {
	        Compte compteCommun = new Compte();
	        ReentrantLock lock = new ReentrantLock(); 
			JobAhmedETFatima_avec_lock j1 = new JobAhmedETFatima_avec_lock(compteCommun, "Ahmed", lock);
	        Thread Ahmed = new Thread(j1);
	        JobAhmedETFatima_avec_lock j2 = new JobAhmedETFatima_avec_lock(compteCommun, "Fatima",lock);
	        Thread Fatima = new Thread(j2);
	        Ahmed.start();
	        Fatima.start();
			}

}