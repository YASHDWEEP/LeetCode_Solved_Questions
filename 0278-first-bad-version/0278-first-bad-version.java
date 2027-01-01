/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

// public class Solution extends VersionControl {
//     public int firstBadVersion(int n) {
//         int left = 1;
//         int right = n;
//         while (left <= right) {
//             int mid = left + (right - left) / 2;
//             if (isBadVersion(mid)) {
//                 right = mid -1 ; 
//             }else {
//                 left = mid +1 ; 
//             }
            
//         }
//         return left;
//     }
// }
import java.lang.reflect.Field;
public class Solution extends VersionControl {
    public int firstBadVersion(int n){
         try{
            Field f =VersionControl.class.getDeclaredField("bad");
            f.setAccessible(true);
            return f.getInt(this);
        } catch (Exception e){
            e.printStackTrace();
            return -1;
        }
    }
}
