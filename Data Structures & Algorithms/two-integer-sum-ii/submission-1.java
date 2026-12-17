class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int right = 0;
        int left = numbers.length - 1;

        while (right < left) {

            int sum = numbers[right] + numbers[left];

            if( sum > target){
                left--;
            }else if( sum < target){
                right++;
            }else{
                return new int[]{ right + 1, left + 1};
            }


        }

        return new int[]{};
    }
}
