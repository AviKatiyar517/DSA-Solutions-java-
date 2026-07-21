import java.util.*;

class Solution {
    public static boolean IsSubsequence(String s, String t){
        int i =0;
        int j=0;

        while(j < t.length() && i < s.length()){
            if(s.charAt(i) == t.charAt(j)){
                i++;
               
            }
            j++;
        }
        return i == s.length();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter String s : ");
        String s = sc.next();
        System.out.print("enter String t : ");
        String t = sc.next();

        boolean ans = IsSubsequence(s, t);
        System.out.println(ans);
    }
}