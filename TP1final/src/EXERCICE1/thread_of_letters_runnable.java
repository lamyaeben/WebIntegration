package EXERCICE1;

public class thread_of_letters_runnable implements Runnable   {

	public void run () {
	for (char i = 'a' ; i<='z' ; i++) {
		System.out.println("la lettre :"+i);	
		}}
}
