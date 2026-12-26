class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> set=new HashMap<>();
        List<Integer> list=new ArrayList<>();
        for(int i: bulbs){
            set.put(i, set.getOrDefault(i,0)+1);
        }
        // for(Map.Entry(Integer, Integer) entry:set.entrySet()){
        //     if(entry.getValue()%2!=0){
        //         list.add(entry.geyKey());
        //     }
        // }
        set.forEach((key, value)->{
            if(value%2!=0){
                list.add(key);
            }
        });
        Collections.sort(list);
        return list;
    }
}