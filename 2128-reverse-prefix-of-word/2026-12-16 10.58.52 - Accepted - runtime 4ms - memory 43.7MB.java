class Solution {
    public String reversePrefix(String word, char ch) {
        int ind=0;
        for(int i=0;i<word.length();i++)
        {
            if(word.charAt(i)==ch)
            {
                ind=i;
                break;
            }
        }
        String res="";
        for(int i=ind;i>-1;i--)
        {
            res+=word.charAt(i);
        }
        for(int i=ind+1;i<word.length();i++)res+=word.charAt(i);
        return res;
    }
}