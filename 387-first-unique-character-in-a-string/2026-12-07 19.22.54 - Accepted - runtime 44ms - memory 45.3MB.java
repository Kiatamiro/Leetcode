class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> looking= new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            looking.put(c,looking.getOrDefault(c,0)+1);
        }
        for(int i=0;i<s.length();i++)
        {
           char c=s.charAt(i);
           if(!looking.containsKey(c))return -1;
           else
           {
            if(looking.get(c)==1)return i;
           }
        }
        return -1;
    }
}