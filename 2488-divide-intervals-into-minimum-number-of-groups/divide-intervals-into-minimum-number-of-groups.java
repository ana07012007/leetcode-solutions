class Solution {
    public int minGroups(int[][] intervals) {
        int[] dep = new int[intervals.length];
        for(int i = 0 ; i < intervals.length ; i++){
            dep[i] = intervals[i][1];
        }

        Arrays.sort(intervals , (a , b) -> Integer.compare(a[0] , b[0]));
        Arrays.sort(dep);

        int i = 0 , j = 0 , ans = 1, cnt = 0;

        while(i < intervals.length && j < dep.length){
            if(intervals[i][0] <= dep[j]){
                cnt++;
                i++;
            }
            else if(intervals[i][0] > dep[j]){
                cnt--;
                j++;
            }else{
                
                i++;
                j++;
            }

            ans = Math.max(ans, cnt);
        }

        return ans;
    }
}