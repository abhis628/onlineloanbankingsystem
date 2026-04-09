public abstract class Loan {

    protected double amount;
    protected double rate;
    protected int years;

    public  Loan(double amount,double rate,int years){
        this.amount=amount;
        this.rate=rate;
        this.years=years;
    }


    public double calculateEMI() {
        double r=rate/(12*100);
        int n=years*12;

        return (amount*r*Math.pow(1+r,n))/
                (Math.pow(1+r,n)-1);
    }
}
