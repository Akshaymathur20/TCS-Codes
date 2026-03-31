import java.util.Scanner;

public class Questions6TCSNQT {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Find the gcd and  of a number;
        int a = sc.nextInt();
        int b= sc.nextInt();
        System.out.println("GCD of two numbers "+ " a"+ ", b  are : "+ gcd(a, b));

        System.out.println("LCM of two numbers "+ " a"+ ", b  are : "+ LCM(a, b));

    }

    // 1--> find the GCD of the number:
    static int gcd(int a,int b){
        while(b!=0){
            int temp = b;
            b = a%b;
            a=temp;
        }
        return a;
    }

    //2--> LCM of two nubmer
    static int LCM(int a,int b){
        int gcd = gcd(a, b);
        return (a*b)/gcd;
    }

    //3-->Check leap year;

    static boolean isLeapYear(int year){

        if(year %400==0){
            return true;
        }
        if(year %100 ==0){
            return false;
        }
        return year %4==0;
    }

    
    //sum of first n natural numbers;

    static int numNatural(int n){
        return n*(n+1)/2;
    }

    //swap two numbers

    static void swap(int a,int b){
        int temp = a;
        a = b;
        b = temp;

        System.out.println("a="+a+ "b="+b);
    }

    static boolean isPerfect(int n){

        int sum=0;

        for(int i=1;i<=n/2;i++){
            if(n%i==0){
                sum+=i;
            }
        }
        return sum==n;
    }
    
}
