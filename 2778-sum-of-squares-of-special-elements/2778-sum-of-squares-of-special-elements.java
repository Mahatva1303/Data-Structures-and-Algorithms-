class Solution {
    public int sumOfSquares(int[] nums) {
        int len = nums.length;
        int sum = 0;
        int result = 0;
        for(int i = 0;i< len ;i++){
            if(len % (i+1)  == 0){
                 int doub = nums[i] * nums[i];
                 sum += doub;
            }
            result = sum;
        }
        return result;    
    }
}