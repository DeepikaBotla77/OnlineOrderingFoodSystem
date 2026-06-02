import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class Cart {

    ArrayList<FoodItem> items =
            new ArrayList<>();

    void addItem(FoodItem item) {

        items.add(item);

        System.out.println(
                item.name
                + " Added To Cart"
        );
    }

    void viewCart() {

        if(items.isEmpty()) {

            System.out.println(
                    "Cart Is Empty"
            );

            return;
        }

        int total = 0;

        System.out.println(
                "\n===== CART ====="
        );

        for(FoodItem item : items) {

            int itemTotal =
                    item.price
                    * item.quantity;

            total += itemTotal;

            System.out.println(
                    item.name
                    + " x "
                    + item.quantity
                    + " = Rs."
                    + itemTotal
            );
        }

        System.out.println(
                "Total Bill = Rs."
                + total
        );
    }

    void removeItem(String name) {

        boolean removed = false;

        for(int i = 0; i < items.size(); i++) {

            if(items.get(i).name.equalsIgnoreCase(name)) {

                items.remove(i);

                removed = true;

                System.out.println(
                        "Item Removed"
                );

                break;
            }
        }

        if(!removed) {

            System.out.println(
                    "Item Not Found"
            );
        }
    }

    void saveBill() {

        try {

            FileWriter fw =
                    new FileWriter(
                            "bill.txt"
                    );

            int total = 0;

            fw.write(
                    "===== BILL =====\n"
            );

            for(FoodItem item : items) {

                int itemTotal =
                        item.price
                        * item.quantity;

                total += itemTotal;

                fw.write(
                        item.name
                        + " x "
                        + item.quantity
                        + " = Rs."
                        + itemTotal
                        + "\n"
                );
            }

            fw.write(
                    "Total Bill = Rs."
                    + total
            );

            fw.close();

            System.out.println(
                    "Bill Saved Successfully"
            );
        }
        catch(IOException e) {

            System.out.println(
                    "File Error"
            );
        }
    }
}