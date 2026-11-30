
// class Cashier {

//     int n;
//     int discount;
//     int[] products;
//     int[] prices;
//     int count = 0;

//     public Cashier(int n, int discount, int[] products, int[] prices) {
//         this.n = n;
//         this.discount = discount;
//         this.products = products;
//         this.prices = prices;
//     }

//     public double getBill(int[] product, int[] amount) {

//         count++;
//         double total = 0;

//         for (int i = 0; i < product.length; i++) {

//             for (int j = 0; j < products.length; j++) {

//                 if (product[i] == products[j]) {
//                     total += (double) prices[j] * amount[i];
//                     break;
//                 }
//             }
//         }

//         if (count % n == 0) {
//             total = total - (total * discount / 100.0);
//         }

//         return total;
//     }
// }

// class Cashier {

//     HashMap<Integer, Integer> map;
//     int n;
//     int discount;
//     int count = 0;

//     public Cashier(int n, int discount, int[] products, int[] prices) {
//         this.n = n;
//         this.discount = discount;

//         map = new HashMap<>();

//         for (int i = 0; i < products.length; i++) {
//             map.put(products[i], prices[i]);
//         }
//     }

//     public double getBill(int[] product, int[] amount) {

//         count++;
//         double total = 0;

//         for (int i = 0; i < product.length; i++) {
//             total += (double) map.get(product[i]) * amount[i];
//         }

//         if (count % n == 0) {
//             total = total - (total * discount / 100.0);
//         }

//         return total;
//     }
// }
import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.priceMap = new HashMap<>(products.length * 2);
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        long subtotal = 0;

        for (int j = 0; j < product.length; j++) {
            subtotal += (long) amount[j] * priceMap.get(product[j]);
        }

        double total = subtotal;
        if (customerCount % n == 0) {
            total = total * (100.0 - discount) / 100.0;
        }
        return total;
    }
}