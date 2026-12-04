class Solution {
    public int minimumRecolors(String blocks, int k) {
        int count = 0, min = Integer.MAX_VALUE;
        for(int i = 0; i < blocks.length(); i++){
             if(blocks.charAt(i) == 'W')
             count++;
        
        if(i >= k-1){
            min = Math.min(min, count);
        
            if(blocks.charAt(i-k+1) == 'W')
                count--;
            }
        }
        return min;
    }
}