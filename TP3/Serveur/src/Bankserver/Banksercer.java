package Bankserver;


import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.util.List;

public class Banksercer {

    public static void main(String[] args) {
        try {
        
            Remotebank b = new Remotebank();

            b.bulkComptes(List.of(
                    new Comptes(3000, "Fatime"),
                    new Comptes(1000, "Mohamed")
            ));

            LocateRegistry.createRegistry(1099);

            Naming.rebind("rmi://localhost:1099/mabank", b);

            System.out.println("Le serveur est maintenant en marche");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
