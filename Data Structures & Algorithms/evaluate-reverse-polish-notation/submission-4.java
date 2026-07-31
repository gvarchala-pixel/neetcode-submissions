class Solution {
    public int evalRPN(String[] tokens) {
        //initialize
        int result =-1;
        Set<String> operators = new HashSet<>(Set.of("+", "-", "*", "/"));
        Deque<Integer> operands = new ArrayDeque<>();
        //condition
        for(int i =0; i<tokens.length; i++){
            if(operators.contains(tokens[i])){
                int val2 = operands.pop();
                int val1 = operands.pop();
                result =  operation(val1, val2, tokens[i]);
                operands.push(result);
            }
            else{
                operands.push(Integer.parseInt(tokens[i]));
            }
        }
            return operands.pop();
        }

        //update or result
        public int operation(int val1, int val2, String op){
            if(op.equals("+")) return val1+val2;
            if(op.equals("-")) return val1-val2;
            if(op.equals("/")) return val1/val2;
            if(op.equals("*")) return val1*val2;
            return 0;
        }
    }
