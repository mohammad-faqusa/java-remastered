public class MainTheatreChallenge {

    public static void main(String[] args) {

        Theatre theatre = new Theatre("marvels", 15, 100);

        System.out.println(theatre);
        theatre.printSeats();
        System.out.println();
        System.out.println();

        theatre.reserve('a');
        theatre.reserve('a');
        theatre.reserve('a');
        theatre.reserve('a');
        theatre.reserve('a');
        theatre.reserve('a');
        theatre.reserve('a');
        theatre.reserve('a');
        theatre.reserve('a');
        System.out.println();
        theatre.printSeats();
//        System.out.println(theatre.seats.subSet(seatA, true, lastseatA, true));
    }
}
