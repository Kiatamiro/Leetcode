class Solution {
    public int minimumBuckets(String hamsters) {
        int buckets = 0;
        int lastFood = -2; 

        for (int i = 0; i < hamsters.length(); i++) {
            if (hamsters.charAt(i) == 'H') {
               
                if (lastFood == i - 1) {
                    continue;
                }
               
                if (i + 1 < hamsters.length() && hamsters.charAt(i + 1) == '.') {
                    lastFood = i + 1;
                    buckets++;
                } 
               
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    lastFood = i - 1;
                    buckets++;
                } 
             
                else {
                    return -1;
                }
            }
        }
        
        return buckets;
    }
}
