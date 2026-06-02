import java.io.FileWriter;
import java.io.IOException;

public class User {

    String username;
    String password;

    User(String username,
         String password) {

        this.username = username;
        this.password = password;
    }

    void saveUser() {

        try {

            FileWriter fw =
                    new FileWriter(
                            "users.txt",
                            true
                    );

            fw.write(
                    username
                    + " "
                    + password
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