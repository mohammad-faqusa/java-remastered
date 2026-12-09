public class Seat {

    private char row;
    private int number;
    private Status status;


    public Seat(char row, int number, Status status) {
        this.row = row;
        this.number = number;
        this.status = status;
    }

    public char getRow() {
        return row;
    }

    public int getNumber() {
        return number;
    }

    public Status getStatus() {
        return status;
    }


    public void setStatus(Status status) {
        this.status = status;
    }

    enum Status {EMPTY, RESERVED;



    }

    @Override
    public String toString() {
        return "Seat{" +
                "row=" + row +
                ", number=" + number +
                ", status=" + status +
                '}';
    }
}
