class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<Character>();
        for(int i=0;i<s.length();i++){
            Character ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '[')
                stack.push(ch);
            else if(stack.size() > 0){
                Character top = stack.peek();
                if((top=='(' && ch==')') 
                || (top=='{' && ch=='}') 
                || (top=='[' && ch==']')  )
                    stack.pop();
                else return false;
            }else return false;
        }
        return stack.size() == 0;
    }
}