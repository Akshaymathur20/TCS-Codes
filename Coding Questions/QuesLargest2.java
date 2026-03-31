import java.util.Arrays;
import java.util.Scanner;

class QuesLargest2{
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements you want in an array");
        int n = sc.nextInt();

        int nums[]= new int[n];

        for(int i=0;i<n;i++){
            nums[i]= sc.nextInt();
        }

        System.out.println("Our array:" + Arrays.toString(nums));

        System.out.println("Largest Number:  " +LargestNumber(nums));
        System.out.println("Second Largest Number: "+ secondLargestNumber(nums));

        System.out.println("Smallest Number:  " +smallesNumber(nums));
        System.out.println("Second Smallest Number: "+ secondSmallesNumber(nums));
        
    }

    static int LargestNumber(int nums[]){
        int n= nums.length;

        int maxx =nums[0];

        for(int i=1;i<n;i++){
            if(maxx<nums[i]){
                maxx=nums[i];
            }

        }
        return maxx;

    }
    static int secondLargestNumber(int nums[]){
        int n= nums.length;

        int largest =Integer.MIN_VALUE;
        int secondLargest= Integer.MIN_VALUE;

        for(int num:nums){
            if(num>largest){
                secondLargest=largest;
                largest=num;
            }else if(num>secondLargest && num!=largest){
                secondLargest=num;
            }
        }
        return secondLargest;
    }
    static int smallesNumber(int nums[]){
        int minn = nums[0];

        for(int i=1;i<nums.length;i++){
            if(minn>nums[i]){
                minn= nums[i];
            }
        }
        return minn;
    }
    static int secondSmallesNumber(int nums[]){
      
        int n= nums.length;

        int smallest = Integer.MAX_VALUE;
        int secondSmallest=Integer.MAX_VALUE;

        for(int num:nums){
            if(num<smallest){
                secondSmallest= smallest;
                smallest= num;
            }else if(num<secondSmallest && num!=smallest){
                secondSmallest=num;
            }
        }
        return secondSmallest;
    }
}