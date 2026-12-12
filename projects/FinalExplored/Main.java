public class Main {

    public static void main(String[] args) {

        BaseClass parent = new BaseClass();
        ChildClass child = new ChildClass();
        BaseClass childReferredToAsBase = new ChildClass();

        parent.recommendMethod();
        System.out.println("-------------------------------");
        childReferredToAsBase.recommendMethod();
        System.out.println("-------------------------------");
        child.recommendMethod();
        System.out.println("-------------------------------");


        parent.recommendedStatic();
        System.out.println("-------------------------------");
        childReferredToAsBase.recommendedStatic();
        System.out.println("-------------------------------");
        child.recommendedStatic();
        System.out.println("-------------------------------");

        BaseClass.recommendedStatic();
        System.out.println("-------------------------------");
        ChildClass.recommendedStatic();
        System.out.println("-------------------------------");
        ChildClass.recommendedStatic();
        System.out.println("-------------------------------");

        String xArgument = "This is all I've got to say about section";
        StringBuilder zArgument = new StringBuilder("Only sayign this : section");

        doXYZ(xArgument, 16, zArgument);
        System.out.println("after the method x : " + xArgument); // nothign changed
        System.out.println("after the method z :  " + zArgument);

        // what if with mutable object ?



        StringBuilder tracker = new StringBuilder("step 1 is abc");
//        Logger.logConsole(tracker);
        Logger.logConsole(tracker.toString());
        tracker.append(", Step 2 is xyz");
        Logger.logConsole(tracker);

    }

    private static void doXYZ(final String x, int y, final StringBuilder z) {
        final String c = x + y;
        System.out.println("c = " + c);
        //        c =x ; // error
        //x = c // error
        z.append("z section");
//        z = new StringBuilder(); // error , because it is final

    }
}
