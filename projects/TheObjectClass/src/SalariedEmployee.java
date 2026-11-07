public class SalariedEmployee extends Employee {

    private double annualSalary;
    private boolean isRetired;

    public SalariedEmployee(String name, String birthDate, long employeeId, String hireDate) {
        super(name, birthDate, employeeId, hireDate);
    }


    @Override
    public void terminate(String endDate) {
        super.terminate(endDate);
        System.out.println("the employee will retire at " + endDate);
    }

    public void retire() {
        terminate("20/11/2026");
    }
}
