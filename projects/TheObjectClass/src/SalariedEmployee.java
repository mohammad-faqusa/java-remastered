public class SalariedEmployee extends Employee {

    private double annualSalary;
    private boolean isRetired;

    public SalariedEmployee(String name, String birthDate, String hireDate, double annualSalary) {
        super(name, birthDate, hireDate);
        this.annualSalary = annualSalary;
    }

    @Override
    public double collectPay() {
        double paycheck = annualSalary / 26;
        double adjustedPay = isRetired ? 0.7 * paycheck : paycheck;
        return adjustedPay;
    }

    public void retire() {

        terminate("20/11/2026");
        isRetired = true;
    }
}
