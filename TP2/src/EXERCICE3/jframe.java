package EXERCICE3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.util.*;

public class jframe extends JFrame {
    private JTextArea zoneMessages;
    private JTextArea zoneInfos;
    private JTextField champSaisie;
    private JButton boutonEnvoyer;
    private PrintWriter out;
    private String pseudo;
    private Socket socket;

    public jframe() {
        // Configuration de la fenêtre
        setTitle("GUI Client");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

       
        pseudo = JOptionPane.showInputDialog(this, "Entrez votre pseudo :", "Identification", JOptionPane.QUESTION_MESSAGE);
        if (pseudo == null || pseudo.trim().isEmpty()) {
            pseudo = "Anonyme" + (int)(Math.random() * 1000);
        }

        
        JPanel panelTitre = new JPanel();
        panelTitre.setBackground(new Color(70, 130, 180)); 
        JLabel labelTitre = new JLabel("CLIENT CHAT");
        labelTitre.setFont(new Font("Arial", Font.BOLD, 24));
        labelTitre.setForeground(Color.WHITE);
        panelTitre.add(labelTitre);
        add(panelTitre, BorderLayout.NORTH);

        
        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 5, 0));
        
        
        JPanel panelGauche = new JPanel(new BorderLayout());
        JLabel labelMessages = new JLabel("  Vos messages et  des autres clients  ");
        labelMessages.setFont(new Font("Arial", Font.BOLD, 14));
        labelMessages.setOpaque(true);
        labelMessages.setBackground(new Color(240, 248, 255)); // Bleu très clair
        panelGauche.add(labelMessages, BorderLayout.NORTH);
        
        zoneMessages = new JTextArea();
        zoneMessages.setEditable(false);
        zoneMessages.setLineWrap(true);
        zoneMessages.setWrapStyleWord(true);
        zoneMessages.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollMessages = new JScrollPane(zoneMessages);
        panelGauche.add(scrollMessages, BorderLayout.CENTER);
        

        JPanel panelDroit = new JPanel(new BorderLayout());
        JLabel labelInfos = new JLabel("  Infos  ");
        labelInfos.setFont(new Font("Arial", Font.BOLD, 14));
        labelInfos.setOpaque(true);
        labelInfos.setBackground(new Color(255, 228, 196)); 
        panelDroit.add(labelInfos, BorderLayout.NORTH);
        
        zoneInfos = new JTextArea();
        zoneInfos.setEditable(false);
        zoneInfos.setFont(new Font("Monospaced", Font.PLAIN, 12));
        zoneInfos.setBackground(new Color(255, 250, 240)); 
        JScrollPane scrollInfos = new JScrollPane(zoneInfos);
        panelDroit.add(scrollInfos, BorderLayout.CENTER);
        
        panelCentral.add(panelGauche);
        panelCentral.add(panelDroit);
        
        add(panelCentral, BorderLayout.CENTER);

        
        JPanel panelBas = new JPanel(new BorderLayout(10, 5));
        panelBas.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelBas.setBackground(new Color(245, 245, 245)); 
        
        JLabel labelSaisie = new JLabel(" Écrivez votre message : ");
        labelSaisie.setFont(new Font("Arial", Font.PLAIN, 12));
        
        champSaisie = new JTextField();
        champSaisie.setFont(new Font("Arial", Font.PLAIN, 14));
        
        boutonEnvoyer = new JButton("Envoyer");
        boutonEnvoyer.setBackground(new Color(60, 179, 113)); // Vert moyen
        boutonEnvoyer.setForeground(Color.WHITE);
        boutonEnvoyer.setFocusPainted(false);
        boutonEnvoyer.setFont(new Font("Arial", Font.BOLD, 12));
        
        panelBas.add(labelSaisie, BorderLayout.WEST);
        panelBas.add(champSaisie, BorderLayout.CENTER);
        panelBas.add(boutonEnvoyer, BorderLayout.EAST);
        
        add(panelBas, BorderLayout.SOUTH);

        
        boutonEnvoyer.addActionListener(e -> envoyerMessage());
        champSaisie.addActionListener(e -> envoyerMessage());

        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                deconnexion();
            }
        });

        
        connexionServeur();
        
       
        zoneInfos.append("=== CLIENTS CONNECTÉS ===\n");
        zoneInfos.append("» " + pseudo + " (vous)\n");
        zoneInfos.append("En attente d'autres clients...\n");
    }

    private void connexionServeur() {
        try {
            socket = new Socket("localhost", 6666);
            out = new PrintWriter(socket.getOutputStream(), true);
            
      
            out.println(pseudo);
            
            
            new Thread(() -> {
                try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                    String message;
                    while ((message = in.readLine()) != null) {
                        final String msg = message;
                        SwingUtilities.invokeLater(() -> {
                            
                            if (msg.startsWith("CLIENT_LIST:")) {
                                afficherListeClients(msg.substring(12));
                                System.out.println(msg);
                            } 
               
                            else if (msg.startsWith("SYSTEM:")) {
                                zoneMessages.append("🔵 " + msg.substring(7) + "\n");
                            }
                            
                            else {
                            	
                                zoneMessages.append(msg + "\n");
                            }
                            
                            zoneMessages.setCaretPosition(zoneMessages.getDocument().getLength());
                        });
                    }
                } catch (IOException e) {
                    SwingUtilities.invokeLater(() -> {
                        zoneMessages.append("Connexion au serveur perdue.\n");
                    });
                }
            }).start();
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, 
                "Impossible de se connecter au serveur.\nVérifiez que le serveur est démarré.", 
                "Erreur de connexion", 
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }

    private void afficherListeClients(String listeClients) {
        zoneInfos.setText("=== CLIENTS CONNECTÉS ===\n");
        String[] clients = listeClients.split(",");
        for (String client : clients) {
            if (client.equals(pseudo)) {
                zoneInfos.append("» " + client + " (vous)\n");
            } else {
                zoneInfos.append("» " + client + "\n");
            }
        }
        zoneInfos.append("\n" + clients.length + " client(s) connecté(s)");
    }

    private void envoyerMessage() {
        String message = champSaisie.getText().trim();
        if (!message.isEmpty()) {
            out.println(pseudo + " : " + message);
            champSaisie.setText("");
        }
    }

    private void deconnexion() {
        try {
            if (out != null) {
                out.println("SYSTEM:" + pseudo + " a quitté le chat.");
                out.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new jframe().setVisible(true);
        });
    }
}
