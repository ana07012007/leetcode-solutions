class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character , Integer> map = new HashMap<>();

        for(char c : t.toCharArray())map.put(c , map.getOrDefault(c , 0) + 1);

        int l = 0 , r = 0;
        int startIndex = 0;
        int minlen = s.length();
        boolean check = false;
        int count = 0;

        while(r < s.length()){
            map.put(s.charAt(r) , map.getOrDefault(s.charAt(r) , 0) - 1);
            if(map.get(s.charAt(r)) >= 0)count++;

            if(count == t.length()){
                if(r - l + 1 <= minlen){
                    minlen = r - l + 1;
                    startIndex = l;
                    check = true;
                }
                while(l < s.length() && count == t.length()){
                    map.put(s.charAt(l) , map.get(s.charAt(l)) + 1);
                    if(map.get(s.charAt(l)) > 0){
                        count--;
                    }
                    if(r - l + 1 <= minlen){
                        minlen = r - l + 1;
                        startIndex = l ;
                        check = true;
                    }
                    

                    l++;
                }
            }

            r++;
        }

        if(count == t.length()){
            if(r - l + 1 <= minlen){
                minlen = r - l + 1;
                startIndex = l;
                check = true;
            }
        }

        if(check)return s.substring(startIndex , startIndex + minlen);
        return "";
    }
}