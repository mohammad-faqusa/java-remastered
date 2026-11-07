public class HourlyEmployee extends Employee{

    private double hourlyPayRate;

    public HourlyEmployee(String name, String birthDate, long employeeId, String hireDate) {
        super(name, birthDate, employeeId, hireDate);
    }


    public void getDoublePay() {
        this.hourlyPayRate *= 2;
    }

    @Override
    public void terminate(String endDate) {
        super.terminate(endDate);

    }
}
