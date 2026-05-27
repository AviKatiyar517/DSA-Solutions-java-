import java.util.Scanner;

public class subarrays {
    static void printsubarrays(int[] nums){
        int n = nums.length;
        
        for(int i =0;i<n; i++){
            int sum =0;
            for(int j =i; j<n; j++){
                sum += nums[j];
                for(int k=i;k<=j;k++){   
                    
                     System.out.print(nums[k]+" ");
                    
                }
                System.out.println("sum : "+ sum);
                System.out.println();
                
            }
            
            
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of the array : ");
        int n = sc.nextInt();
        System.out.print("enter the values : ");
        int nums[] = new int[n];
        for(int i =0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        printsubarrays(nums);
    }
        
    }

