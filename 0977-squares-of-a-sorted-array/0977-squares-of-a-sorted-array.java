class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] absarray = new int[n];
        int left = 0;
        int right = nums.length - 1;
        int index = n - 1;

        while(left <= right){
            if(Math.abs(nums[left]) < Math.abs(nums[right])){
                absarray[index] = nums[right] * nums[right];
                right--;
            }
            else{
                absarray[index] = nums[left] * nums[left];
                left++;
            }
            index--;
        }
        return absarray;
    }
}