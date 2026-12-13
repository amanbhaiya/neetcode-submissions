class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            if(!stack.isEmpty()){
                char c = stack.peek();
                char ch = s.charAt(i);
                if((ch == ')' && c == '(') ||
                    (ch == '}' && c == '{') ||
                    (ch == ']' && c == '[')){
                    stack.pop();
                }else{
                    stack.add(s.charAt(i));
                }
            } else {
               stack.add(s.charAt(i)); 
            }
        }
        return stack.size() == 0;
    }
}
