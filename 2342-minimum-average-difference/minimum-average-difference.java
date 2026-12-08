class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        long sum = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int num : nums) {
            total += num;
        }

        for (int i = 0; i < n; i++) {
            sum += nums[i];

            long left = sum / (i + 1);
            long right = 0;

            if (i < n - 1) {
                right = (total - sum) / (n - i - 1);
            }

            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}