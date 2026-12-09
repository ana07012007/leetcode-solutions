class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for(int i = 0; i < mappings.length ; i++){
            if(map.containsKey(mappings[i][0])){
                map.get(mappings[i][0]).add(mappings[i][1]);
            }else{
                map.put(mappings[i][0] , new HashSet<>());
                map.get(mappings[i][0]).add(mappings[i][1]);
            }
        }
        int n = s.length();
        int m = sub.length();

        for(int i = 0 ; i <= n - m; i++){
            int index = 0;
            for(int j = 0 ; j <= m ; j++){
                if(j == m)return true;
                if(sub.charAt(j) == s.charAt(i + j)) continue;
                
                if(!(map.containsKey(sub.charAt(j)) && map.get(sub.charAt(j)).contains(s.charAt(i+j))))break;
                
            }
            
        }

        return false;
    }

    
}