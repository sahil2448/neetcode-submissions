class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        int n = tokens.length;

        for (int i = 0; i < n; i++) {
            String str = tokens[i];

            if (str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")) {
                int num2 = st.pop(); 
                int num1 = st.pop(); 

                if (str.equals("+")) {
                    st.push(num1 + num2);
                } else if (str.equals("-")) {
                    st.push(num1 - num2);
                } else if (str.equals("/")) {
                    st.push(num1 / num2);
                } else if (str.equals("*")) {
                    st.push(num1 * num2);
                }
            } else {
                st.push(Integer.parseInt(str)); 
            }
        }

        return st.pop();
    }
}
