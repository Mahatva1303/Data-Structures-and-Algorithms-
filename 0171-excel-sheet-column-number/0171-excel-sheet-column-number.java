class Solution {
    public int titleToNumber(String columnTitle) {
        long ans = 0;
        for(int i = 0;i < columnTitle.length();i++){
            ans = ans*26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return (int) ans;
    }
}

//Time complexity O(n)
//columnTitle.charAt(i) - 'A' + 1 because to convert ASCII in numerical value exaple B == 66 SO B-A = 1, 1+1 = 2 AND FOR QUESTION B = 2