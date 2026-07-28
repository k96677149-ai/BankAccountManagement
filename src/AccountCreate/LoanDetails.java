package AccountCreate;
import java.util.Scanner;
public class LoanDetails {
    static Scanner sc = new Scanner(System.in);

    public static void loan(){
        System.out.println("1.Education Loan");
        System.out.println("2.Home Loan");
        System.out.println("3.Agriculture Loan");
        System.out.println("4.Business Loan");
        System.out.println("5.Exit");

        System.out.println("Enter your choice : ");
        int b = sc.nextInt();

        switch(b){
            case 1:
                System.out.println("Enter your age : ");
                int age = sc.nextInt();


                if(age>=16 && age<=35) {
                    System.out.println("Enter your parent Income : ");
                    int income = sc.nextInt();
                    sc.nextLine();
                    if(income<=100000){
                        System.out.println("Do you have Admission letter?yes/No: ");
                        String letter = sc.nextLine();

                        if(letter.equalsIgnoreCase("yes")){
                            System.out.println("Do you have Bonofide?yes/No : ");
                            String bo = sc.nextLine();
                            if(bo.equalsIgnoreCase("yes")){
                                System.out.println("Do you have Aadhar Card?yes/No :");
                                String acard = sc.nextLine();
                                if(acard.equalsIgnoreCase("yes")){
                                    System.out.println("Loan Applied Successfull!!");
                                }else{
                                    System.out.println("Your not eligible for loan");
                                }

                            }
                        }else{
                            System.out.println("Must need Admission letter");
                        }


                    }else {
                        System.out.println("Income must be less than 100000");
                    }
                }else{
                    System.out.println("Age must be 17 to 35");
                }
                break;

            case 2:
                System.out.println("Enter your age: ");
                int age1 = sc.nextInt();
                if(age1>=21 && age1<=70){
                    System.out.println("Enter your income :");
                    Double income1 = sc.nextDouble();
                    if(income1<100000){
                        System.out.println("Enter your credit score :");
                        int credit = sc.nextInt();
                        if(credit>=700){
                            System.out.println("Loan Applied successfully!!");

                        }else{
                            System.out.println("your score must be 700++");
                        }

                    }else{
                        System.out.println("income less than 100000");
                    }

                }else{
                    System.out.println("must age between 21 to 70");
                }
                break;

            case 3:
                System.out.println("Enter your age :");
                int age2 = sc.nextInt();
                sc.nextLine();
                if(age2>17 && age2<=70){
                    System.out.println("Are you Indian citizen?yes/No :");
                    String Ic = sc.nextLine();
                    if(Ic.equalsIgnoreCase("yes")){
                        System.out.println("Do you have own property?yes/No :");
                        String p = sc.nextLine();
                        if(p.equalsIgnoreCase("yes")){
                            System.out.println("Loan Applied successfully!!");
                        }
                        else{
                            System.out.println("Must have own property");
                        }

                    }else{
                        System.out.println("Must be resident Indian citizen");
                    }

                }else{
                    System.out.println("Must be age between 18 to 70");

                }
                break;

            case 4:
                System.out.println("Enter your age :");
                int age3 = sc.nextInt();
                sc.nextLine();
                if(age3>17 && age3<=70){
                    System.out.println("Are you Indian citizen?yes/No :");
                    String Ic1 = sc.nextLine();
                    if(Ic1.equalsIgnoreCase("yes")){
                        System.out.println("Do you have own property?yes/No :");
                        String p = sc.nextLine();
                        if(p.equalsIgnoreCase("yes")){
                            System.out.println("Loan Applied successfully!!");
                        }
                        else{
                            System.out.println("Must have own property");
                        }

                    }else{
                        System.out.println("Must be resident Indian citizen");
                    }

                }else{
                    System.out.println("Must be age between 18 to 70");

                }
                break;

            case 5:
                System.out.println("Exit");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid input");
                break;



        }
    }

}
