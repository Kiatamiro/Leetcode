class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
       Set<Integer> checker=new HashSet<>();
       for(int i=0;i<nums.length;i++)
       {
        if(checker.contains(nums[i]))return true;
        checker.add(nums[i]);
        if(checker.size()>k)checker.remove(nums[i-k]);
       }
       return false;
    }
}