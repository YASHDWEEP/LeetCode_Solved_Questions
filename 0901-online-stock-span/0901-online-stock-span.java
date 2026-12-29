class StockSpanner {
    ArrayList<Integer> list;
    

    public StockSpanner() {
        list = new ArrayList<>();
    }

    public int next(int price) {

        list.add(price);
        int count = 1;
        int k = list.size() - 1;
     
        while (k > 0 && list.get(k - 1) <= price) {
            k--;
            count++;
        }
        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */