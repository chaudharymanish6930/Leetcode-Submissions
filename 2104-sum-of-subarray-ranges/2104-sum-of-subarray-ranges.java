class Solution {
    public long subArrayRanges(int[] nums) {
        long x=0;
        for(int i=0; i<nums.length; i++){
            int max=nums[i];
            int min=nums[i];
            for(int j=i; j<nums.length; j++){
                max=Math.max(max, nums[j]);
                min=Math.min(min, nums[j]);
                x += (long)max-min;
            }
            // max=Math.max(max, nums[i]);
        }
        return x;
    }
}