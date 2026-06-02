import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Admin {

    String adminUsername = "Deepika";
    String adminPassword = "deepika123";

    void adminAccess() {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "\n=== ADMIN LOGIN ==="
        );

        System.out.print(
                "Enter Username : "
        );

        String uname = sc.nextLine();

        System.out.print(
                "Enter Password : "
        );

        String pass = sc.nextLine();

        if(uname.equals(adminUsername)
                &&
           pass.equals(adminPassword)) {

            System.out.println(
                    "Admin Login Successful"
            );

            System.out.println(
                    "Food Management Access Granted"
            );

            saveAdminData();
        }
        else {

            System.out.println(
                    "Invalid Admin Credentials"
            );
        }
    }

    void saveAdminData() {

        try {

            FileWriter fw =
                    new FileWriter(
                            "system.txt",
                            true
                    );

            fw.write(
                    "ADMIN MODULE ACCESSED\n"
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