
import java.rmi.Naming;


public class Clientbankpopulaire {
    public static void main(String[] args) {
        try {
        	System.setProperty("java.security.policy","client.policy");
        	System.setSecurityManager(new SecurityManager());
            IRemoteBank bp = (IRemoteBank) Naming.lookup("rmi://localhost:1099/mabank");
            System.out.println("Le nom du proprietaire : " + bp.getProprietaire(0));
            System.out.println("Le nom du proprietaire : " + bp.getSolde(0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}