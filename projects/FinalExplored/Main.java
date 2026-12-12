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

    }
}
