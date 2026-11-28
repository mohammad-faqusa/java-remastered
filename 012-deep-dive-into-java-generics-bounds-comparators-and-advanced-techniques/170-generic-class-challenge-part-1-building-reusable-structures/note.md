## 170 Generic Class Challenge (Part 1): Building Reusable Structures

### challenge

- google map challenge

### steps

- mappable interface that has one abstract method : render
- create two classes
    - point, and line
    - that implement the mappable interface
- create two specific classes taht extend each of these, for a mappable item of interest
    - Park extends point
    - River extends line
- create a generic class called : layer
    - only allow mappable elements
    - has single private field, a list of elements
    - redner layer, to render all layers

```java

public interface Mappable {
    void render();
}

public Point implements

Mappable {

    @Override
    public void render () {
        System.out.println("the Point is rendered");
    }
}

public Line implements

Mappable {

    @Override
    public void render () {
        System.out.println("the line is rendered");
    }
}

public Park extends Point {
    
    
}

public River extends Line {
    
}

public class Layer<T extends Mappable> {
    
    List<T> elements = new ArrayList<>(); 
    
    public void addElement(T element) {
        elements.add(element); 
    }
    
    public void renderElements(List<T> elements){
        for (T element : elements) {
            element.render(); 
        }
    }
}

public class Main {
    
    public static void main(String[] args) {
        
        Line rever = new Rever(); 
        Point park = new Park(); 
        
        
        Layer<Mappable> layer = new Layer();

        layer.addElement(rever);
        layer.addElement(Park);

        layer.renderElements();

    }
}
```