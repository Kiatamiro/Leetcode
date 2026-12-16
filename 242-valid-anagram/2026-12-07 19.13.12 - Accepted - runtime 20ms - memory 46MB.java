class Solution {
    public boolean isAnagram(String s, String t) 
    {
        if(s.length()!=t.length())return false;
        HashMap<Character,Integer> first= new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char el=s.charAt(i);
            first.put(el,first.getOrDefault(el,0)+1);
        }
       for(int i=0;i<s.length();i++)
       {
        char c=t.charAt(i);
        if(!first.containsKey(c)||first.get(c)==0)return false;
        else first.put(c,first.get(c)-1);
       }
        return true;
    }
}