package EXERCICE3;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Serveur {
    public static void main(String[] args) {
        try {
           LocateRegistry.createRegistry(1099);
           IMPL service = new IMPL();
           Naming.rebind("SalesService", service);
           System.out.println("Serveur RMI prêt...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
