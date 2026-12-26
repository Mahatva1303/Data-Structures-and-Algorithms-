class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long current =0;
        for(int i = 0;i <k;i++){
            current +=nums[i];
        }
        long max = current;
        for(int i = k;i < nums.length;i++){
            current += nums[i] - nums[i - k];
            if(current > max){
                max = current;
            }
        }
        return (double)max/k;
    }
}

// Time complexity O(N)