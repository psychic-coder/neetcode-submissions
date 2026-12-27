
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for (String token : tokens) {
            switch (token) {
                case "+":
                    st.push(st.pop() + st.pop());
                    break;
                case "-":
                    int bSub = st.pop();
                    int aSub = st.pop();
                    st.push(aSub - bSub);
                    break;
                case "*":
                    st.push(st.pop() * st.pop());
                    break;
                case "/":
                    int bDiv = st.pop();
                    int aDiv = st.pop();
                    st.push(aDiv / bDiv);
                    break;
                default:
                    st.push(Integer.parseInt(token));
                    break;
            }
        }

        return st.pop();
    }
}
