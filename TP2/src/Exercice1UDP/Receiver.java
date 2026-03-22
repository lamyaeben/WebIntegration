/*package Exercice1UDP;

import java.net.*;

public class Receiver {
    public static void main(String[] args) throws UnknownHostException {
        
        int port = 7676;
       
        try (DatagramSocket socket = new DatagramSocket(port)) {
            System.out.println("ecoute sur le port: " + port);
            System.out.println("En attente de messages...\n");
            byte[] data = new byte[1024];
            DatagramPacket packet = new DatagramPacket(data, data.length);           
            
            while (true) {
                socket.receive(packet);
                
                String s = new String(packet.getData(), 0, packet.getLength());
                System.out.println(" Message reçu du client: "+s);
                
                
            }
            
        } catch (Exception e) {
            System.err.println("Erreur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
*/
package Exercice1UDP;

import java.net.*;

public class Receiver {
    public static void main(String[] args) {
        
        if (args.length == 0) {
            System.out.println("Erreur: Veuillez spécifier un port");
            System.out.println("Usage: java Receiver <port>");
            System.out.println("Exemple: java Receiver 7676");
            return;
        }
        
        try {
            
            int port = Integer.parseInt(args[0]);
            try (DatagramSocket socket = new DatagramSocket(port)) {
				System.out.println("Récepteur UDP démarré sur le port " + port);
				System.out.println("En attente de messages...\n");
				
				
				byte[] data = new byte[1024];
				
				
				DatagramPacket packet = new DatagramPacket(data, data.length);
				
				
				while (true) {
				    
				    socket.receive(packet);
				    
				    
				    String message = new String(packet.getData(), 0, packet.getLength());
				    
				    
				    System.out.println("Message reçu: " + message);
				    
				    
				    packet.setLength(data.length);
				}
			}
            
        } catch (NumberFormatException e) {
            System.out.println("Erreur: Le port doit être un nombre valide");
            System.out.println("Exemple: java Receiver 7676");
        } catch (SocketException e) {
            System.out.println("Erreur: Impossible d'utiliser le port " + args[0]);
            System.out.println("Cause: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
