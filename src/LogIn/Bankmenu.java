package LogIn;
import AccountCreate.AccountCreation;
import Main.Main;

import java.util.Scanner;
public class Bankmenu {
    static Scanner sc = new Scanner(System.in);
    public static void bankmenu(AccountCreation account){
        while (true) {
            System.out.println("1.deposite");
            System.out.println("2.Withdraw");
            System.out.println("3.checkbalance");
            System.out.println("4.Log out");

            System.out.println("Enter the choice: ");
            int a = sc.nextInt();
//            if(a==4){
//                return;
//            }

            switch (a) {
                case 1:
                    System.out.println("Enter the amount: ");
                    Double amount = sc.nextDouble();
                    account.deposite( amount);
                    break;


                case 2:
                    System.out.println("Enter the amount:");
                    Double amt = sc.nextDouble();
                    account.withdraw( amt);
                    break;

                case 3:
                    System.out.println("===================================");
                    System.out.println("Current balance : " + account.getbalance() );
                    System.out.println("====================================");

                    break;

                case 4:
                    System.out.println("Log out");
                    Main.main();
                    return;

                default:
                    System.out.println("Invalid option");
                    break;
            }
        }


    }
}
