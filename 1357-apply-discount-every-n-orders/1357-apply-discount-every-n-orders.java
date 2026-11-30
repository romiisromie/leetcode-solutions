import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> priceMap;
    private int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.priceMap = new HashMap<>();
        this.count = 0;
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0.0;
        for (int i = 0; i < product.length; i++) {
            bill += (double) priceMap.get(product[i]) * amount[i];
        }
        if (count % n == 0) {
            bill = bill * ((100.0 - discount) / 100.0);
        }
        return bill;
    }
}