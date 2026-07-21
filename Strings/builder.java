import java.util.*;
public class builder {
    public static void main(String[] args) {
        
        StringBuilder str = new StringBuilder("hello");
        str.append("world");
        str.setCharAt(0, 'm');
        System.out.println(str);
        str.insert(2, 'A');
        System.out.println(str);
        str.deleteCharAt(0);
        System.out.println(str);
        str.reverse();
        System.out.println(str);
        str.reverse();
        System.out.println(str);
        str.delete(0, 4);
        System.out.println(str);
    }
}
