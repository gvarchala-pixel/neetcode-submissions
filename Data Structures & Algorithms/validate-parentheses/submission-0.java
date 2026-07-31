

class Solution {
    public boolean isValid(String s) {
        // Only one stack is needed
        Deque<Character> stack = new ArrayDeque<>();
        
        // Map stores CLOSING brackets as keys, OPENING as values
        // This makes checking incoming closing brackets incredibly clean
        Map<Character, Character> bracketMap = new HashMap<>();
        bracketMap.put(')', '(');
        bracketMap.put('}', '{');
        bracketMap.put(']', '[');
        
        // Iterate left-to-right normally
        for (char c : s.toCharArray()) {
            // If it's a closing bracket
            if (bracketMap.containsKey(c)) {
                // If stack is empty or top doesn't match the required opening bracket, it's invalid
                if (stack.isEmpty() || stack.peek() != bracketMap.get(c)) {
                    return false;
                }
                stack.pop(); // Found a match, remove the opening bracket
            } else {
                // If it's an opening bracket, push it onto the stack
                stack.push(c);
            }
        }
        
        // If the stack is empty, all brackets were perfectly matched
        return stack.isEmpty();
    }
}
