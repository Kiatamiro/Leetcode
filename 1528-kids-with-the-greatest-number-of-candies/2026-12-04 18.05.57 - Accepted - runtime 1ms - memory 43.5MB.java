class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> res = new ArrayList<>(candies.length);
        int maxCandy = candies[0];
        
        for (int el : candies) {
            if (el > maxCandy) {
                maxCandy = el;
            }
        }
        
        for (int el : candies) {
            res.add(el + extraCandies >= maxCandy);
        }
        
        return res;
    }
}
