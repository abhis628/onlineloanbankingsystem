public class BankOfficer {

    public  void approveLoan(double emi) throws LoanRejecteException{
        if(emi>50000){
            throw new LoanRejecteException("Loan Rejected! EMI too high");
        }else {
            System.out.println("Loan Approved");
        }
    }
}
