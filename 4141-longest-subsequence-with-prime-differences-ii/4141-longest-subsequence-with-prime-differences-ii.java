
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int x : nums) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }

        int[] zanurevilo = nums.clone();

        int maxDiff = max - min;

        boolean[] prime = new boolean[maxDiff + 1];
        Arrays.fill(prime, true);

        if (maxDiff >= 0) prime[0] = false;
        if (maxDiff >= 1) prime[1] = false;

        for (int i = 2; i * i <= maxDiff; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= maxDiff; j += i) {
                    prime[j] = false;
                }
            }
        }

        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int ans = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                int diff = Math.abs(zanurevilo[i] - zanurevilo[j]);

                if (prime[diff]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            ans = Math.max(ans, dp[i]);
        }

        return ans;
    }
}
