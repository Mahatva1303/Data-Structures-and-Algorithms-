class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        Arrays.fill(answer,1);
        int left = 0;
        int right = n-1;
        int prefix = 1;
        int suffix = 1;

        while(left < n){
            answer[left] *= prefix;
            answer[right] *= suffix;
            prefix *= nums[left];
            suffix *= nums[right];
            left++;
            right--;
        }
        return answer;
    }
}