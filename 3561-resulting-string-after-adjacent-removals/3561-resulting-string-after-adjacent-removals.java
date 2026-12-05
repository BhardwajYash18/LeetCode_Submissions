class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (!st.isEmpty() && (Math.abs(st.peek() - c) == 1 || (st.peek() == 'z' && c == 'a') || st.peek() == 'a' && c == 'z')) {
                st.pop();
            } else {
                st.push(c);
            }
        }

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}