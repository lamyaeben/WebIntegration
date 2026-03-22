package EXERCICE3;
import java.rmi.Naming;
import java.util.List;

public class Client {
    public static void main(String[] args) {
        try {
            SalesService service = (SalesService) Naming.lookup("rmi://localhost/SalesService");
            service.addSale(new Sale(1,"Laptop","EU",1200,"2025-03-10"));
            service.addSale(new Sale(2,"Phone","US",800,"2025-03-11"));
            service.addSale(new Sale(3,"Laptop","EU",1500,"2025-03-12"));
            System.out.println("Chiffre d'affaires total: " + service.totalRevenue());
            System.out.println("CA Europe: " + service.revenueByRegion("EU"));
            System.out.println("Produit le plus vendu: " + service.mostSoldProduct());
            List<Sale> bigSales = service.salesAboveAmount(1000);
            System.out.println("Ventes > 1000:");
            for(Sale s : bigSales)
                System.out.println(s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}