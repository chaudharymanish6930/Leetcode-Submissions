class Solution {
    public List<Integer> numOfBurgers(int tomatoSlices, int cheeseSlices) {
        List<Integer> list=new ArrayList<>();
        for(int i=0; i<=cheeseSlices; i++){
            int j=cheeseSlices-i;
            int tomatoes=(4*i)+(2*j);
            if(tomatoes == tomatoSlices){
                list.add(i);
                list.add(j);
                return list;
            }
        }
        return list;
    }
}