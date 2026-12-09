import java.util.HashSet;
import java.util.Set;

public class MainTaskChallenge {

    public static void main(String[] args) {




        Set<Task> bob = Task.getTasks("bob");
        Set<Task> ann = Task.getTasks("ann");
        Set<Task> all = Task.getTasks("all");



    }

    private static Set<Task> getUnion(Set<Task>... sets) {
        Set<Task> union = new HashSet<>();
        for (Set<Task> set : sets) {
            union.addAll(set);
        }
        return union;
    }

    private static Set<Task> getIntersect(Set<Task> a, Set<Task> b) {
        Set<Task> result = new HashSet<>(a);
        result.retainAll(b);
        return result;

    }


}
