package EXERCICE1;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;
public class Client {
	public static void main(String[] args) throws Exception {
		try (Socket s = new Socket("localhost",9000);
				Scanner in = new Scanner(s.getInputStream())) {
			System.out.println("Le proverbe recu par le client est "+ in.nextLine());
			 
		}catch(IOException e) {
			throw new Exception(e);
		}
	}

}
