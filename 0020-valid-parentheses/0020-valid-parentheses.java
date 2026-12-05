import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        // Stack<Character> stack = new Stack<>();
        // for (char c : s.toCharArray()) {
        //     if (c == '(') {
        //         stack.push(')');
        //     } else if (c == '{') {
        //         stack.push('}');
        //     } else if (c == '[') {
        //         stack.push(']');
        //     } else if (stack.isEmpty() || stack.pop() != c) {
        //         return false;
        //     }
        // }
        // return stack.isEmpty();

        // ----------------------------------- new and best code ----------------------------------------

        // (Qestion) valid parenthese 

        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            // Closing
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                // openings
                if (st.isEmpty()) {
                    return false;
                }

                if ((st.peek() == '(' && ch == ')') // ()
                        || (st.peek() == '{' && ch == '}') || // {}
                        (st.peek() == '[' && ch == ']')) { // []
                    st.pop();
                } else {
                    return false;
                }

            }
        }
        if (st.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna