public class Main {

//    static void main(String[] args) {
//
//        printInformation("Hello World");
//        printInformation("");
//    }

    public static void printInformation(String string) {

        int length = string.length();
        System.out.printf("Length = %d %n", length);

        if(string.isEmpty()) {
            System.out.println("String is empty");
            return;
        }

        if(string.isBlank()) {
            System.out.println("has blank");
            return ;
        }
        System.out.printf("First char = %c %n", string.charAt(0));

        System.out.printf("Last char = %c %n", string.charAt(length - 1));

        System.out.printf("index of l  = %d %n" , string.indexOf('l'));
        System.out.printf("lastIndexOf of l  = %d  %n" , string.lastIndexOf('l'));
        System.out.printf("lastIndexOf of l  = %d   %n" , string.lastIndexOf('l', 8));


        String helloWorldLower = string.toLowerCase();

        if(helloWorldLower.endsWith("world")) {
            System.out.println("the " + helloWorldLower + "ends with world" );
        }
    }
}
