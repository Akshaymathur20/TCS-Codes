import java.util.Scanner;


class TCSNQT{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        // int number = sc.nextInt();


        int n= sc.nextInt();


        if(n<=0){
            System.out.println("Invalid Input");
        }else if(n==1){
            System.out.println(" Rs 2000");
        }else if(n==2 || n==3){
            System.out.println("Rs 5000");
        }else if(n==4 || n==5 ||n==6){
            System.out.println("Rs 9000");
        }else if(n>6){
            System.out.println("Rs 15000");
        }else{
            System.out.println("Invalid Input");
        }
        
    }

    
}