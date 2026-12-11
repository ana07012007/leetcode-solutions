class Solution {
    public int jump(int[] nums) {
        if(nums.length == 1)return 0;
        int l = 0;
        int r = nums[0];
        int n = nums.length ;
        int jump = 0;

        while(r < n - 1){
            int far = 0;
            for(int i = l; i <= r ; i++){
                far = Math.max(far , i + nums[i]);
            }
            l = r + 1;
            r = far;
            jump++;
        }

        return jump + 1;
    }
}