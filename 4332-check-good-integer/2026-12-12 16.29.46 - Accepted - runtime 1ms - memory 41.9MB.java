class Solution {
    public boolean checkGoodInteger(int n) {
     int Sum=0;
     while(n>0)
     {
        int digit=n%10;
        Sum+=digit*digit-digit;
        n/=10;
     }   
     return Sum>=50;
    }
}