class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> sMap = Map.of(')','(',']','[','}','{');
        Deque<Character> stack = new ArrayDeque<>();

        for (Character c: s.toCharArray()){
            if (sMap.containsKey(c)){
                if (!stack.isEmpty() && stack.peek() == sMap.get(c)){
                    stack.pop();
                }else {
                    return false;
                }
            }else{
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}
