class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        int[] ans=new int[nums.length];
        for(int i=0; i<nums.length; i++){
            HashSet<Integer> pre=new HashSet<>();
            HashSet<Integer> suf=new HashSet<>();
            for(int j=0; j<=i; j++){
                pre.add(nums[j]);
            }
            for(int j=i+1; j<nums.length; j++){
                suf.add(nums[j]);
            }
            ans[i]=pre.size()-suf.size();
        }
        return ans;
    }
}