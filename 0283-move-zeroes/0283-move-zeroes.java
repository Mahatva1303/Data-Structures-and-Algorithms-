class Solution {
    public void moveZeroes(int[] nums) {
        int right = 0;

        for(int left = 0;left < nums.length;left++){
            if(nums[left] != 0){
                nums[right] = nums[left];
                right++;
            }
        }
        while(right < nums.length){
            nums[right] = 0;
            right++;
        }
    }
}