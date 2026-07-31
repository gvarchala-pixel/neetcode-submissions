class Solution {
    public int maxArea(int[] height) {
        
int left = 0;
        int right = height.length-1;
        int area = 0;

        while(left < right){
            area = Math.max(area,areaF(left, right, height));

            if(height[left]<height[right]){
                left++;
            }
            else {
                right--;
        }
    
    }
    return area;
    }
        public int areaF(int i, int j, int[] height){
        int area = 0;
        area = (j-i) * Math.min(height[i],height[j]);
        return area;
    }
}
