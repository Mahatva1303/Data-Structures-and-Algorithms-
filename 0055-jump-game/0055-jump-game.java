class Solution {
    public boolean canJump(int[] nums) {
        int maxturn = 0;
        for(int i = 0; i < nums.length;i++){
            if(i > maxturn) return false;
            maxturn = Math.max(maxturn,i + nums[i]);
            if(maxturn >= nums.length-1){
                return true;
            }
        }
        return true;
    }
}

// time complexity O(n) space O(1)