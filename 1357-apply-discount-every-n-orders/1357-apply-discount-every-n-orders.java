class Cashier {
    int n, discount, count = 0;
    Map<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++)
            map.put(products[i], prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
        double sum = 0;
        for (int i = 0; i < product.length; i++)
            sum += map.get(product[i]) * amount[i];

        if (++count % n == 0) sum -= sum * discount / 100.0;
        return sum;
    }
}