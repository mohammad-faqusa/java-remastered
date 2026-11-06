public class Main {

    public static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            LPAStudent s = new LPAStudent("345345" + i ,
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

        Student pojoStudent = new Student("123123", "mohammad" , "birth" , "java master class");
        LPAStudent recordStudent = new LPAStudent("234234", "Bill", "305", "java master class");

        System.out.println(pojoStudent);
        System.out.println(recordStudent);

        pojoStudent.setClassList(pojoStudent.getClassList() + "java ocp 829");
//        recordStudent.setClassList(pojoStudent.getClassList() + "java ocp 829"); does not compile

        System.out.println(pojoStudent.getName());
        System.out.println(recordStudent.name());
    }
}
