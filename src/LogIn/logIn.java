package LogIn;

import AccountCreate.AccountCreation;

import java.util.Scanner;

import static AccountCreate.AccountCreation.acc_list;
import static LogIn.Bankmenu.bankmenu;

public class logIn {
    static Scanner sc = new Scanner(System.in);

    public static void login() {
        System.out.println("Enter the Account number:");
        int accno = sc.nextInt();
        sc.nextLine();

        boolean found = false;
        for (AccountCreation acc : acc_list) {
            if (acc.getAccNo() == accno) {
                found = true;

                System.out.printf("Enter the username: ");
                String user = sc.nextLine();

                if (!acc.getusername().equalsIgnoreCase(user)) {
                    System.out.println("Incorrect username");
                    break;
                }

                System.out.printf("Enter the password: ");
                String pass = sc.nextLine();

                if (!acc.getPassword().equalsIgnoreCase(pass)) {
                    System.out.println("Incorrect password");
                    break;
                }
                System.out.println("Login successfully!!");
                bankmenu(acc);
                return;
            }
        }
            if(!found){
                System.out.println("Account not found");
                return;
            }
    }
}

