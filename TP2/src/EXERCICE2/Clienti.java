package EXERCICE2;

import java.io.*;
import java.net.*;

public class Clienti extends Thread {

	    private Socket sc;

	    public Clienti(Socket sc){
	        this.sc = sc;
	    }
	    @Override
	    public void run(){
	        try (
	            PrintWriter out = new PrintWriter(sc.getOutputStream(), true);
	            BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\HP\\Desktop\\test1.txt"))
	        ){
	            String ligne;
	            while((ligne = br.readLine()) != null){
	            	out.println(ligne);
	            }
	             sc.close(); 
	    } catch (IOException e) {
			e.printStackTrace();
		}
	}

}

