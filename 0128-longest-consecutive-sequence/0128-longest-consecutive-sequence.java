class Solution {
    public int longestConsecutive(int[] nums) {
//         if(nums.length == 0){
//             return 0;
//         }
//         Arrays.sort(nums);
//         int maxcount = 1;
//         int count = 1;
//         for(int i = 0;i<nums.length-1;i++){
//             if(nums[i+1] == nums[i]){
//                 continue;// for duplication
//             }
//             if(nums[i+1] == nums[i]+1){
//                 count++;
//                 maxcount = Math.max(count,maxcount);
//             }
//             else{
//                 count = 1;// if no element is consecutive so always any one member be consider consecutive
//             }
//         }
//         return maxcount;
//     }
// } time complexity O(n log n)

        if(nums.length == 0){
            return 0;
        }

        Set<Integer>seen = new HashSet<>();
        for(int num : nums){
            seen.add(num);
        }

        int maxCount = 0;

        for(int num : seen){
            if(!seen.contains(num-1)){
                int current = num;
                int count = 1;

                while(seen.contains(current + 1)){
                    current++;
                    count++;
                }
                maxCount = Math.max(maxCount,count);
            }
        }
        return maxCount;
    }
}

// time complexity O(n)