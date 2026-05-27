
import java.util.Scanner;

// public class MaxSubArray {
//     static void MxSum(int[] nums){
//         int n = nums.length;
//         //int currsum =0;
//         int maxsum = Integer.MIN_VALUE;
        
//         for(int i=0;i<n; i++){
             
//             for(int j =i; j<n; j++){
//                 int currsum =0;
//                 for(int k=i;k<=j;k++){   
//                     currsum += nums[k];
//                     maxsum=Math.max(currsum,maxsum);
//                 }
//                  //System.out.println(currsum);
//                 // if(maxsum < currsum){
//                 //     maxsum = currsum;
//                 // }
//             }
//         }
//         System.out.println("max sum = "+maxsum);
//     }

    // using prefixsum ---

    static void prefixSumArray(int[] nums){
            int n = nums.length;
            int[] ans = new int[n];
            ans[0] = nums[0];
            int currsum =0;
            int maxsum = Integer.MIN_VALUE;
            
            for(int i =1; i<n; i++){
                ans[i] = ans[i-1] + nums[i];
            } 


             for(int i =0;i<n; i++){
           
            currsum =0;
            for(int j =i; j<n; j++){
                if(i==0){
                    currsum = ans[j];
                }else{
              
                currsum = ans[j]-ans[i-1];
                }
                
                if(maxsum < currsum){
                    maxsum = currsum;
                }
            }
            
        }
        System.out.println("maxsum - "+maxsum);
    }


        // using KADANE'S algo   (BEST WAY)--
 
// static void Kadane_MaxSum(int[] nums){
//     int n = nums.length;
//     int currsum=0;
//     int maxsum = Integer.MIN_VALUE;
//     for(int i=0; i<n; i++){
//       currsum += nums[i];
//       if(currsum < 0){
//         currsum =0;
//       }
//       if(currsum > maxsum){
//         maxsum = currsum;
//       }
        
//     }
//     System.out.println("max sum : "+maxsum);
// }

    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of the array : ");
        int n = sc.nextInt();
        System.out.print("enter the values : ");
        int nums[] = new int[n];
        for(int i =0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        MxSum(nums);
        // prefixSumArray(nums);
        // Kadane_MaxSum(nums);
    }

}

