class Solution {
    public int sumHighestAndLowestFrequency(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            int freq = entry.getValue();

            if(freq > max){
                max = freq;
            }

            if(freq < min){
                min = freq;
            }
        }

        return max + min;
    }
}
