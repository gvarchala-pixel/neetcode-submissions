class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        /*
        banana/hour = k -> eating rate
        hours = h
        bananas in pile = piles[i]
        find min k -> eat all B in h hour
        all bananas/ hour = k
        how many hours = k * banaas 
        
        */
        int right = Arrays.stream(piles).max().getAsInt();
        int left =1;
        int result = right;
        while(left < right){
            int mid = left + (right - left)/2;
            long hours = 0;
            for(int p: piles) hours += Math.ceil((double)p / mid);
            if(hours<=h){
            right = mid;
            result = mid;   
            } 
            else left = mid+1;
        }
        return result;
    }
}
