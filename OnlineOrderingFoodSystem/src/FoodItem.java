import java.io.FileWriter;
import java.io.IOException;

public class FoodItem {

    int id;
    String name;
    int price;
    int quantity;

    FoodItem(int id,
             String name,
             int price,
             int quantity) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {

        System.out.println(
                id
                + ". "
                + name
                + " - Rs."
                + price
        );
    }

    void saveMenuItem() {

        try {

            FileWriter fw =
                    new FileWriter(
                            "menu.txt",
                            true
                    );

            fw.write(
                    id
                    + " "
                    + name
                    + " "
                    + price
                    + "\n"
            );

            fw.close();
        }
        catch(IOException e) {

            System.out.println(
                    "File Error"
            );
        }
    }
}