import java.util.*;

public class substring {
    
  
    public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     String str = sc.nextLine();
    //     System.out.println(str);
    //     for(int i=0; i<=3; i++){
    //     for(int j=i+1; j<=4; j++){
    //         System.out.print(str.substring(i,j) + " ");
    //     }
    // }

    String s = "hello";
    // String t = "hello";
    // t = "mello";
    // System.out.println(t);

    s = s.substring(0,2) + 'y'+s.substring(3);
    System.out.println(s);
    }
}
