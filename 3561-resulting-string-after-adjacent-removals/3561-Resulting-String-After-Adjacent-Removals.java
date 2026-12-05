class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()) {
            if(stack.isEmpty()) {
                stack.push(ch);
            } else {
                char prev=stack.pop();
                if(Math.abs(ch-prev)==1 || Math.abs(ch-prev)==25) {
                    continue;
                } else {
                    stack.push(prev);
                    stack.push(ch);
                }
            }
        }

        StringBuilder res=new StringBuilder();

        for(char ch:stack) {
            res.append(ch);
        }

        return res.toString();
    }
}