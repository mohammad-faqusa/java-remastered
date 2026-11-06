public class Main {

    static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            Student s = new Student("345345" + i ,
                    switch(i) {
                        case 0 -> "mohammad";
                        case 1 -> "ahmad";
                        case 2 -> "ali";
                        case 3 -> "ehsan";
                        case 4 -> "loay";
                        default -> "anonymous";
                    },
                    "05/11/1985",
                    "Java MasterClass");

            System.out.println(s);
        }
    }
}
