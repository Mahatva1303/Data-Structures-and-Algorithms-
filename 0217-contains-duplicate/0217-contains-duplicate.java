// import java.util.*;
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for(int num : nums){
            if(!seen.add(num)){
                return true;
            }
        }
        return false;
    }
}

// we have choosen this because we want O(n) complexity nested for loop and two pointer is giving O(n^2) time complexity