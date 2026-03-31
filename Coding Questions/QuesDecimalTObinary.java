import java.util.Scanner;

public class QuesDecimalTObinary {
    

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");

        int n= sc.nextInt();


    }

    static String decimalToBinary(int n){

         String binary= " ";

         while(n>0){
             binary = (n%2)+binary;
             n/=2;
         } 
         return binary;
    }
    static int binaryToDecimal(String binary){

         int decimal =0;

       for(int i=0;i<binary.length();i++){
          decimal = decimal* 2 +(binary.charAt(i)-'0');
       }
       return decimal;
    }
}
