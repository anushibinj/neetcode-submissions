class Solution {

    private Deque<String> stack = new ArrayDeque<>();

    public int evalRPN(String[] tokens) {
        for(String token : tokens) {
            if(isOperator(token)) {
                int rNum = Integer.parseInt(stack.pop());
                int lNum = Integer.parseInt(stack.pop());
                int result = performOperation(lNum, rNum, token);
                stack.push(String.valueOf(result));
            } else {
                stack.push(token);
            }
        }
        return Integer.valueOf(stack.pop());
    }

    private boolean isOperator(String token) {
        boolean isOperator = false;
        switch (token) {
            case "+":
            case "-":
            case "*":
            case "/":
                isOperator = true;
                break;
            default:
                isOperator = false;
        }
        return isOperator;
    }

    private int performOperation(int leftNum, int rightNum, String operation) {
        int result = 0;
        switch (operation) {
            case "+":
                result = leftNum + rightNum;
                break;
            case "-":
                result = leftNum - rightNum;
                break;
            case "*":
                result = leftNum * rightNum;
                break;
            case "/":
                result = leftNum / rightNum;
                break;
        }
        return result;
    }
}
