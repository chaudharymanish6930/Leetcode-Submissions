class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        HashMap<Integer, String> map=new HashMap<>();
        for(int i=0; i<names.length; i++){
            map.put(heights[i], names[i]);
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        list.sort(Collections.reverseOrder());

        String[] ans= new String[list.size()];
        for(int i=0; i<list.size(); i++){
            ans[i]=map.get(list.get(i));
        }
        return ans;
    }
}