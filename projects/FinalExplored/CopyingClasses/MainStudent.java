import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainStudent {


    public static void main(String[] args) {

        StringBuilder mohammadNotes = new StringBuilder("Excellent performance, active participation.");
        StringBuilder ahmadNotes = new StringBuilder("Needs improvement in problem-solving skills.");



        Student mohammad = new Student("Mohammad", mohammadNotes);
        Student ahmad = new Student("Ahmad", ahmadNotes);


        List<Student> students = new ArrayList<>(List.of(mohammad, ahmad));
        List<Student> studentsFristCopy = new ArrayList<>(students);
        List<Student> studentsSecondCopy = List.copyOf(students);
        List<Student> studentThirdCopy = Collections.unmodifiableList(students);

//        studentsSecondCopy.set(0, ahmad);
//        studentThirdCopy.set(0, ahmad);

        mohammadNotes.append("mohamamd was my first student.");

        students.forEach(System.out::println);
        System.out.println("-------------------------------------------------------");
        studentsFristCopy.forEach(System.out::println);
        System.out.println("-------------------------------------------------------");
        studentsSecondCopy.forEach(System.out::println);
        System.out.println("-------------------------------------------------------");





    }
}
