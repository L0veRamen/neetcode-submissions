class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();
        for (String token : tokens) {
            char c = token.charAt(0);
            if (token.length() > 1 || Character.isDigit(c)) {
                st.push(Integer.parseInt(token));
                continue;
            }
            int x = st.pop();
            int y = st.pop();
            if (c == '+') {
                st.push(y + x);
            } else if (c == '-') {
                st.push(y - x);
            } else if (c == '*') {
                st.push(y * x);
            } else {
                st.push(y / x);
            }
        }
        return st.peek();
    }
}
