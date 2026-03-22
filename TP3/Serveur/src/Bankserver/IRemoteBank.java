package Bankserver;

import java.rmi.Remote;
import java.rmi.RemoteException;
public interface  IRemoteBank extends Remote {
    int getSolde(int i) throws RemoteException;
    String getProprietaire(int i) throws RemoteException;
}