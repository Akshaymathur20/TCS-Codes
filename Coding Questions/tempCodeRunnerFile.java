import java.util.HashSet;
import java.util.Scanner;
public class TCSNQT2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n= sc.nextInt(); //number of transaction

        HashSet<String> set = new HashSet<>();

        int prevTime = -1; //no privous transaction yet;

        for(int i=0;i<n;i++){
            // System.out.println("Enter Sender");
            String sender = sc.next();
            // System.out.println("Enter revicver");
            String receiver = sc.next();

            // System.out.println("ENter time");
            int time = sc.nextInt();
            // System.out.println("Enter amount");
            int amount = sc.nextInt();


            //Rule 1--> Duplicate check

            String key = sender + "-" + receiver;
            if(set.contains(key)){
                System.out.println("Error: Duplicate Transaction");
                return;
            }
            set.add(key);


            //Rule 2: Fruad check;

            if(prevTime!=-1 && (time-prevTime)>60){
                System.out.println("Fraud Detected");
                return;
            }
            time= prevTime;
        }
        System.out.println("All Transactioon Valid");
    }
    
}
