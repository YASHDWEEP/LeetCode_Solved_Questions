class Solution {
    public String resultingString(String s) {
       char[]st=new char[s.length()];
       int top=-1;
       for(char a:s.toCharArray()){
        if(top>=0 && (Math.abs(a-st[top])==1 || Math.abs(a-st[top])==25)){
            top--;
        }
        else{
            st[++top]=a;
        }
       }
       return new  String(st,0,top+1);
    }
}
// class Solution {
//     public String resultingString(String s) {
//         // Stack <String> stack = new Stack<>(); 
//         StringBuilder stack = new StringBuilder();
//         for (char ch : s.toCharArray()) {
//             if (stack.length() > 0) {
//                 char top = stack.charAt(stack.length() - 1);
//                 int diff = Math.abs((ch - 'a') - (top - 'a'));
//                 if (diff == 1 || diff == 25) {
//                     stack.deleteCharAt(stack.length() - 1);
//                     continue;
//                 }
//             }
//             stack.append(ch); 
//         }
//         return stack.toString();
//     }
// }

// class Solution {
//     public String resultingString(String s) {
//         StringBuilder sb = new StringBuilder(s);
//         boolean found = true;
//         while (found) {
//             found = false;
//             for (int i = 0; i < sb.length() -1; i++) {
//                 int diff = Math.abs((sb.charAt(i) - 'a') - (sb.charAt(i + 1) - 'a'));
//                 if (diff == 1 || diff == 25) {
//                     sb.delete(i, i + 2);
//                     found = true;
//                     break;
//                 }
//             }
//         }
//         return sb.toString();
//     }
// }