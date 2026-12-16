class Solution {
    public boolean isHappy(int n) 
    {
        int res=0;
        while(n>0)
        {
            int digit=n%10;
            res+=digit*digit;
            n/=10;
        }
        if(res>=10)return isHappy(res);
        else return res==1||res==7;
    }
}