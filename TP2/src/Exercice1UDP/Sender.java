/*package Exercice1UDP;

import java.io.IOException;
import java.net.*;

public class Sender {
	   public static void main(String[] args) throws IOException {
	   
		  InetAddress adresse = InetAddress.getByName("localhost");
		  String message = "bonjour tout le monde";
          byte[] data = message.getBytes();
          DatagramPacket packet = new DatagramPacket(data, data.length,adresse,7676) ;
	DatagramSocket socket = new DatagramSocket();
	socket.send(packet);
	
	 System.out.println("Message envoyé: " + message);
     
     
     socket.close();
	}}*/
package Exercice1UDP;

import java.io.IOException;
import java.net.*;
import java.util.Random;

public class Sender {
	
	
	   public static void main(String[] args) throws IOException {
		   String[] proverbes = {
			        "La patience est une vertu",
			        "Qui ne tente rien n'a rien",
			        "Après la pluie le beau temps",
			        "Petit à petit l'oiseau fait son nid",
			        "Mieux vaut tard que jamais"
			    };
			Random r = new Random();
			int index = r.nextInt(proverbes.length);
		     String p = proverbes[index];
		  InetAddress adresse = InetAddress.getByName("localhost");
		  String message =p;
          byte[] data = message.getBytes();
          DatagramPacket packet = new DatagramPacket(data, data.length,adresse,8888) ;
	DatagramSocket socket = new DatagramSocket();
	socket.send(packet);
	 System.out.println("Message envoyé: " + message);
     socket.close();
	}}


	
	
	
	
	


