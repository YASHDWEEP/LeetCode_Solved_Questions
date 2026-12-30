// class StockSpanner {
//     Stack<List<Integer>> st;
//     int index;

//     public StockSpanner() {
//         st = new Stack<>();
//         index = -1;
//     }

//     public int next(int price) {
//         index++;
//         while (!st.isEmpty() && st.peek().get(0) <= price) {
//             st.pop();
//         }
//         int ans = st.isEmpty() ? index + 1 : index - st.peek().get(1);
//         st.push(Arrays.asList(price, index));
//         return ans;
//     }
// }

class StockSpanner {
    private final int[] prices = new int[10001];
    private final int[] spans = new int[10001];
    private int idx = -1;

    public StockSpanner() {
    }

    public int next(int price) {
        int span = 1;
        while (idx >= 0 && prices[idx] <= price) {
            span += spans[idx--];
        }
        prices[++idx] = price;
        spans[idx] = span;
        return span;
    }
}
// class StockSpanner {
//     ArrayList<Integer> list;

//     public StockSpanner() {
//         list = new ArrayList<>();
//     }

//     public int next(int price) {

//         list.add(price);
//         int count = 1;
//         int k = list.size() - 1;

//         while (k > 0 && list.get(k - 1) <= price) {
//             k--;
//             count++;
//         }
//         return count;
//     }
// }
/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */