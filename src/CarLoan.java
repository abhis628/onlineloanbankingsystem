 class CarLoan extends Loan{

    public CarLoan(double amount,double rate,int years){
        super(amount, rate, years);
    }

    public double calculateEMI(){
        double r=rate/(12*100);
        int n=years*12;

        return (amount*r*Math.pow(1+r,n))/
                (Math.pow(1+r,n)-1);
    }

}
