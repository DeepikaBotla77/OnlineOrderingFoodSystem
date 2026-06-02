import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cart cart = new Cart();

        ArrayList<FoodItem> menu = new ArrayList<>();

        menu.add(new FoodItem(1, "Pizza", 150, 1));
        menu.add(new FoodItem(2, "Burger", 100, 1));
        menu.add(new FoodItem(3, "Biryani", 200, 1));
        menu.add(new FoodItem(4, "Coke", 50, 1));
        menu.add(new FoodItem(5, "Sandwich", 120, 1));

        ArrayList<User> users = new ArrayList<>();

        Admin admin = new Admin();

        int choice = 0;

        do {

            System.out.println("\n===== ONLINE FOOD ORDERING SYSTEM =====");

            System.out.println("1. Register");
            System.out.println("2. User Login");
            System.out.println("3. View Menu");
            System.out.println("4. Add To Cart");
            System.out.println("5. View Cart");
            System.out.println("6. Remove Item");
            System.out.println("7. Admin Login");
            System.out.println("8. Payment");
            System.out.println("9. Search Food");
            System.out.println("10. Save Bill");
            System.out.println("11. Exit");

            System.out.print("Enter Choice : ");

            try {

                choice = sc.nextInt();
            }
            catch(InputMismatchException e) {

                System.out.println("Enter Numbers Only");

                sc.nextLine();

                continue;
            }

            switch(choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Create Username : ");
                    String newUser = sc.nextLine();

                    boolean exists = false;

                    for(User u : users) {

                        if(u.username.equalsIgnoreCase(newUser)) {

                            exists = true;
                            break;
                        }
                    }

                    if(exists) {

                        System.out.println("Username Already Exists");
                    }
                    else {

                        System.out.print("Create Password : ");
                        String newPass = sc.nextLine();

                        User u = new User(newUser, newPass);

                        users.add(u);

                        u.saveUser();

                        System.out.println("Registration Successful");
                    }

                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter Username : ");
                    String uname = sc.nextLine();

                    System.out.print("Enter Password : ");
                    String pass = sc.nextLine();

                    boolean found = false;

                    for(User u : users) {

                        if(u.username.equals(uname)
                                &&
                           u.password.equals(pass)) {

                            System.out.println(
                                    "Welcome " + uname
                            );

                            found = true;

                            break;
                        }
                    }

                    if(!found) {

                        System.out.println(
                                "Invalid Username or Password"
                        );
                    }

                    break;

                case 3:

                    System.out.println(
                            "\n===== FOOD MENU ====="
                    );

                    for(FoodItem item : menu) {

                        item.display();
                    }

                    break;

                case 4:

                    System.out.print(
                            "Enter Item Number : "
                    );

                    int itemId = sc.nextInt();

                    System.out.print(
                            "Enter Quantity : "
                    );

                    int qty = sc.nextInt();

                    boolean itemFound = false;

                    for(FoodItem item : menu) {

                        if(item.id == itemId) {

                            FoodItem cartItem =
                                    new FoodItem(
                                            item.id,
                                            item.name,
                                            item.price,
                                            qty
                                    );

                            cart.addItem(cartItem);

                            itemFound = true;

                            break;
                        }
                    }

                    if(!itemFound) {

                        System.out.println(
                                "Invalid Item Number"
                        );
                    }

                    break;

                case 5:

                    cart.viewCart();

                    break;

                case 6:

                    sc.nextLine();

                    System.out.print(
                            "Enter Item Name To Remove : "
                    );

                    String removeItem =
                            sc.nextLine();

                    cart.removeItem(removeItem);

                    break;

                case 7:

                    admin.adminAccess();

                    break;

                case 8:

                    if(cart.items.isEmpty()) {

                        System.out.println(
                                "Cart Is Empty"
                        );

                        break;
                    }

                    System.out.println(
                            "\n1. Cash"
                    );

                    System.out.println(
                            "2. UPI"
                    );

                    System.out.println(
                            "3. Card"
                    );

                    System.out.print(
                            "Choose Payment Method : "
                    );

                    int pay = sc.nextInt();

                    switch(pay) {

                        case 1:

                            System.out.println(
                                    "Cash Payment Successful"
                            );

                            break;

                        case 2:

                            System.out.println(
                                    "UPI Payment Successful"
                            );

                            break;

                        case 3:

                            System.out.println(
                                    "Card Payment Successful"
                            );

                            break;

                        default:

                            System.out.println(
                                    "Invalid Payment Method"
                            );
                    }

                    break;

                case 9:

                    sc.nextLine();

                    System.out.print(
                            "Enter Food Name : "
                    );

                    String search =
                            sc.nextLine();

                    boolean foodFound = false;

                    for(FoodItem item : menu) {

                        if(item.name.equalsIgnoreCase(search)) {

                            item.display();

                            foodFound = true;

                            break;
                        }
                    }

                    if(!foodFound) {

                        System.out.println(
                                "Food Item Not Available"
                        );
                    }

                    break;

                case 10:

                    cart.saveBill();

                    break;

                case 11:

                    System.out.println(
                            "Thank You"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }

        } while(choice != 11);

        sc.close();
    }
}