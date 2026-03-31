import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class Question3Reverse {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = sc.nextInt();

        int nums[]= new int[n];

        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }

        System.out.println("Our Array: "+ Arrays.toString(nums));
        reverseArray(nums);
        System.out.println("Reverse Array: "+Arrays.toString(nums));

        countEvenOdd(nums);
        
        System.out.println("Total sum of elements in array: "
         + sumOfArray(nums));

        }
        static void reverseArray(int nums[]){
        int n= nums.length;

        int start =0,end = n-1;

        while(start<=end){
            int temp = nums[start];
            nums[start]=nums[end];
            nums[end]= temp;
            start++;
            end--;
        }
    }

    //revers a string
    static String reverseString(String str){

        String rev =" ";

        for(int i =str.length();i>=0;i--){
            rev +=str.charAt(i);
        }
        return rev;
    }

    //cointing even and odd
    static void countEvenOdd(int nums[]){
        int even =0;
        int odd = 0;

        for(int num:nums){
            if(num%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Even Numbers in array: "+ even);
        System.out.println("Odd Numbers in array: "+ odd);
    }

    //sum of array
    static int sumOfArray(int nums[]){
        int n= nums.length;

        int sum =0;
        for(int num:nums){
            sum +=num;
        }
        return sum;
    }

    //find missing number in array;

    static int missingNumber(int nums[]){
        int n= nums.length;

        int totalSum= n *(n+1)/2;
        int sum =0;

        for(int num:nums){
            sum+=num;
        }

        return totalSum-sum;
    }

    //count frequency of elment;

    static int frequencyOfElement(int nums[],int key){
        int n= nums.length;

        int count =0;

        for(int num:nums){
            if(num==key){
                count++;
            }
        }
        return count;

    }

    //remoeve duplicates from array

    static void removeDuplicates(int nums[]){

        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            set.add(num);
        }
        System.out.println(set);
    }

    
    
}
