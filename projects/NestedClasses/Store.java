import java.util.ArrayList;
import java.util.List;

public class Store {

    public static void main(String[] args) {


        Meal regularMeal = new Meal();
        Meal usRegular = new Meal(0.6);
        regularMeal.addToppings("tomato", "cheese", "mozarella");
        usRegular.addToppings("tomato", "cheese", "mozarella");
        System.out.println(regularMeal);
        System.out.println(usRegular);



    }

}
