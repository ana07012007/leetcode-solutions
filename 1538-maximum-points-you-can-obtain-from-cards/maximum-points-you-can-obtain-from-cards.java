class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length - 1;
        int l = k - 1;
        int lsum = 0;
        int rsum = 0;
        int max = Integer.MIN_VALUE;

        for(int i = 0 ; i < k ; i++)lsum += cardPoints[i];

        max = Math.max(max , lsum);

        for(int i = n ; i > n - k ; i--){
            rsum += cardPoints[i];
            lsum -= cardPoints[l--];

            max = Math.max(max , lsum + rsum);
        }

        return max;

    }
}