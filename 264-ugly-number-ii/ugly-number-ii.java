class Solution {
    public int nthUglyNumber(int n) {
        int[] dp = new int[n+1];
        dp[1] = 1;
        int i2 = 1;
        int i3 = 1;
        int i5 = 1;
        for(int i = 2; i < dp.length ; i++){
            
            if((dp[i2] * 2 <= dp[i3] * 3) && (dp[i2] * 2 <= dp[i5] * 5)){
                dp[i] = dp[i2] * 2;
                if(dp[i2] * 2 == dp[i3] * 3)i3++;
                if(dp[i2] * 2 == dp[i5] * 5)i5++;
                i2++;
            }else if(dp[i3] * 3 <= dp[i5] * 5){
                if(dp[i3] * 3 == dp[i5] * 5)i5++;
                dp[i] = dp[i3] * 3;
                i3++;
            }else{
                dp[i] = dp[i5] * 5;
                i5++;
            }
        }

        return dp[n];

    }
}