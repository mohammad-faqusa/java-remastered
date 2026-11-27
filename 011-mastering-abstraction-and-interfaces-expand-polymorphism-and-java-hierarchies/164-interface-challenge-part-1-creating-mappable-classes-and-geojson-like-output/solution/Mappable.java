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


}
