package Exercice3UDP;


import java.net.*;

public class MulticastSenders {
    
    private static final String[] PROVERBES = {
        "Qui vole un œuf vole un bœuf",
        "Pierre qui roule n'amasse pas mousse",
        "Les absents ont toujours tort",
        "Mieux vaut tard que jamais",
        "L'habit ne fait pas le moine",
        "Tout ce qui brille n'est pas or",
        "Après la pluie, le beau temps",
        "Un tien vaut mieux que deux tu l'auras",
        "Petit à petit, l'oiseau fait son nid",
        "Qui se ressemble s'assemble",
        "Il ne faut pas vendre la peau de l'ours avant de l'avoir tué",
        "Les murs ont des oreilles",
        "Chat échaudé craint l'eau froide",
        "Faute de grives, on mange des merles",
        "Il n'y a pas de fumée sans feu",
        "C'est en forgeant qu'on devient forgeron",
        "Qui vivra verra",
        "Paris ne s'est pas fait en un jour",
        "L'erreur est humaine",
        "Il faut battre le fer tant qu'il est chaud"
    };
    
    public static void main(String[] args) {
       
        String multicastGroup = "224.0.0.1";
        int port = 8686;
        
        try {
           
            MulticastSocket socket = new MulticastSocket();
            InetAddress group = InetAddress.getByName(multicastGroup);
            int index = (int)(Math.random() * PROVERBES.length);
            String proverbe = PROVERBES[index];
            byte[] data = proverbe.getBytes();
            DatagramPacket packet = new DatagramPacket(data, data.length, group, port);
            socket.send(packet);
            System.out.println("Groupe multicast: " + multicastGroup + ":" + port);
            System.out.println("Proverbe envoyé: \"" + proverbe + "\"");
            socket.close();
        } catch (Exception e) {
            System.err.println("Erreur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}