import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        int count = 20;

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            students.add(new LPAStudent());
        }




        Collections.sort(students, new Student.CompareStudentsByName());


        printStudents(students);

        Collections.sort(students);

        printStudents(students);

        var query = new QueryList<>(students);

        var matches = query.getMatches("name" , "Mohammad").getMatches("course", "Python");

        printStudents(matches);


    }

    public static void printStudents(List<? extends Student> students) {
        if(students == null) return ;

        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }


}
