public class Burger extends Item{

    private String type;

    private String extraTopping1;
    private String extraTopping2;
    private String extraTopping3;

    public Burger(String description, String size, double price, String type) {
        super(description, size, price);
        this.type = type;

    }

    public Burger(String type, double price) {
        this("regular burger", "MED", price, type);
    }

    public void setExtra(String type) {

        switch(type) {
            case "Meat" -> {
                this.extraTopping1 = "mozarella";
                this.extraTopping2 = "maioneze";
                this.extraTopping3 = "salt";
            }

            case "vegitable" -> {
                this.extraTopping3 = "soup";
                this.extraTopping2 = "tomato";
                this.extraTopping3 = "brokli";
            }

            default -> {
                this.extraTopping3 = extraTopping1 = extraTopping2 = null;
            }
        }
    }


}
