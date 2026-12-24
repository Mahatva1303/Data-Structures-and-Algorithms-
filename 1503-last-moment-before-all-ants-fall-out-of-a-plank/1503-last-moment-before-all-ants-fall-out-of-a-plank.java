class Solution {
    public int getLastMoment(int n, int[] left, int[] right) {
        int time = 0;
        for(var u : left)
        time = Math.max(time, u);
        for(var u : right)
        time = Math.max(time, n-u);
        return time;
    }
}