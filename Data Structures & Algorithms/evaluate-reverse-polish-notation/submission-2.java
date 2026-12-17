class Solution {
    public int evalRPN(String[] tokens) {

        Deque<Integer> stack = new ArrayDeque<>();

        for( String token : tokens){

            if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                int op1 = stack.pop();
                int op2 = stack.pop();

                switch(token){
                    case "+" -> stack.push(op2 + op1);
                    case "-" -> stack.push(op2 - op1 );
                    case "*" -> stack.push( op2 * op1 );
                    case "/" -> stack.push( op2 / op1);
                }
            }else{
                stack.push(Integer.parseInt(token));
            }

        }
        
        return stack.pop();
    }
}
