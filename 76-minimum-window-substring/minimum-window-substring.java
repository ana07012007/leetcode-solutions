class Solution {
    public String minWindow(String s, String t) {
        int l = 0 , r = 0;
        HashMap<Character , Integer> smap = new HashMap<>();
        HashMap<Character , Integer> tmap = new HashMap<>();

        int minlen = s.length();
        String ans = "";

        for(int i = 0 ; i < t.length() ; i++)tmap.put(t.charAt(i) , tmap.getOrDefault(t.charAt(i) , 0) + 1);
        while(r < s.length() && !tmap.containsKey(s.charAt(r)))r++;
        l = r;

        while(r < s.length()){
            if(tmap.containsKey(s.charAt(r)))smap.put(s.charAt(r) , smap.getOrDefault(s.charAt(r) , 0) + 1);
            while(isvalid(smap , tmap)){
                if(minlen >= r - l + 1){
                    minlen = r - l + 1;
                    ans = s.substring(l , r + 1);
                }
                smap.put(s.charAt(l) , smap.get(s.charAt(l)) - 1);
                l++;
                while(l < s.length() && !tmap.containsKey(s.charAt(l))){
                    l++;
                }
                
            }
            r++;
        }
        
        return ans;
    }

    boolean isvalid(HashMap<Character , Integer> map1 , HashMap<Character , Integer> map2){
        for(char c : map2.keySet()){
            if(map1.getOrDefault(c, 0) < map2.get(c))return false;
        }

        return true;
    }
}