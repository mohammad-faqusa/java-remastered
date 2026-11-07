public class Main {

    public static void main(String[] args) {

        Employee mohammad = new Employee("mohammad", "30/5/2002", 123123, "20/11/2026");

        System.out.println(mohammad);
        System.out.println("age = " + mohammad.getAge());
        System.out.println("pay = " + mohammad.collectPay());

        Employee joe = new SalariedEmployee("joe", "2002", "2026", 12000);
        System.out.println(joe);
        System.out.println("joe pay check " + joe.collectPay());

        HourlyEmployee mary = new HourlyEmployee("mary", "2002", "2026", 15);
        System.out.println(mary);
        System.out.println(mary.getAge());

        String textBlock = """
                
                
                hello , I am mohammad faqusa
                from palestine 
                learning programming 
                """;

        System.out.println(textBlock);

        int age = 35;
        System.out.printf("you age is %d\n", age);

        String formattedString = String.format("your age is %d", age);

        System.out.println(formattedString);

        formattedString = "your age is %d".formatted(age);



    }
}