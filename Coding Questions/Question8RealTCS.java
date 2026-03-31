import java.util.Scanner;
class Question8RealTCS{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt();
        int w = sc.nextInt();


       if(w%2!=0 || w<2*v ||w>v*4){
        System.out.println(-1);
        return;
       }

       int fourWheelers = (w-2*v)/2;
       int twoWheelers= v-fourWheelers;

       System.out.println(twoWheelers + " "+ fourWheelers  );

    }
    }