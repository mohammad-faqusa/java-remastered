import java.util.ArrayList;
import java.util.List;

public class Layer<T extends Mappable> {

    private List<T> elements;

    public Layer(T[] layerElements) {
        this.elements = new ArrayList<>(List.of(layerElements));

    }

    public void addElements(T... elements) {
        this.elements.addAll(List.of(elements));
    }

    public void addElement(T element) {
        elements.add(element);
    }

    public void renderElements() {
        for (T element : elements) {
            element.render();
        }
    }
}
