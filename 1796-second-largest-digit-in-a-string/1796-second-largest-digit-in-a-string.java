class Solution {
    public int secondHighest(String s) {
        boolean[] arr =new boolean[10];
        for(char ch: s.toCharArray()){
            if(Character.isDigit(ch)){
                arr[ch-'0']=true;
            }
        }
        int count=0;
        for(int i=9; i>=0; i--){
            if(arr[i]){
                count++;
                if(count==2){
                    return i;
                }
            }
        }
        return -1;
    }
}