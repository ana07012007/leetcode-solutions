class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> list = new ArrayList<>();

        int i = 0;
        while(i < intervals.length && intervals[i][1] < newInterval[0]){
            list.add(intervals[i]);
            i++;
        }
        boolean check = false;
        while(i < intervals.length){
            if(intervals[i][0] > newInterval[1]){
                list.add(newInterval);
                check = true;
                break;
            }
            else{
                int start = Math.min(intervals[i][0] , newInterval[0]);
                int end = Math.max(intervals[i][1] , newInterval[1]);
                i++;
                while(i < intervals.length && end >= intervals[i][0]){
                    end = Math.max(end , intervals[i][1]);
                    i++;
                }
                list.add(new int[]{start , end});
                check = true;
                
                break;
            }

        }
        if(!check)list.add(newInterval);

        while(i < intervals.length){
            list.add(intervals[i]);
            i++;
        }

        int[][] ans = new int[list.size()][2];
        for(int j = 0 ; j < list.size() ; j++){
            ans[j] = list.get(j);
        }

        return ans;
    }
}