class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> looker = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            looker.put(nums[i], i);
        }
        
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (looker.containsKey(need) && looker.get(need) != i) {
                return new int[] { i, looker.get(need) };
            }
        }
        
        return new int[] {};
    }
}
