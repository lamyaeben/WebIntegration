package EXERCICE1;

public class Main {

	public static void main(String[] args) {
		// traitements_sequentiels();
		//traitements_concurrents();
		runnable();
		// affichage_des_chiffres_se_termine_avant ();
					
	}
	public static void  traitements_sequentiels() {
			for(int i =0 ; i<=10 ;i++) {
				System.out.println("le nombre :"+i);
			}
			for (char j = 'a' ; j<='z' ; j++) {
			System.out.println("la lettre :"+j);	
			}
		}
	
	public static void traitements_concurrents() {
		Thread T1 = new thread_of_letters("thread1");
		Thread T2 = new thread_of_numbers("thread2");
		T1.setPriority(Thread.MAX_PRIORITY);
        T2.setPriority(Thread.MIN_PRIORITY);
		T1.start();
		T2.start();
		
	    try {
		T1.join();
		T2.join();
		}catch(Exception e ) {} ;
	}
	
	public static void runnable() {
        Thread t1 = new Thread(new thread_of_letters_runnable() );
        t1.start();
        Thread t2 = new Thread(new thead_of_numbers_runnable());
        t2.start();
        try {
    		t1.join();
    		t2.join();
    		}catch(Exception e ) {} ;
    }
	
	public static void affichage_des_chiffres_se_termine_avant () {
		Thread T1 = new thread_of_letters("thread1");
		Thread T2 = new thread_of_numbers("thread2");
		T2.start();
		T1.start();
		try {
			T1.join();
		} catch (InterruptedException e) {	
			e.printStackTrace();
		}
	    }
	}

	


