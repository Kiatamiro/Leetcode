class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long firstSum = 0;
        long lastSum = 0;
        long minimum = Long.MAX_VALUE;
        int ind = -1;

        for (int num : nums) {
            lastSum += num;
        }

        for (int i = 0; i < n; i++) {
            firstSum += nums[i];
            lastSum -= nums[i];

            long leftAvg = firstSum / (i + 1);
            long rightAvg = (n - 1 - i == 0) ? 0 : lastSum / (n - 1 - i);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minimum) {
                minimum = diff;
                ind = i;
            }
        }

        return ind;
    }
}
