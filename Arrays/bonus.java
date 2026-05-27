import java.util.*;
public class bonus {
    static int[] SmallestAndLargestElement(int[] arr, int k){
        int n = arr.length;
        Arrays.sort(arr);
        // int[] ans = {arr[0],arr[n-1]};
        int[] ans = {arr[k-1], arr[n-k]};
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       System.out.print("enter the size : ");
        int n =sc.nextInt();
       
        int[] arr = new int[n];
        System.out.print("enter the elements : ");
        for (int i =0; i < n; i++){
            arr[i] = sc.nextInt();
         
        }
         System.out.print("enter the kth element : ");
        int k =sc.nextInt();
        int[] ans = SmallestAndLargestElement(arr ,k);
        System.out.println(arr[k-1]);
        System.out.println(arr[n-k]);
   }
}
