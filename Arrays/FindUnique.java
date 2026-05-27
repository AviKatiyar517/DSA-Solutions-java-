import java.util.Scanner;

public class FindUnique {

    static int findUnique(int[] arr){
        int n = arr.length;
        for(int i=0; i<n ; i++){
            for(int j =i+1; j<n; j++){
                if(arr[i] == arr[j]){
                    arr[i] = arr[j] =Integer.MIN_VALUE;
                    
                }
            }
        }
        int ans =0;
        for(int i=0; i<n ; i++){
            if(arr[i] > 0){
                ans = arr[i];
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

        System.out.println(findUnique(arr));
    }
}
