class Solution {
    public boolean checkValidString(String s) {
        int min = 0;
        int max = 0;
        int count = 0;
        for(char c : s.toCharArray()){
            if(c == '('){
                min++;
                max++;
            }
            else if(c == ')'){
                if(min != 0 )min--;
                max--;   
            }
            else{
                if(min > 0)min--;
                max++;
            }
            if(max < 0)return false;

            
        }

        return min == 0;
    }
}