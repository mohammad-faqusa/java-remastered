import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ContactData {

    public static String getInputData(String type) {

        if(type.equalsIgnoreCase("phone")) return """
                0598661281   , Mohammad Faqusa
                0505996678, Mohammad Faqusa
                0505996678, Ali Drabea
                0505936678, Musa Ali
                """;
        if(type.equalsIgnoreCase("email")) {
            return """
                    m@faqosa.com    , Mohammad Faqusa
                    info@mohammadfaqusa.com, Mohammad Faqusa
                    k@faqosa.com, Khaled Faqusa
                    ali@dreabea.com, Ali Drabea
                    """;
        }
        return "";
    }

    public static List<Contact> getData(String type) {

        List<Contact> dataList = new ArrayList<>();
        Scanner scanner = new Scanner(getInputData(type));



        while(scanner.hasNext()) {
            String[] data = scanner.nextLine().split(",");

            Arrays.asList(data).replaceAll(String::trim);

            if(type.equalsIgnoreCase("phone")) {
                dataList.add(new Contact(data[1], Long.parseLong(data[0])));
            } else if (type.equalsIgnoreCase("email")) {
                dataList.add(new Contact(data[1], data[0]));
            }
        }
        return dataList;
    }
}
