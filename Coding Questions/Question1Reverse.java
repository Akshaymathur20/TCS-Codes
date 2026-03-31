import java.util.Scanner;

class Question1Reverse{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num= sc.nextInt();

        System.out.println("Reversed Number: " + reverse(num));
        System.out.println("Armstring number : " + armstrong(num));
        System.out.println("Prime number : "+primeNubmer(num));
        System.out.println("Factorial of number: "+ factorial(num));
        
    }


    static int reverse(int num){

        int rev =0;

        while(num!=0){
             int digit = num%10;
             rev += rev*10 +digit;
             num= num/10;
        }
        return rev;
        
    }
    static boolean isPalindrome(int num){

        int original  = num;
        int rev =0;
        while(num!=0){
            int digit = num%10;
            rev = rev *10 +digit;
            num /=10;
        }
        return rev==original;
        
    }
    static boolean armstrong(int num){

        int original = num;
        int sum =0;
        while(num!=0){
             int digit = num%10;
             sum += digit *digit*digit;
             num= num/10;
        }
      
        return sum==original;
    }


    static boolean primeNubmer(int num){
        if(num<=1){
            return false;
        }
        for(int i=2 ;i<=Math.sqrt(num);i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }

    static int factorial(int num){
        int fact =1;

        for(int i=1;i<=num;i++){
            fact *=i;
        }
        return fact;
    }

    static void fibonacci(int n){
        int a =0;
        int b = 1;

        for(int i=0;i<n;i++){
            System.out.println(a+ " ");;
            int c = a+b;
            a=b;
            b=c;
        }
    }

    static int countDigit(int num){
        int count =0;

        while(num!=0){
            count++;
            num/=10;
        }
        return count;
    }

    static int sumDigit(int num){
        int sum =0;
        while(num!=0){
            sum += num%10;
            num /=10;
        }
        return sum;
    }
}