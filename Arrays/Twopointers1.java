import java.util.Scanner;

public class Twopointers1 {

    static void UsingSwap(int arr[] ,int left, int right){
        int temp = arr[left];
        arr[left]=arr[right];
        arr[right] = temp;
    }
    
    // QUESTION 1--
    // static void SortEvenOdd(int[] arr){
    //     int n = arr.length;
    //     int left = 0;
    //     int right = n-1;

    //     while(left < right ){
    //         if(arr[left]%2 != 0 && arr[right] %2 ==0){
    //             UsingSwap(arr, left ,right);
    //             left++;
    //             right--;

    //         }
    //         if(arr[left] %2 ==0){
    //             left++;
    //         }
    //         if(arr[right] %2 !=0){
    //             right--;
    //         }
    //     }
    // }

    // QUESTION 2--
    static int[] sortSquares(int[] arr){
         int n = arr.length;
         int left =0, right = n-1;
         int[] ans = new int[n];
         int k =n-1;
         while(left <= right){
            if(Math.abs(arr[left]) >= Math.abs(arr[right])){
                ans[k--] = arr[left] * arr[left];
                left++;
            } else {
                ans[k--] = (arr[right])*(arr[right]);
                right--;
            }
         }
         return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 
        System.out.println("enter the size of array : ");
        int n = sc.nextInt();
        System.out.println("enter the values : ");
        int[] arr = new int[n];
        for(int i =0; i< arr.length; i++){
            arr[i] = sc.nextInt();
            
        }
    
    // System.out.println("sorted even odd");
    //    SortEvenOdd(arr);
    System.out.println("sorted squares");
     int[] ans = sortSquares(arr);
    
        for(int i =0; i<ans.length; i++){
        System.out.print(ans[i] + " ");
    }
      System.out.println();


    }
}
 