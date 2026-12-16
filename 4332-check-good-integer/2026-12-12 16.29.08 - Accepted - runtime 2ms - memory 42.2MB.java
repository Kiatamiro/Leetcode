class Solution {
    public boolean checkGoodInteger(int n) {
        int sum=0,pr=1;
        while(n>0)
        {
            int temp=n%10;
            sum+=temp;
            pr+=Math.pow(temp,2);
            n/=10;
        }
        return pr-sum>=50;
    }
}