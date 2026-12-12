public class ChildClass extends BaseClass{


    @Override
    protected void optionalMethod() {
        System.out.println("[ChildClass.optionalMethod]:some extra stuff that happened from the child class");
        super.optionalMethod();
    }

//    @Override
//    public void recommendMethod() {
//        System.out.println("[ChildClass.recommendMethod]: I'll do things my way");
//        optionalMethod();
//    }

    public void mandatoryMethod() {
        System.out.println("[ChildClass.mandatoryMethod]: My own important stuff");
    }


}
