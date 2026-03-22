package EXERCICE3;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.*;

public class IMPL extends UnicastRemoteObject implements SalesService {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	List<Sale> sales = new ArrayList<>();
	
    protected IMPL() throws RemoteException {
        super();
    }

    public void addSale(Sale sale) throws RemoteException {
        sales.add(sale);
    }

    public double totalRevenue() throws RemoteException {
        double total = 0;
        for (Sale s : sales)
            total += s.amount;
        return total;
    }

    public double revenueByRegion(String region) throws RemoteException {
        double total = 0;
        for (Sale s : sales)
            if (s.region.equals(region))
                total += s.amount;
        return total;
    }

    public String mostSoldProduct() throws RemoteException {
        Map<String, Integer> count = new HashMap<>();
        for (Sale s : sales)
            count.put(s.product, count.getOrDefault(s.product, 0) + 1);
        String best = null;
        int max = 0;
        for (String p : count.keySet()) {
            if (count.get(p) > max) {
                max = count.get(p);
                best = p;
            }
        }
        return best;
    }

    public List<Sale> salesAboveAmount(double amount) throws RemoteException {
        List<Sale> result = new ArrayList<>();
        for (Sale s : sales)
            if (s.amount > amount)
                result.add(s);
        return result;
    }

    public List<Sale> getAllSales() throws RemoteException {
        return sales;
    }
}