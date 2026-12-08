class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = n -1 ;

        long avg = 0;
        for(int num : nums)avg += num;
        long mindiff = Math.abs(avg/n);
        
        long temp = 0;
        for(int i = 0 ; i < n - 1; i++){
            temp += nums[i];
            avg -= nums[i];
            long diff = Math.abs(temp/(i+1) - avg/(n-i-1));
            if(mindiff > diff){
                mindiff = diff;
                ans = i;
            }
            if(mindiff == diff)ans = Math.min(ans , i);
        }

        return ans;
    }
}