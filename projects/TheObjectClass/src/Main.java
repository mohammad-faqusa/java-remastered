public class Main {

    public static void main(String[] args) {

        Employee mohammad = new Employee("mohammad", "30/5/2002", 123123, "20/11/2026");

        System.out.println(mohammad);
        System.out.println("age = " + mohammad.getAge());
        System.out.println("pay = " + mohammad.collectPay());

        Employee joe = new Employee("joe", "2002", "2026");
        System.out.println(joe);

    }
}