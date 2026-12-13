class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int ans = 1;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < i; j++){
                if(prime(i-j)){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
            }

            ans = Math.max(ans, dp[i]);
        }

        return ans;
    }

    private boolean prime(int n){
        if(n <= 1) return false;

        for(int i = 2; i*i <= n; i++){
            if(n % i == 0){
                return false;
            }
        }

        return true;
    }
}