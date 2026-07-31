class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() -1;
        while(right>left){
            char charl = s.charAt(left);
            char charr = s.charAt(right);
            if(!Character.isLetterOrDigit(charl)){
                left++;
            }
            else if(!Character.isLetterOrDigit(charr)){
                right--;
            }
            else{
                if (Character.toLowerCase(charl) != Character.toLowerCase(charr)){
                return false;
            }
            left++;
            right--;
        }
        }
        return true;
    }
}
