class Solution {
    public int findContentChildren(int[] g, int[] s) {
        if(s.length == 0){
            return 0;
        }

        Arrays.sort(g);
        Arrays.sort(s);

        int count = 0;
        for(int i = 0; i < s.length; i++){
            if(count < g.length && s[i] >= g[count]){
                count++;
            }
        }
        return count;
    }
}

