class Solution {
    public int bulbSwitch(int n) {
        int count = 0;
        for(long i = 1;i <= n;i++){
            long squr = i*i;
            if(squr <= n){
                count++;
            }
        }
        return count;
    }
}

// time compleity o(ttot n)
// can see pattern forming like if n = 9 elemts whose square root is less than or equal to 9 are on so doing that