import java.util.HashSet;
import java.util.Scanner;

class TCSNQT2{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n= sc.nextInt();

        HashSet<String> set = new HashSet<>();
        
        int prevTransaction = -1;

        for(int i=0;i<n;i++){
            String sender = sc.next();
            String receiver = sc.next();
            int time = sc.nextInt();
            int amount = sc.nextInt();



            //Rule 1--> Duplicate transaction check

            String key = sender + "-"+ receiver;

            if(set.contains(key)){
                System.out.println("Error: Duplicate Transaction");
                return;
            }
            set.add(key);


            //Rule 2--> Fraud Detecion Rule;
           
            if((prevTransaction != -1) && (time-prevTransaction)>60){
                System.out.println("Fraud Detected");
                return;
            }
            time= prevTransaction;

        }
        System.out.println("All transaction Valid");
    }
}