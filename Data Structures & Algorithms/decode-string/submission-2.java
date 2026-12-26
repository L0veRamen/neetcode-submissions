class Solution {
    public String decodeString(String s) {
        StringBuilder out = new StringBuilder();
        Deque<int[]> st = new ArrayDeque<>(); // {start index, repeat count}
        int k = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                st.push(new int[] {out.length(), k});
                k = 0;
            } else if (c == ']') {
                int[] top = st.pop();
                String seg = out.substring(top[0]);
                for (int i = 1; i < top[1]; i++) out.append(seg);
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }
}