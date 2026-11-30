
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
        long subtotal = 0L;

        for (int i = 0; i < product.length; i++) {
            int unitPrice = priceMap.get(product[i]);
            subtotal += (long) unitPrice * amount[i];
        }

        double total = subtotal;
        if (customerCount % n == 0) {
            total = subtotal * ((100.0 - discount) / 100.0);
        }

        return total;
    }
}
/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */