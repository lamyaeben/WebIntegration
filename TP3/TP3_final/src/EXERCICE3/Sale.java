package EXERCICE3;
import java.io.Serializable;

public class Sale implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	int saleId;
    String product;
    String region;
    double amount;
    String date;

    public Sale(int saleId, String product, String region, double amount, String date) {
        this.saleId = saleId;
        this.product = product;
        this.region = region;
        this.amount = amount;
        this.date = date;
    }

    public String toString() {
        return saleId + " " + product + " " + region + " " + amount + " " + date;
    }
}
