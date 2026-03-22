package EXERCICE1;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
public class FIBO extends UnicastRemoteObject implements FibonacciInterface {

	    protected FIBO() throws RemoteException {
		super();
	
	}
		/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	    
	    public int fibonacci(int n) throws RemoteException {
	        if (n <= 1)
	            return n;
	        return fibonacci(n-1) + fibonacci(n-2);
	    }
	}
