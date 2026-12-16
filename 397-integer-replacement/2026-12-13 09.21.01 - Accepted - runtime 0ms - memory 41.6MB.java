class Solution {
    public int integerReplacement(int n) {
        long res=n;
        int count=0;
        while(res>1)
        {
            if(res%2==0)
            {
                res/=2;
                count++;
            }
            else if(res==3||res%4==1)
            {
                count++;
                res-=1;
            }
            else
            {
                count++;
                res+=1;
            }
        }
        return count;
    }
}