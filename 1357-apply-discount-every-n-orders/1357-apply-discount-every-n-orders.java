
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

class Cashier {

    HashMap<Integer, Integer> map;
    int n;
    int discount;
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        map = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += (double) map.get(product[i]) * amount[i];
        }

        if (count % n == 0) {
            total = total - (total * discount / 100.0);
        }

        return total;
    }
}
