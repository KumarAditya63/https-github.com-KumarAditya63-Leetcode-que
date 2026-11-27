class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int low = 0;
        int high = k-1;
        double sum = 0;
        
         for(int i = low; i <= high; i++){
            sum = sum + (double) nums[i] / k;
        }

        double res = sum;

        while(high <n ){
             res = Math.max(res, sum);
            low++;
            high++;
            if(high == n) break;
            sum = sum -(double) nums[low - 1] / k;
            sum = sum +(double) nums[high] / k;

        }
        return res;
        
    }
}