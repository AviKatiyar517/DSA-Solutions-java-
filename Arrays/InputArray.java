import java.util.Arrays;
import java.util.Scanner;

public class InputArray {
    static void changeArray(int[] arr){
        for(int i=0; i < arr.length; i++ ){
           arr[i] =5; 
        }
    }

    static void printArray(int[] arr){
        for(int i =0; i< arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n]; 

        System.out.println("enter "+ n + " array elements");

            for(int i =0; i< arr.length; i++){
                arr[i] = sc.nextInt();                 
    }
    System.out.println("original arr");
    
    printArray(arr);
    //  trying to copy arr to arr_1
    //  cloning(deep copy)
    // int[] arr_1 = arr.clone();

    // another method of copy
    int[] arr_1 = Arrays.copyOf(arr,3);
    System.out.println("copied arr_1");
    
    printArray(arr_1);
//    changing some values of arr_1

    arr_1[0]= 0;
    arr_1[1]=0;
    System.out.println(" original arr after changing the values");
    printArray(arr);
    System.out.println("copied arr after changing he values");
    printArray(arr_1);
    
    changeArray(arr);
    printArray(arr);
}
    
}