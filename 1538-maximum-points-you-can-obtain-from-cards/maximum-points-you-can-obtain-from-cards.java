class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length - 1;
        int r = n;
        int lsum = 0;
        int rsum = 0;
        int max = Integer.MIN_VALUE;

        for(int i = 0 ; i < k ; i++)lsum += cardPoints[i];

        max = Math.max(max , lsum);

        for(int i = k - 1 ; i >= 0 ; i--){
            rsum += cardPoints[r--];
            lsum -= cardPoints[i];

            max = Math.max(max , lsum + rsum);
        }

        return max;

    }
}