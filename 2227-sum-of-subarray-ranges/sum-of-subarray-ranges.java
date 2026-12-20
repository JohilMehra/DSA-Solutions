class Solution {
    public long subArrayRanges(int[] nums) {

        long total = 0;

        for(int i=0; i < nums.length; i++){
            int small = Integer.MAX_VALUE;
            int large = Integer.MIN_VALUE;
            for(int j = i; j < nums.length; j++){

                small = Math.min(small,nums[j]);
                large = Math.max(large,nums[j]);
                
                total += (long) large - small;
            }
        }
        return total;
    }
}