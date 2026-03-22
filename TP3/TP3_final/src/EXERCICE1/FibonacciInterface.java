package EXERCICE1;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface FibonacciInterface extends Remote {
    public int fibonacci(int n) throws RemoteException;
}