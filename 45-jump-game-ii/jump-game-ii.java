class Solution {
    public int jump(int[] nums) {
        if(nums.length == 1)return 0;
        int[] dp = new int[nums.length];

        for(int i = 0 ; i < dp.length ; i++){
            dp[i] = nums[i] + i;
        }
        int ans = 1;
        int max = dp[0];
        int index = dp[0];
        boolean check = false;

        for(int i = 1 ; i < dp.length ; i++){
            if(max >= dp.length -1){
                return ans ;
            }

            max = Math.max(max , dp[i]);
            if(max >= dp.length -1){
                return ans + 1;
            }
            
            if(index == i){
                ans++;
                index = max;
                
            }
            
            
        }

        return ans ;
    }
}