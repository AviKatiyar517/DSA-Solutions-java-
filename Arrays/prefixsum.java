import java.util.*;

public class prefixsum {

        static int[] prefixSumArray(int[] arr){
            int n = arr.length;
            int[] ans = new int[n];
            ans[0] = arr[0];
            
            for(int i =1; i<n; i++){
                ans[i] = ans[i-1] + arr[i];
            } 
            return ans;
        }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of the array : ");
        int n = sc.nextInt();
        System.out.print("enter the values : ");
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int[] ans = prefixSumArray(arr);
            System.out.print(Arrays.toString(ans));
    }
}
