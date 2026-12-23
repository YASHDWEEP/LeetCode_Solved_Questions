
class MinStack {

    Stack<List<Integer>> st;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int value) {

        if (st.isEmpty()) {
            st.push(Arrays.asList(value, value));
        } else {

            int min = Math.min(value, getMin());

            st.push(Arrays.asList(value, min));
        }
    }

    public void pop() {

        if (!st.isEmpty()) {
            st.pop();
        }
    }

    public int top() {

        return st.peek().get(0);
    }

    public int getMin() {

        return st.peek().get(1);
    }
}
