package Main;
import java.util.Scanner;

import static AccountCreate.AccountCreation.Register;
import static AccountCreate.LoanDetails.loan;
import static LogIn.logIn.login;
//import static AccountCreate.AccountCreation.LoanDetails.*;


public class Main {
    public static void main() {
        MainTest m1=new MainTest();
        m1.main();
    }

}
class MainTest {
    public static void main() {
        Scanner sc = new Scanner(System.in);


        while (true) {
            System.out.println("1.Create Account");
            System.out.println("2.Login");
            System.out.println("3.Loan");
            System.out.println("4.Exit");

            System.out.println("Enter the choice:");
            int choice = sc.nextInt();

//            if(choice==3){
//                return;
//            }

            switch (choice) {

                case 1:
                    Register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    loan();
                    break;


                case 4:
                    System.out.println("Exit");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid input");


            }
        }
    }
}

