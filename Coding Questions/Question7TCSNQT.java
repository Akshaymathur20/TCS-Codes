import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class Question7TCSNQT {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n= sc.nextInt();
        int nums[]= new int[n];

        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }

        System.out.println("Our array : "+ Arrays.toString(nums));


    }

    static void moveZeros(int nums[]){

        int index=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[index++]=nums[i];
            }
        }
        while(index<nums.length){
            nums[index++]=0;
        }

        // int n= nums.length;
        // int start=0;

        // for(int i=0;i<n;i++){
        //     if(nums[i]!=0){
        //         int temp = nums[i];
        //         nums[i]=nums[start];
        //         nums[start]=temp;
        //         start++;
        //     }
        // }
    }

    static int findDuplicate(int nums[]){
        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            if(set.contains(num)){
                return num;
            }
            set.add(num);
        }
        return -1;
    }


    static boolean isAnagram(String a,String b){
         
        char[] s1= a.toCharArray();
        char[] s2 = b.toCharArray();


        Arrays.sort(s1);
        Arrays.sort(s2);

        return Arrays.equals(s1, s2);

    }

    // find first no-repeating numbers;

    static char firstUnique(String str){
        
        for(int i=0;i<str.length();i++){
            if(str.indexOf(str.charAt(i))==str.lastIndexOf(str.charAt(i))){
                return str.charAt(i);
            }
        }
        return '_';
    }
    
}
