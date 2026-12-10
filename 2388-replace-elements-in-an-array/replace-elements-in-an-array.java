class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i] , i);
        }

        for(int i = 0 ; i < operations.length ; i++){
            int num = operations[i][0];
            int index = map.get(num);
            nums[index] = operations[i][1];
            map.put(operations[i][1] , index);
        }

        return nums;
    }
}