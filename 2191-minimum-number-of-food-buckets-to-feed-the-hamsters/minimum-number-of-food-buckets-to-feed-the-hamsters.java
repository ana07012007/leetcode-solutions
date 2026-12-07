class Solution {
    public int minimumBuckets(String hamsters) {
        int i = 0;
        char[] arr = hamsters.toCharArray();
        int ans = 0;

        while(i < arr.length){
            while(i < arr.length && arr[i] != 'H')i++;
            if(i == arr.length)break;
            
            if(i > 0 && arr[i - 1] == '1'){
                i++;
                continue;
            }

            if(i < arr.length - 1 && arr[i+1] == '.'){
                arr[i+1] = '1'; ans++;
            }
            else if(i > 0 && arr[i-1] == '.'){
                arr[i-1] = '1'; ans++;
            }
            else return -1;
            i++;
        }

        return ans;

    }
}