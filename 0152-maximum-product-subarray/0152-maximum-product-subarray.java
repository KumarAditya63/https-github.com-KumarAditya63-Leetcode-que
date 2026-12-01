class Solution {
    public int maxProduct(int[] nums) {
       int prod = 1;
        int maxi = Integer.MIN_VALUE;
        int n = nums.length;

        
        for (int i = 0; i < n; i++) {
            prod *= nums[i];
            maxi = Math.max(prod, maxi);
            if (prod == 0) prod = 1;
        }

        prod = 1;
        for (int i = n - 1; i >= 0; i--) {
            prod *= nums[i];
            maxi = Math.max(prod, maxi);
            if (prod == 0) prod = 1;
        }

        return maxi;
        
        
    }
}