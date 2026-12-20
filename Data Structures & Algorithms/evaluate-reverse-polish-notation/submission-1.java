class Solution {
    public int evalRPN(String[] tokens) {
        int i = 0;
        Stack<String> stack = new Stack<>();

        while (i < tokens.length) {
            if (tokens[i].equals("+") || tokens[i].equals("-") || tokens[i].equals("*") || tokens[i].equals("/")) {
                int b = Integer.parseInt(stack.pop());
                int a = Integer.parseInt(stack.pop());
                int c = 0;
                switch (tokens[i]) {
                    case "+":
                        c = a + b;
                        break;
                    case "-":
                        c = a - b;
                        break;
                    case "*":
                        c = a * b;
                        break;
                    case "/":
                        c = a / b;
                        break;
                }
                stack.push(Integer.toString(c));
            } else {
                stack.push(tokens[i]);
            }
            
            i++;
        }

        return Integer.parseInt(stack.pop());
    }
}
