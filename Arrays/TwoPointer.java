import java.util.Scanner;

public class TwoPointer {

//     static void sortZeroesAndOnes(int[] arr){
//         int n = arr.length;
//         int count =0; 

//         for(int i =0; i<n; i++){
//             if(arr[i] == 0){
//                 count++;
//             }
//         }

//         for(int i=0;i<n;i++){
//             if(i<count){
//             arr[i] = 0;
//         } else{
//             arr[i]=1;
//         }
//     }
// }

// using SWAP method --\
 static void swap(int arr[], int left, int right){
    int temp = arr[left];
    arr[left] = arr[right];
    arr[right] = temp;
 }

 static void UsingSwap(int[] arr){
    int n =arr.length;
    int left =0;
    int right =n-1;

    while(left<right){
        if(arr[left] == 1 && arr[right] == 0){
            swap(arr , left , right);
            left++;
            right--;
        }

        if(arr[left] == 0){
            left++;
        }
        if(arr[right] == 1){
            right--;
        }
    }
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
    //    sortZeroesAndOnes(arr);
    UsingSwap(arr);
        for(int i =0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
    }
      System.out.println();

    }
}
