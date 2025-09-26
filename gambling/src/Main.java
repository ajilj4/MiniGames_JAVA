
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        int balance = 100;
        int bet ;
        String[] sysmbols = {"👾","😻","😻","🐱","🐮"};
        System.out.println("     welcome");
        System.out.println(" 👾 😻 😻 🐱 🐮 ");
        System.out.println("Your balance : "+balance);
        Scanner scanner = new Scanner(System.in);
        boolean isSpin = true;
        boolean isInsuffeciect = false ;
        Random random = new Random();
        while (isSpin){
            System.out.print("betting amount : ");
            bet = scanner.nextInt();
            if(bet > balance){
                System.out.println("Insufficient Balance");
                isInsuffeciect = true;
            }else if(bet <= 0){
                System.out.println("Bet should be greater than 0");

            }else {

                balance-=bet;
                System.out.println("Spining ... ");
                for(int i= 0; i < 5;i++){
                    System.out.print(sysmbols[random.nextInt(4)]);
                }
//                System.out.println(sysmbols[random.nextInt(4)] + "" +sysmbols[random.nextInt(4)] + "" +sysmbols[random.nextInt(4)] + "" +sysmbols[random.nextInt(4)] + "" +sysmbols[random.nextInt(4)] + ""  );
                System.out.println("Your Current Balance : "+ balance);


            }
        }




    }
}
