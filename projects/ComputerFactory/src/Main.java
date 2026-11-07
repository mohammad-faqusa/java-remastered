public class Main {

    public static void main (String[] args) {


        ComputerCase theCase = new ComputerCase("234234", "dell", "234");
        Monitor monitor = new Monitor("asus", "assus" , 5, 200);
        Motherboard mother = new Motherboard("acer", "acer");

        PersonalComputer thePC = new PersonalComputer("2002", "acer", theCase, monitor, mother);

//        thePC.getMonitor().drawPixelAt(10, 0 , "red");
//        thePC.getMotherboard().loadProgram("Windows 11");
//        thePC.getComputerCase().pressPowerButtion();

        thePC.powerUp();





    }
}


