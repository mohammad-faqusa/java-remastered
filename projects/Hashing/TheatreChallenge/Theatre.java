import java.util.Comparator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class Theatre {

    private String name;
    private int seatsInEachRow;

    public NavigableSet<Seat> seats = new TreeSet<>(Comparator.comparing(Seat::getRow).thenComparing(Seat::getStatus).thenComparing(Seat::getNumber));

    public Theatre(String name, int nRows , int totalSeats) {
        if(nRows > 26 || nRows < 0) {
            nRows = 26;
        }
        seatsInEachRow = (int) Math.ceil(totalSeats * 1.0 / nRows);
        this.name = name;
        initializeSeats(totalSeats);

    }
    private void initializeSeats(int totalSeats) {

            for (int i = 0; i < totalSeats; i++) {

                char row = (char) ('a' + i / seatsInEachRow);
                int number = i % seatsInEachRow + 1;

                seats.add(new Seat(row, number, Seat.Status.EMPTY));
            }
        }



    public void printSeats() {

        NavigableSet<Seat> printedSeats = new TreeSet<>(Comparator.comparing(Seat::getRow).thenComparing(Seat::getNumber));
        printedSeats.addAll(seats);

        char currentRow = 'a';
        for (Seat seat : printedSeats) {
            if(currentRow != seat.getRow()) {
                currentRow = seat.getRow();
                System.out.println();
            }
            System.out.print(seat + " ");
        }
    }

    public boolean reserve(char row) {

        Seat consideredSeat = new Seat(row, 1, Seat.Status.EMPTY);
        Seat availabeSeat = seats.ceiling(consideredSeat);

        if(availabeSeat.getRow() != row || availabeSeat.getStatus() == Seat.Status.RESERVED) return false;

        seats.remove(availabeSeat);
        availabeSeat.setStatus(Seat.Status.RESERVED);
        seats.add(availabeSeat);
        System.out.println();
        System.out.println("this is available seat : " + availabeSeat);

        return true;
    }
}
