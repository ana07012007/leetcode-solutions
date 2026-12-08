class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length ;
        int[] candy = new int[n];
        candy[0] = 1;

        for(int i = 1 ; i < n ; i++){
            if(ratings[i] > ratings[i-1])candy[i] = candy[i - 1] + 1;
            else candy[i]++;
        }
        int ans = candy[n-1];

        for(int i = n - 2; i >= 0 ; i--){
            if(ratings[i] > ratings[i+1])candy[i] = Math.max(candy[i] , candy[i + 1] + 1);
            ans += candy[i];
        }

        return ans;

    }
}