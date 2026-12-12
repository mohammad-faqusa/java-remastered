public class BaseClass {

    public final void recommendMethod() {
        System.out.println("[BaseClass.recommendedMethod]: Best way to do it ");
        optionalMethod();
        mandatoryMethod();

    }

    protected void optionalMethod() {

        System.out.println("[BaseClass.optionalMathod]: Customize optional method");
    }

    private void mandatoryMethod() {
        System.out.println("[BaseClass.mandatoryMethod]: Non-NEGOTIABLE");
    }

    public static final void recommendedStatic() {

        System.out.println("[BaseClass.recommendedStatic] BEST way to do it:");
        optionalStatic();
        mandatoryStatic();
    }

    public static void mandatoryStatic() {
        System.out.println("[BaseClass.mandatoryStatic] mandotory static ");

    }

    public static void optionalStatic() {
        System.out.println("[BaseClass.optionalStatic] Optional");
    }
}
