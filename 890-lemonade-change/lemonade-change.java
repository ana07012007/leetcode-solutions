class Solution {
    public boolean lemonadeChange(int[] bills) {
        int[] arr = new int[2];

        for(int i = 0; i < bills.length ; i++){
            if(bills[i] == 5){
                arr[0]++;
            }
            else{
                int r = bills[i] - 5;
                if(r == 5){
                    if(arr[0] == 0)return false;
                    else arr[0]--;
                    arr[1]++;
                }else{
                    if(arr[1] == 0){
                        if(arr[0] <3)return false;
                        arr[0] -= 3;
                    } 
                    else{
                        if(arr[0] == 0)return false;
                        arr[1]--;
                        arr[0]--;
                    } 
                    if(bills[i] == 10)arr[1]++;
                }

            }
        }

        return true;
    }
}