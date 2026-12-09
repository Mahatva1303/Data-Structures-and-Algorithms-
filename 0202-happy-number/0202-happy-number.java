class Solution {
    public boolean isHappy(int n) {
        while(n !=1 && n != 4){
            int total = 0;
        while(n > 0){
            int digit = n % 10;
            total += Math.pow(digit,2);
            n = n/10;
        }
            n = total;
 
        }
        return n ==1 ;
    }
}