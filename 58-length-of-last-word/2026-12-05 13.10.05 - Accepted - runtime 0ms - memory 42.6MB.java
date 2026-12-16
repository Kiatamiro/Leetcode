class Solution {
    public int lengthOfLastWord(String s) {
        int first=s.length(),last=-1;
        for(int i=s.length()-1;i>-1;i--)
        {
            if(s.charAt(i)!=' ')
            {
                first=i;
                break;
            }
        }
        for(int i=first-1;i>-1;i--)
        {
            if(s.charAt(i)==' ')
            {
                last=i;
                break;
            }
        }
        return first-last;
    }
}