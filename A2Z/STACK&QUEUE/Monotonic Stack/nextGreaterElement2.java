class Solution {
    public int[] nextGreaterElements(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();

        int[] result = new int[arr.length];
        Arrays.fill(result, -1);

        int[] newarr = new int[arr.length*2];

        int index = 0;
        for(int num: arr){
            newarr[index] = num;
            index++;
        }

        for(int num: arr){
            newarr[index] = num;
            index++;
        }

        for(int i = newarr.length - 1; i >= 0; i--){
            while(!stack.isEmpty() && stack.peek() <= newarr[i]){
                stack.pop();
            }

            if(i < arr.length && !stack.isEmpty()){
                result[i] = stack.peek();
            }

            stack.push(newarr[i]);
        }

        return result;
    }
}
