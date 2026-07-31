class Solution {
    public int trap(int[] height) {
        int result=0;
        int n = height.length;
        int[] maxRight = new int[n];
        int[] maxLeft =   new int[n];  
        for(int i=1; i<n; i++){
           maxLeft[i] = Math.max(maxLeft[i-1], height[i-1]);
        }
        for(int i=n-2;i>-1;i--){
           maxRight[i] = Math.max(maxRight[i+1], height[i+1]); 
        }
        for(int i=0; i<n; i++){
            result += Math.max(0,Math.min(maxLeft[i], maxRight[i]) - height[i]);
        }
        
        return result;
    
    }
}
