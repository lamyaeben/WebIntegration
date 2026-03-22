package Bankserver;


import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import java.util.ArrayList;

public class Remotebank extends UnicastRemoteObject implements IRemoteBank {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Comptes> cc;

    public Remotebank() throws RemoteException {
        cc = new ArrayList<>();
    }

    public int getSolde(int i) throws RemoteException {
        return cc.get(i).getSolde();
    }

    public String getProprietaire(int i) throws RemoteException {
        return cc.get(i).getName();
    }

    public void addCompte(Comptes c) throws RemoteException {
        cc.add(c);
    }

    public void bulkComptes(List<Comptes> comptes) throws RemoteException {
        cc.addAll(comptes);
    }
}
