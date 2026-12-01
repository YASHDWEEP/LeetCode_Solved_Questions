

// import java.util.*;

// class Solution {
//     public int nthUglyNumber(int n, int a, int b, int c) {

//         TreeSet<Long> set = new TreeSet<>();

//         for (long i = 1; i <= n; i++) {
//             set.add(i * a);
//             set.add(i * b);
//             set.add(i * c);
//         }

//         int count = 0;

//         for (long num : set) {
//             count++;

//             if (count == n) {
//                 return (int) num;
//             }
//         }

//         return -1;
//     }
// }
class Solution {
    public long gcd(long a , long b){
        while (b != 0 ){
            long temp = b ; 
            b =  a % b; 
            a = temp ; 
        }
        return a; 
    }
    public long LCM (long a , long b ){
        long lcm = ((a/gcd(a,b))*b); 
        return lcm ; 
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1 ; 
        long high = 2000000000L ; 
        long ab = LCM(a,b); 
        long bc = LCM(b,c); 
        long ac = LCM(a,c); 
        long abc = LCM (ab,c); 

        long ans = high; 
        
        while (low <= high ){
            long mid = low +(high - low )/2 ; 
            long count = mid/a  + mid/b + mid/c - mid /ab -mid /bc -mid /ac + mid /abc ; 
            if (count >=  n){
                ans = mid ; 
                high = mid -1 ;
            } else {
                low = mid + 1; 
            }
        }
    return (int )ans;  
    }
}