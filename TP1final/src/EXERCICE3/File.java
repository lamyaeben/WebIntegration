package EXERCICE3;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
public class File<T>  {
	int capacite ;
	LinkedList<T> list = new LinkedList<>() ; 
	private ReentrantLock verrou = new ReentrantLock() ;
	private Condition notfull = verrou.newCondition();
	private Condition notempty = verrou.newCondition();
	 
	public  File (int capacite ) {
		this.capacite = capacite; }
	
	public T retirer () throws InterruptedException {
				try {
					verrou.lock();
				while (list.size() == 0) {
					notempty.await();
					System.out.println("liste vide. Attend!");}
				T item = list.removeFirst();
				System.out.println(item+"Retiré : " );
				notfull.signal();
				return item ;
				}
				finally {
					verrou.unlock();
				}}
	
	public void   Deposit (T item) throws InterruptedException {
			try {
				verrou.lock();
			while (list.size() == capacite) {
				notfull.await();
				System.out.println("liste pleine. Attend!");
			}
			list.add(item);
			notempty.signal();
			}catch(Exception e) {}
			finally {
				verrou.unlock();}}	}
		


