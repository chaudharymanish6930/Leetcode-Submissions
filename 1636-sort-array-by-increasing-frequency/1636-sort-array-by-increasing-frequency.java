class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        List<Integer> list=new ArrayList<>(map.keySet());

        list.sort((a, b) ->{
            if(map.get(a).equals(map.get(b))) {
                return Integer.compare(b, a);
            }
            return Integer.compare(map.get(a), map.get(b));
        });
        int index=0;
        for(int num:list){
            int freq=map.get(num);

            while(freq-- >0){
                nums[index++]=num;
            }
        }
        return nums;
    }
}