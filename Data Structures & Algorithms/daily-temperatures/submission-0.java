class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        //initialize
        Deque<Integer> tmp = new ArrayDeque<>();
        int[] result = new int[temperatures.length];
        //condition
        for(int i=0; i< temperatures.length; i++){
            int currTmp = temperatures[i];
            while(!tmp.isEmpty() && currTmp>temperatures[tmp.peek()]){
                int poppedIndex = tmp.pop();
                result[poppedIndex] = i - poppedIndex;
            }
            tmp.push(i);
        }
        //result or update
        return result;
        
    }
}
