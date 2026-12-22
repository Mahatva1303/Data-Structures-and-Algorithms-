class Solution {
    public static int reversing(int y){
        int reversed = 0;
        while(y != 0){
            int digit = y % 10;

            if(reversed > Integer.MAX_VALUE / 10 ||
               reversed < Integer.MIN_VALUE / 10){
                return 0;
            }
            reversed = reversed*10 + digit;
            y /=10;
        }
        return reversed;
    }
    public int reverse(int x) {
        int result = reversing(x);
        return result;
    }
}