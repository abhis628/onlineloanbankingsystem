import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Customer Name:");
        String name=sc.nextLine();

        Customer c=new Customer(name);

        System.out.println("1 Home Loan");
        System.out.println("2 Car Loan");
        int choice=sc.nextInt();

        System.out.println("Enter Amount:");
        double amount=sc.nextDouble();

        System.out.println("Enter Interest Rate:");
        double rate=sc.nextDouble();

        System.out.println("Enter Years:");
        int years=sc.nextInt();

        Loan loan=null;

        if (choice==1){
            loan=new HomeLoan(amount,rate,years);
        } else if (choice==2) {
            loan=new CarLoan(amount,rate,years);

        }

        try{
            double emi=loan.calculateEMI();
            if (emi<=0){
                throw  new InvalidEMIException("Invalid EMI");
            }
            System.out.println("Customer: " + c.name);
            System.out.println("Monthly EMI: " + emi);

            BankOfficer officer=new BankOfficer();
            officer.approveLoan(emi);
        }catch (InvalidEMIException| LoanRejecteException e){
            System.out.println(e.getMessage());

        }

    }
}