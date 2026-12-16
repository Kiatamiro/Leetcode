class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int first=0,last=nums.length-1;
        while(first<=last)
        {
            if(nums[first]%2!=0)
            {
                swap(nums,first,last);
                last--;
            }
            else first++;
        }
        return nums;
    }
  private void swap(int[] nums, int i, int j) {
    int temp = nums[i];
    nums[i] = nums[j];
    nums[j] = temp;
}
}