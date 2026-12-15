class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int result = nums[0] + nums[1] + nums[2];
        for(int i = 0; i < nums.length - 2; i++){
            for(int j = i + 1; j < nums.length - 1; j++){
                for(int k = j + 1; k < nums.length; k++){
                    int sum = nums[i] + nums[j] + nums[k];
                    if(sum == target){
                        return sum;
                    }
                    if(Math.abs(sum - target) < Math.abs(result - target)){
                        result = sum;
                    }
                }
            }
        }
        return result;
    }
}

// this is brute force approch as three loop so time complexity O(N^3)