class Solution {

    static class CustomStack{
        private char[] arr;
        private int top;

        CustomStack(int size){
            arr = new char[size];
            top = -1;
        }

        void push(char ch){
            arr[++top] = ch;
        }

        char pop(){
            return arr[top--];
        }

        boolean isEmpty(){
            return top == -1;
        }
    }


    public boolean isValid(String str) {

        if(str.length()%2 != 0){
            return false;
        }
        
        CustomStack stack = new CustomStack(str.length());

        for(char ch: str.toCharArray()){
            if(ch == '(' || ch == '[' || ch == '{'){
                stack.push(ch);
            }else{
                if(stack.isEmpty()){
                    return false;
                }
                char popped = stack.pop();
                if((ch == ')' && popped != '(') || (ch == '}' && popped != '{') ||( ch == ']' && popped != '[' )){
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}