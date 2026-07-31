class Solution {
    public int[] twoSum(int[] numbers, int target) {
       int[] result = new int[2];
        int right = numbers.length-1;
        int left = 0;
        while(right>left){
            if(numbers[right]+numbers[left]<target){
                left ++;
            }
            else if (numbers[right]+numbers[left]>target){
                right--;
            }
            else{
                result[0] = left+1;
                result[1] = right+1;
                return result;
            }
        }
        return result; 
    }
}
