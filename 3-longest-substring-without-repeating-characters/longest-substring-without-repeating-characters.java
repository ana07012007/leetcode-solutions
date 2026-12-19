class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character , Integer> map = new HashMap<>();

        int l = 0 , r = 0 , max = 0;

        while(r < s.length()){
            if(map.containsKey(s.charAt(r))){
                int temp = map.get(s.charAt(r));
                while(l <= temp){map.remove(s.charAt(l));l++;}
            }
            
            map.put(s.charAt(r) , r);
            r++;
            
            max = Math.max(max , r - l );
        }

        return max;

    }
}