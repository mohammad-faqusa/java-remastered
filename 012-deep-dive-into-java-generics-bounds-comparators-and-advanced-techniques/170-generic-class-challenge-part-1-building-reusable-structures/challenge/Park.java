public class Park extends Point {


    private String name;

    public Park(String location, String name) {
        super(location);
        this.name = name;
    }

    @Override
    public void render() {
        System.out.println("rendering the park " + name);
        super.render();

    }
}
