class Solution {
    public long GCD (long a ,long b ){
        while (b != 0 ){
            long temp =  b;
            b = a % b ; 
            a = temp ; 
        }
        return a ; 
    }
    public long LCM (long a , long b){
        return (a/GCD(a,b))*b ; 
    }


    public int  nthUglyNumber(long n, long a, long b, long c) {
        long low = 1 ; 
        long high = n * Math.min(a, Math.min(b,c)); 
        long ab = LCM (a,b); 
        long bc = LCM (b,c); 
        long ac = LCM (a,c); 
        long abc = LCM (ab, c); 
        long ans  = high ; 
        while (low <= high ){
            long mid = low + (high - low ) /2 ; 
            long count = mid / a + mid /b + mid / c -mid/ab - mid/ bc - mid /ac + mid/abc ; 
            if (count >= n){
                ans = mid ; 
                high = mid -1 ; 

            }else {
                low = mid +1 ; 
            }
        }       
        return (int) ans ; 
    }
}