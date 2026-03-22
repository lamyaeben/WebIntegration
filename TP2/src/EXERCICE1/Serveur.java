package EXERCICE1;

import java.io.*;
import java.net.*;
import java.util.*;

public class Serveur extends Thread  {
	//Question 1 et 2 
	
	/*public static void main(String[] args) throws Exception  {
	 
	 String[] proverbes = {
	        "La patience est une vertu",
	        "Qui ne tente rien n'a rien",
	        "Après la pluie le beau temps",
	        "Petit à petit l'oiseau fait son nid",
	        "Mieux vaut tard que jamais"
	    };
	Random r = new Random();
	try (ServerSocket ss = new ServerSocket(9000)) {
		System.out.println("systeme est demare ");
		while(true) {
			System.out.println("serveur est  en attente");
		    Socket sc = ss.accept();
		     PrintWriter out = new PrintWriter(sc.getOutputStream(),true);
		     int index = r.nextInt(proverbes.length);
		     String p = proverbes[index];
		     out.println(p);  
		sc.close();
		}
	}
} */
	
	
	// question 3
	

    /*
	private String Source ;
	public Serveur(int port ,String Source ) throws IOException {
		this.Source=Source;
		try (ServerSocket ss = new ServerSocket( port)) {
			System.out.println("systeme est demare ");
			while(true) {
				System.out.println("serveur est  en attente");
			    Socket sc = ss.accept();
			     PrintWriter out = new PrintWriter(sc.getOutputStream(),true);
				traitement(Source, out);}
		}
		}
	
	public static void traitement(String Source,PrintWriter out ) throws IOException {
		ArrayList<String> lignes = new ArrayList<>();
		String ligne ;
		try (BufferedReader br = new BufferedReader(new FileReader(Source))) {
			while ((ligne = br.readLine()) != null ) {
				lignes.add(ligne);}
		}
		Random r = new Random();
		int index = r.nextInt(lignes.size());
	     String p = lignes.get(index);
	     out.println(p);  
		}
	
	public static void main(String[] args) throws Exception  {
		new Serveur(9000 ,"C:\\Users\\HP\\Desktop\\test.txt" );
		
		
	} */
	
	
	
	
	// Question 4 
	
 private String source;
    private int port;

    public Serveur(int port, String source) {
        this.port = port;
        this.source = source;
    }
    
    public void run() {
        try (ServerSocket ss = new ServerSocket(port)) {
            System.out.println("Serveur démarré !");
            while (true) {
                Socket sc = ss.accept();
                System.out.println("Client connecté !");
                new Thread(() -> {
                    try (PrintWriter out = new PrintWriter(sc.getOutputStream(), true)) {
                        traitement(source, out);
                    } catch (IOException e) {
                        e.printStackTrace();
                    } finally {
                        try { sc.close(); } catch (IOException e) { }
                    }
                }).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    public static void traitement(String Source,PrintWriter out ) throws IOException {
		ArrayList<String> lignes = new ArrayList<>();
		String ligne ;
		try (BufferedReader br = new BufferedReader(new FileReader(Source))) {
			while ((ligne = br.readLine()) != null ) {
				lignes.add(ligne);}
		}
		Random r = new Random();
		int index = r.nextInt(lignes.size());
	     String p = lignes.get(index);
	     out.println(p);  
		}

    public static void main(String[] args) {
        Serveur serveur = new Serveur(9000, "C:\\Users\\HP\\Desktop\\test.txt");
        System.out.println("new Thread");
        serveur.start(); 
    }

  

    
	
	
	
	
	
	
}
		
	
		
		
	