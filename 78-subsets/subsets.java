class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        solve(nums , ans , 0 , temp);
        return ans;
    }

    public void solve(int[] nums , List<List<Integer>> ans, int i , List<Integer> temp){
        if(i == nums.length){
            List curr = new ArrayList<>(temp);
            ans.add(curr);
            return;
        }
        solve(nums , ans , i + 1 , temp);
        temp.add(nums[i]);
        solve(nums , ans , i + 1 , temp);
        temp.remove(temp.size() - 1);

    }
}