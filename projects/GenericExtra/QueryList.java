import java.util.ArrayList;
import java.util.List;

public class QueryList <T extends Student & QueryItem & Comparable<Student>> extends ArrayList<T> {

    public QueryList() {

    }

    public QueryList(List<T> list) {
        super(list);
    }

    public QueryList<T> getMatches(String fName, String value) {
        QueryList<T> matches = new QueryList<>();
        for (T t : this) {
            if(t.findMatches(fName, value)) {
                matches.add(t);
            }
        }
        return matches;
    }
}
