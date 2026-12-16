class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int minel = 101, maxel = 0;
        boolean[] seen = new boolean[101];
        
        for (int num : nums) {
            if (num > maxel) maxel = num;
            if (num < minel) minel = num;
            seen[num] = true;
        }
        
        List<Integer> res = new ArrayList<>();
        for (int i = minel + 1; i < maxel; i++) {
            if (!seen[i]) {
                res.add(i);
            }
        }
        return res;
    }
}
