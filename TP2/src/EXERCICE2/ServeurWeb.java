/*package EXERCICE2;
import java.net.*;
import java.io.*;
public class ServeurWeb {
	public static void main(String[] args) throws Exception  {
		String corps = "<HTML><TITLE> Mon serveur </TITLE> <BODY>Cette page a été envoyée par mon <B>Serveur</B></BODY></HTML>";
	    
	    try (ServerSocket ss = new ServerSocket(8000)) {
			while(true) {
				System.out.println("Serveur démarré sur le port 8000");
				Socket sc = ss.accept();
				PrintWriter out = new PrintWriter(sc.getOutputStream(),true);
				out.println("HTTP/1.0 200 OK\\n\\n");
	            out.println();
	            out.println(corps);
				sc.close();
			}
		}
	}
}
/*

/*
package EXERCICE2;
import java.net.*;
import java.util.ArrayList;
import java.util.Random;
import java.io.*;
public class ServeurWeb {
	public static void main(String[] args) throws Exception  {
		String corps = "<HTML><TITLE> Mon serveur </TITLE> <BODY>Cette page a été envoyée par mon <B>Serveur</B></BODY></HTML>";
	    
	    try (ServerSocket ss = new ServerSocket(8000)) {
			while(true) {
				System.out.println("Serveur démarré sur le port 8000");
				Socket sc = ss.accept();
				PrintWriter out = new PrintWriter(sc.getOutputStream(),true);
				
	
				String ligne ;
				try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\HP\\Desktop\\test1.txt"))) {
					while ((ligne = br.readLine()) != null ) {
						 out.println(ligne);}
				}
				sc.close();
			}
		}
	}
} */
package EXERCICE2;

import java.net.*;

public class ServeurWeb {
    public static void main(String[] args) throws Exception {
        try (ServerSocket ss = new ServerSocket(8000)) {
			System.out.println("Serveur démarré sur le port 8000");
			while (true) {
			    Socket client = ss.accept();
			    new Clienti(client).start();
			}
		}
    }
}

