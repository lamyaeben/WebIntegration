package EXERCICE3;

import java.io.*;
import java.net.*;
import java.util.*;

public class ServeurChat {
	static int port = 6666;
	static List<PrintWriter> clients = new ArrayList<>();
	
	public static void main(String[] args) throws Exception  {
		try (ServerSocket ss = new ServerSocket(port)) {
			System.out.println("Serveur démarré sur le port"+ port);
			while (true) {
			Socket sc = ss.accept();
			PrintWriter out = new PrintWriter(sc.getOutputStream(),true);
			 System.out.println("Nouveau client connecté");
			 GestionClient client = new GestionClient(sc, clients);
			 client.start();
			}
		}}

    
}