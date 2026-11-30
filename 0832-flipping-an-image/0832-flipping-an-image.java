class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int[][] ans=new int[image.length][image[0].length];
        // int row=image.length;
        for(int i=0; i<image[0].length; i++){
            int row=image.length-1;
            for(int j=0; j<image.length; j++){
                ans[i][j] = image[i][row];
                row--;
            }
        }
        for(int i=0; i<image[0].length; i++){
            for(int j=0; j<image.length; j++){
                if(ans[i][j]==0){
                    ans[i][j]=1;
                }
                else{
                    ans[i][j]=0;
                }
            }
        }
        return ans;
    }
}