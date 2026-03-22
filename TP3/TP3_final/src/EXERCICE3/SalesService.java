package EXERCICE3;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface SalesService extends Remote {
    void addSale(Sale sale) throws RemoteException;
    double totalRevenue() throws RemoteException;
    double revenueByRegion(String region) throws RemoteException;
    String mostSoldProduct() throws RemoteException;
    List<Sale> salesAboveAmount(double amount) throws RemoteException;
    List<Sale> getAllSales() throws RemoteException;
}
