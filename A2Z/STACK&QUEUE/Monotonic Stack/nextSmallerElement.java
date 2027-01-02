class Solution {
    public int[] nextSmallerElements(int[] arr) {
        // Your code goes here
        Deque<Integer> stack = new ArrayDeque<>();

        int[] result = new int[arr.length];
        Arrays.fill(result, -1);

        for(int i = arr.length - 1; i >= 0; i--){
            while(!stack.isEmpty() && stack.peek() >= arr[i]){
                stack.pop();
            }

            if(!stack.isEmpty()){
                result[i] = stack.peek();
            }

            stack.push(arr[i]);
        }

        return result;

    }
}