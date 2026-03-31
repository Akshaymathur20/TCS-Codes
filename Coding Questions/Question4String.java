import java.util.Scanner;

public class Question4String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string you want to reverse");
         String str = sc.nextLine();
         System.out.println("Reversed String " + reverseString(str));


    }

    static String reverseString(String str){

        String rev =" ";
        for(int i=str.length()-1;i>=0;i--){
            rev += str.charAt(i);
        }
        return rev;
    }
    static boolean palindromicString(String str){

         String rev =" ";

         for(int i=str.length()-1;i>=0;i--){
             rev += str.charAt(i);
         }
         return str.equals(rev);
    }
    static int countVowels(String str){

        int n= str.length();

        int count =0;
        for(int i=0;i<n;i++){
            char ch= str.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i'|| ch=='o' || ch=='u'){
                count++;
            }
        }
        return count;
    }
    
}
