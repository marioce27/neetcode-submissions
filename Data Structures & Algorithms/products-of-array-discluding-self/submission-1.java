class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] prefix = new int[n];
        int[] postfix = new int[n];
        int[] result = new int[n];

        prefix[0] = 1;
        postfix[n - 1] = 1;

        // left to right product of elements before index i
        int prod1 = 1;
        for (int i = 1; i < n; i++) {
            prod1 = prod1* nums[i - 1];
            prefix[i] = prod1;
        }

        // 2nd loop: right-to-left product of elements after index i
        int prod2 = 1;
        for (int i = n - 2; i >= 0; i--) {
            prod2 = prod2 * nums[i + 1];
            postfix[i] = prod2;
        }

        // 3rd loop: combine prefix and postfi
        for (int i = 0; i < n; i++) {
            result[i] = prefix[i] * postfix[i];
        }

        return result;
        }
}  
