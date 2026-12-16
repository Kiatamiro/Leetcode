class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int maxLen = 1;
        int prevLen = 0;
        int currLen = 1;
        int prevEndIdx = -1;

        for (int i = 1; i <= n; i++) {
            if (i < n && nums[i] >= nums[i - 1]) {
                currLen++;
            } else {
                maxLen = Math.max(maxLen, Math.min(n, currLen + 1));

                if (prevLen > 0) {
                    boolean canReplaceLeft = (prevLen == 1) || (nums[prevEndIdx - 1] <= nums[prevEndIdx + 1]);
                    boolean canReplaceRight = (currLen == 1) || (nums[prevEndIdx] <= nums[prevEndIdx + 2]);

                    if (canReplaceLeft || canReplaceRight) {
                        maxLen = Math.max(maxLen, prevLen + currLen);
                    }
                }

                prevLen = currLen;
                prevEndIdx = i - 1;
                currLen = 1;
            }
        }

        return maxLen;
    }
}
