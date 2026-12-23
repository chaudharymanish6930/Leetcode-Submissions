class Solution {
    public int[] numberOfPairs(int[] nums) {
        boolean[] bool=new boolean[nums.length];
        int pair=0;
        int left=0;

        for(int i=0; i<nums.length; i++){
            if(bool[i]){
                continue;
            }
            for(int j=i+1; j<nums.length; j++){
                if(!bool[j] && nums[i] == nums[j]){
                    bool[i]=true;
                    bool[j]=true;
                    pair++;
                    break;
                }
            }
        }
        for(int i=0; i<nums.length; i++){
            if(!bool[i]){
                left++;
            }
        }
        return new int[]{pair,left};
    }
}