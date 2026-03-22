package EXERCICE1;
import java.rmi.Naming;
public class Client {

	    public static void main(String[] args) {
	        try {
	            FibonacciInterface fib = (FibonacciInterface) Naming.lookup("rmi://localhost/FibonacciService");

	            int n = 10;

	            int result = fib.fibonacci(n);

	            System.out.println("Fibonacci de " + n + " = " + result);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}