public class StringOptions {

    public static void main(String[] args) {


        String helloWorld = "Hello World";

        StringBuilder helloBuilder = new StringBuilder("Hello World");

        printInformation(helloBuilder);
        printInformation(helloWorld);

        helloBuilder.append("\nthis is string builder ! ");

        System.out.println(helloBuilder);

        // builder is mutable while

        StringBuilder emptyString = new StringBuilder();
        StringBuilder emptyString32 = new StringBuilder(32);

        printInformation(emptyString);
        printInformation(emptyString32);

        StringBuilder builderPlue = new StringBuilder("Hello World");
        builderPlue.append(" hello");
        builderPlue.deleteCharAt(16).insert(16, 'g');
        System.out.println(builderPlue);
        builderPlue.setLength(8);
        System.out.println(builderPlue);

    }

    public static void printInformation(String string) {

        System.out.println("String = " + string);
        System.out.println("length = " + string.length());
    }

    public static void printInformation(StringBuilder string) {

        System.out.println("StringBuilder = " + string);
        System.out.println("length = " + string.length());
        System.out.println("capacity " + string.capacity());
    }
}
