class Solution {
    public boolean isPalindrome(String s) {
        
        String clean = s.toLowerCase().replaceAll("[^a-z0-9]", "");


        int right = 0;
        int left = clean.length() - 1;

        for( char c : clean.toCharArray() ){
            
            if( clean.charAt(right) != clean.charAt(left)){
                return false;
            }

            right++;
            left--;
        }


        return true;
    }
}
