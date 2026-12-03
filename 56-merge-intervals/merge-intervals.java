class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<int[]> list = new ArrayList<>();

        Arrays.sort(intervals , (a , b) -> Integer.compare(a[0] , b[0]));

        int i = 0;
        while(i < intervals.length){
            int start = intervals[i][0];
            int end = intervals[i][1];
            i++;
            while(i < intervals.length && end >= intervals[i][0]){
                end = Math.max(end , intervals[i][1]);
                i++;
            }

            list.add(new int[]{start , end});
        }

        int[][] ans = list.toArray(new int[list.size()][]);

        return ans;
    }
}