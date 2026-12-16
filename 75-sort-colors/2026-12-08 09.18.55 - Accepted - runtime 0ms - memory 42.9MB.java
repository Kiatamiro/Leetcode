class Solution {
    public void sortColors(int[] nums) 
    {
        int colk=0,colb=0,cols=0;
        for(int i=0;i<nums.length;i++)
        {
            switch(nums[i])
            {
                case 0:colk++;
                break;
                case 1: colb++;
                break;
                case 2: cols++;
                break;
            }
        }
        int shag=0;
        while(colk>0)
        {
            nums[shag]=0;
            colk--;
            shag++;
        }
        while(colb>0)
        {
            nums[shag]=1;
            colb--;
            shag++;
        }
        while(cols>0)
        {
            nums[shag]=2;
            cols--;
            shag++;
        }
    }
}