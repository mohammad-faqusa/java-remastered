public class Main {

    public static void main(String[] args) {

        var nationalUSparks = new Park[] {
                new Park("123143,12313", "zion national park" ),
                new Park("123143,12313", "yossimittik" ),
                new Park("123143,12313", "grand" ),
        };

        Layer<Park> parkLayer = new Layer<>(nationalUSparks);
        parkLayer.renderElements();


        var rivers = new River[] {
                new River("jordan rever" , "123123,1232", "23123,234234", "3242,23234"),
                new River("nail rever" , "123123,1232", "23123,234234", "3242,23234"),
                new River("china rever" , "123123,1232", "23123,234234", "3242,23234")
        };

        Layer<River> riverLayer = new Layer<>(rivers);

        riverLayer.renderElements();

    }
}
