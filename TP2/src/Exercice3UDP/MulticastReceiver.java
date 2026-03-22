package Exercice3UDP;

import java.net.*;

public class MulticastReceiver {
    public static void main(String[] args) {
        
        String multicastGroup = "224.0.0.1";
        int port = 8686;
        
        try (MulticastSocket socket = new MulticastSocket(port)) {
        	
            InetAddress group = InetAddress.getByName(multicastGroup);
     
       
            SocketAddress sa = new InetSocketAddress(group, port);
            socket.joinGroup(sa, NetworkInterface.getByInetAddress(group));
           
            System.out.println("Groupe multicast: " + multicastGroup);
            System.out.println("Port: " + port);
            System.out.println("En attente de proverbes...\n");
            
            byte[] data = new byte[1024];
            DatagramPacket packet = new DatagramPacket(data, data.length);
            
            while (true) {
                
                socket.receive(packet);
                
                
                String proverbe = new String(packet.getData(), 0, packet.getLength());
                
                
                InetAddress expediteur = packet.getAddress();
                int portExpediteur = packet.getPort();
                
                
                String timestamp = new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
                System.out.println("[" + timestamp + "] Proverbe reçu de " + expediteur + ":" + portExpediteur);
                System.out.println("   \"" + proverbe + "\"");
                
                
              
                packet.setLength(data.length);
            }
            
        } catch (Exception e) {
            System.err.println("Erreur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}