class Solution {
    public int maxArea(int[] height) {
        int tempmax = 0;
        for(int i = 0;i < height.length - 1;i++){

                if(height[i] * (height.length - 1 - i) <= tempmax){
                continue;
            }

            for(int j = i+1;j < height.length;j++){
                int h = Math.min(height[i],height[j]);
                int width = Math.abs(i - j);
                int area = h * width;
                if(tempmax < area){
                    tempmax = area;
                }
            }
        }
        return tempmax;
    }
}

// it is a brute force method optimal solution is two pointer