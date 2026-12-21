class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('{', '}');
        map.put('[', ']');

        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray()) {
        
            if(map.containsKey(c)) {
                stack.push(c);
                continue;
            }

          
            if(stack.isEmpty()) return false;

            char top = stack.pop();
            if(map.get(top) != c) return false;
        }
        return stack.isEmpty();
    }
}