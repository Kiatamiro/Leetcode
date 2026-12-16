class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int checker=nums[0],colrn=1,maxcol=0,res=nums[0];
        for(int i=0;i<nums.length;i++)
        {
            if(i==0)continue;
            if(nums[i]!=checker){checker=nums[i];
            colrn=1;
            }
            else colrn++;
            if(maxcol<colrn&&colrn>=nums.length/2)
            {
                maxcol=colrn;
                res=checker;
            }
        }
        return res;
    }
}