class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;

        for(int n : bills){
            if(n == 5){
                five++;
            }
            else{
                if(n == 10){
                    if(five == 0)return false;
                    five--;
                    ten++;
                }else{
                    if(ten == 0){
                        if(five < 3)return false;
                        five -= 3;
                    }else{
                        if(five == 0)return false;
                        ten--;
                        five--;
                    }
                }
            }
        }

        return true;
    }
}