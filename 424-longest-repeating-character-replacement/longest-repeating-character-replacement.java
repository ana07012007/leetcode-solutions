class Solution {
    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];

        int l = 0 , r = 0 , max = 0 , ans = 0;

        while(r < s.length()){
            arr[s.charAt(r) - 'A']++;
            max = Math.max(max , arr[s.charAt(r) - 'A']);

            int diff = r - l + 1 - max;
            
            if(diff <= k)ans = Math.max(ans , r - l + 1);
            while(diff > k){
                arr[s.charAt(l) - 'A']--;
                max = 0;
                for(int num : arr)max = Math.max(max , num);
                l++;
                diff = r - l + 1 - max;
            }

            r++;
        }

        return ans;
    }
}