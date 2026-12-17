class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Boolean> numsMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            if(numsMap.containsKey(nums[i])) {
                return true;
            }
            numsMap.put(nums[i], true);
        }
        return false;
    }
}