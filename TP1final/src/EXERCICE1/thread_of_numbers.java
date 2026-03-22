package EXERCICE1;

public class thread_of_numbers extends Thread {
	public thread_of_numbers() {
		super();
	}
	public thread_of_numbers (String n) {
		super(n);
	}
	public void run () {
	for (int j = 1 ; j<=10 ; j++) {
		System.out.println("le chiffre  :"+j);	
		}
	}

}
