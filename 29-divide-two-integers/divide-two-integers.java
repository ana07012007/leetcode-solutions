class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend == divisor)return 1;
        if(divisor == 1)return dividend;
        if(divisor == -1 && dividend > 0)return -dividend;

        long ans = 0;
        
        boolean sign = true;
        if(dividend < 0 && divisor > 0)sign = false;
        if(dividend >= 0 && divisor < 0)sign = false;
        long d = Math.abs((long)dividend);
        long n = Math.abs((long)divisor);

        while(d >= n){
            int count = 0;
            while(d >=  (n << (count+1)))count++;
            ans += (1L << count);
            d -= (n << count);
        }
        if(ans >= Integer.MAX_VALUE){
            if(sign == true)return Integer.MAX_VALUE;
            else return Integer.MIN_VALUE;
        }

        return sign ? (int)ans :(int) -ans ;
        
    }
}