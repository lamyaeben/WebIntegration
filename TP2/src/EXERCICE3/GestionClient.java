package EXERCICE3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import java.util.List;

public class GestionClient extends Thread {
        private Socket socket;
        PrintWriter out;
        private List<PrintWriter> clients ;
        public GestionClient(Socket socket,List<PrintWriter> clients ) {
            this.socket = socket;
            this.clients =clients ;
        }
        
        public void run() {
            try {
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);
                clients.add(out);
                broadcast("Un nouveau client vient de rejoindre le chat");
                String msg;
                while ((msg = in.readLine()) != null) {
                    broadcast(msg);
                }
            } catch (Exception e) {
                System.out.println("Client déconnecté");
            }
        }

        public void broadcast(String message) {
            for (PrintWriter client : clients) {
                client.println(message);
            }
        }
    }

