import java.util.Arrays;
import java.util.Scanner;

public class Question5Bit {
    public static void main(String[] args) {
        
        
           
            Scanner sc = new Scanner(System.in);

            int n= sc.nextInt();

            int nums[]= new int[n];
            for(int i=0;i<n;i++){
                nums[i]=sc.nextInt();
            }

            System.out.println("our Array: "+ Arrays.toString(nums));



    
    }
    //find unique elment thorugh xor

    static int findUnique(int nums[]){
        int n= nums.length;
        int xor =0;

        for(int num:nums){
            xor ^=num;
        }
        return xor; 
    }
    
}
