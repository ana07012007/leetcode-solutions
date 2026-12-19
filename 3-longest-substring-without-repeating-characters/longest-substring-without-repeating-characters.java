class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();

        int l = 0 , r = 0 , max = 0;

        while(r < s.length()){
            if(set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }
            else{
                set.add(s.charAt(r));
                r++;
            }

            max = Math.max(max , r - l );
        }

        return max;

    }
}