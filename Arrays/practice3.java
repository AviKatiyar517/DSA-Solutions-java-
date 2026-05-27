import java.util.*;

public class practice3 {
    static int CountOfGreaterElements(int[] arr , int x){
        int count =0;
        int i =0;
        while(i< arr.length){
            if(arr[i] >x){
                count++;
            }
            i++;
        }
         return count;
    }
   

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array : ");
        int n = sc.nextInt();
        System.out.println("enter the values : ");
        int[] arr = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("enter x :");
        int x = sc.nextInt();
        System.out.println("the no. of elements greater than x is :");
        System.out.println(CountOfGreaterElements(arr, x));
    }
}
