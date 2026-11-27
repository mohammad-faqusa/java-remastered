import java.util.ArrayList;
import java.util.List;

public interface Mappable {

    String JSON_PROPERTY = """
            "properties":{%s}""";

    String getLabel();
    Geometry getShape();
    String getMarker();

    default String toJSON() {
        return """
                "type": "%s", "label": "%s", "maker": "%s" """.formatted(getShape(), getLabel(), getMarker());
    }

    static void mapIt(Mappable mappable) {
        System.out.println(JSON_PROPERTY.formatted(mappable.toJSON()));
    }
}

enum Geometry {
    LINE, POINT, POLYGON ;
}

enum Color {
    BLACK, RED, WHITE, GREEN
}

enum PointMaker {
    CIRCLE, PUSH_PIN, STAR, SQUARE, TRIANGLE
}

enum LineMarker {
    DASHED, DOTTED, SOLID
}

enum UsageType {
    ENTERTAINMENT, GOVERNMENT, RESIDENTAL, SPORTS
}

public class Main {

    public static void main() {

        List<Mappable> mappables = new ArrayList<>();
        mappables.add(new Building("hebron centre" , UsageType.GOVERNMENT)) ;
        mappables.add(new Building("dura centre" , UsageType.ENTERTAINMENT)) ;
        mappables.add(new Building("yafa centre" , UsageType.GOVERNMENT)) ;

        for (var m : mappables ) {
            Mappable.mapIt(m);
        }
    }
}