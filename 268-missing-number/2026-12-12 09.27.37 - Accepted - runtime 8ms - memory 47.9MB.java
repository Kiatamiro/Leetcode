class Solution {
    public int missingNumber(int[] nums) {
        int left=0;
        int right=nums.length-1;
        Arrays.sort(nums);
        while(left<=right)
        {
            int mid = left + (right - left) / 2;
            if(nums[mid]==mid)left=mid+1;
            else right=mid-1;
        }
        return left;
    }
}