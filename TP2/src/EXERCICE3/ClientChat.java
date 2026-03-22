package EXERCICE3;


import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientChat {
	public static void main(String[] args) throws Exception {
		try (Socket s = new Socket("localhost",6666);
		    Scanner in = new Scanner(s.getInputStream())) {
			PrintWriter out = new PrintWriter(s.getOutputStream(),true);

 
try (Scanner sc = new Scanner(System.in)) {
	System.out.print("Entrez votre pseudo : ");
      String pseudo = sc.nextLine();
      out.println(pseudo);
      
      new Thread(() -> {
			try {
			    String msg;
			    while ((msg = in.nextLine()) != null) {
			        System.out.println(msg);
			    }
			} catch (Exception e) {
			}
      }).start();

      
      while (true) {
			String message = sc.nextLine();
			out.println(pseudo + " : " + message);
      }
}
		}
	    }
	
	

	}