import java.util.*;

public class string {
    
    public static void main(String[] args) {
        char[] arr = {'a','b','c','d'};
        String str = "abcd";
        String str2 = new String("xyz");

        // Scanner sc = new Scanner(System.in);
        // String name = sc.nextLine();
        // System.out.println(name);
        // System.out.println(name.length());
        // for(int i =0; i<name.length();i++){
        //     System.out.print(name.charAt(i)+" ");
        // }
        // //  indexof--

        // System.out.println(name.indexOf("a"));

        // compareTo--
        System.out.println(str2.compareTo(str));

        // contains--
        System.out.println(str.contains("cd"));

        // startsWith--
        System.out.println(str.startsWith("ab"));

        str +="avi";
        str2 += 10;
        System.out.println(str);
        System.out.println(str2);
        
    }
}
