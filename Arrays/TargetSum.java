import java.util.Scanner;

public class TargetSum {
    static int tripletSum(int[] arr, int target){
        int ans =0;
        int n = arr.length;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                for(int k=j+1; k<n; k++){
                    if(arr[i]+arr[j]+arr[k] == target){
                        ans++;
                    }
                }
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
        System.out.print("enter target : ");
        int target = sc.nextInt();
        System.out.println(tripletSum(arr, target));
    }
}
