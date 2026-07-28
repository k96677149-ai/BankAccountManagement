package AccountCreate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class AccountCreation {
    public static ArrayList<AccountCreation> acc_list = new ArrayList<>();

    private static int accNo;
    private static String username;
    private static String password;
    private int age;
    private static String type;
    private static double balance;

    public AccountCreation(int accNo, String username, String password, int age,Double amount1) {
        this.accNo = accNo;
        this.username = username;
        this.password = password;
        this.age = age;
//        this.type = type;
        this.balance = amount1;


        if (age < 18) {
            this.type = "Minor";
        } else {
            this.type = "Major";
        }
    }

    //------------getter------------

    public int getAccNo() {
        return accNo;
    }

    public String getusername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getage() {
        return age;
    }

    public String getType(){
        return type;
    }

    public double getbalance(){
        return balance;}




    public void deposite(double amount) {
      if(amount<=0){
        System.out.println("Invalid amount");
        return;
      }

    if (type.equalsIgnoreCase("minor") && amount>50000) {
//           balance += amount;
        System.out.println("Minor account can only deposite 50000 transaction amount");
        return;
    }
    balance += amount;
    System.out.println("Amount deposited successfully");
    printReceipt("Deposite",amount);

}

public void withdraw(Double amount) {
    if(amount<=0){
        System.out.println("Invalid amount");
        return;
    }
    if (type.equalsIgnoreCase("minor") && amount > 10000) {
        System.out.println("Minor account can only withdraw 10000");
        return;
    }
    if(amount<=balance) {
        balance -= amount;
        System.out.println("Amount withdrawed successfully");
        printReceipt("withdraw",amount);
    }else{
        System.out.println("Insufficent balance");
        return;
    }

}

    public Double checkbalance(){

    return balance;
}

    public static void printReceipt(String transactiontype,double amount){

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("***********Bank Recepit************");
        System.out.println("Date and Time : " + now.format(format));
        System.out.println("Transaction Type : " + transactiontype);
        System.out.println("Account Number : " + accNo);
        System.out.println("Username : " + username);
        System.out.println("Password : " + password);
        System.out.println("Account type : " + type);
        System.out.println("Amount : " + amount);
        System.out.println("Balance : " + balance);
        System.out.println("***********************************");
    }



    public static void Register(){
//        public static ArrayList<AccountCreation> acc_list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the account number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the username: ");
        String username = sc.nextLine();

        System.out.println("Enter the password: ");
        String password = sc.nextLine();

        System.out.println("Enter the age: ");
        int age = sc.nextInt();

        System.out.println("Enter the initial deposite amount:");
        Double amount1 = sc.nextDouble();

        AccountCreation account = new AccountCreation(accNo, username, password, age,amount1);

        acc_list.add(account);

//        acc_list.deposite(amount1);
        System.out.println("//--------------Account created--------------//");
        System.out.println("Account Number : " + accNo);
        System.out.println("Username : " + username);
        System.out.println("Pasword : " + password);
        System.out.println("Age : " + age);
        System.out.println("Account type: " + account.getType());
        System.out.println("Initial deposited amount:" + account.getbalance());
        System.out.println();
    }

}



