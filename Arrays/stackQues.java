import java.util.*;
public class stackQues {
    public static void main(String[] args){
        int[] arr = {3,1,2,7,5,6,11,13};
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];

        
        Stack<Integer> st = new Stack<>();
        for(int i =arr.length-1; i>=0; i--){
            while(!st.empty() && arr[st.peek()] <= arr[i]){
                st.pop();

            }
            if(!st.empty()){
                arr[i] = st.pop();
                
            }
            st.push(i);
        }
        for(int i =0;i<arr.length;i++){
            System.out.println();
        }
    }
}
