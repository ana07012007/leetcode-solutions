class Solution {
    public int jump(int[] nums) {
        if(nums.length == 1)return 0;
        
        int ans = 1;
        int max = nums[0];
        int index = nums[0];

        for(int i = 1 ; i < nums.length ; i++){
            if(max >= nums.length -1){
                return ans ;
            }

            max = Math.max(max , nums[i] + i);
            if(max >= nums.length -1){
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