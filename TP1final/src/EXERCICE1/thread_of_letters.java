package EXERCICE1;

public class thread_of_letters extends Thread {
	public thread_of_letters() {
		super();
	}
	public thread_of_letters(String n) {
		super(n);
	}
	public void run () {
	for (char i = 'a' ; i<='z' ; i++) {
		System.out.println("la lettre :"+i);	
		}}

}
