class Solution {
    public int totalFruit(int[] fruits) {
        int t1 = -1 , c1 = 0 , t2 = -1 , c2 = 0;

        int l = 0 , r = 0 , max = 0;

        while(r < fruits.length){

            if(fruits[r] == t1)c1++;
            else if(fruits[r] == t2)c2++;
            else if(t1 == -1){
                t1 = fruits[r];
                c1 = 1;
            }else if(t2 == -1){
                t2 = fruits[r];
                c2 = 1;
            }
            else{
                while(c1 != 0 && c2 != 0){
                    if(fruits[l] == t1)c1--;
                    else if(fruits[l] == t2)c2--;
                    l++;
                }
                if(c1 == 0){t1 = fruits[r];c1 = 1;}
                else {t2 = fruits[r];c2 = 1;}

            }
            r++;
            max = Math.max(max , c1 + c2);
        }

        return max;
    }
}