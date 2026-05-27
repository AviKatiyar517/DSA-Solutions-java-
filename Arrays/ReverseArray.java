import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

    static void printArray(int[] arr){
        for(int i =0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
    }
      System.out.println();
}

//     static int[]  reversearray(int[] arr){
//         int n =arr.length;
//         int j =0;
//         int[] ans = new int[n];
//         // for(int i = n-1; i>=0;i--){
//         //     ans[j++]=arr[i];
//         // }
//         int i = n-1;
//         while(i>=0){
//             ans[j++] = arr[i--];
//         }
//         return ans;
//     }

    public static void main(String[] args){ 
        Scanner sc = new Scanner(System.in); 
        System.out.println("enter the size of array : ");
        int n = sc.nextInt();
        System.out.println("enter the values : ");
        int[] arr = new int[n];
        for(int i =0; i< arr.length; i++){
            arr[i] = sc.nextInt();
            
            
        }
        // int[] reversed = reversearray(arr);
        //     printArray(reversed);
        reverseArray(arr);
        // printArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    // using swap----
    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] =arr[j];
        arr[j] = temp;

    }

    static void reverseArray(int[] arr){
        int i =0, j=arr.length-1;

        while(i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
    }
}
