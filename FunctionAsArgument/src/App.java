import java.util.function.Consumer;

public class App {
    public static void main(String[] args) throws Exception {
        // Send function as argument
        register("hany", App::sendWelcomeMail);
    }

    // Receive function as argument
    static void register(String name, Consumer<String> callback) {
        // some logic here
        callback.accept(name + "@domain.com");
    }

    static void sendWelcomeMail(String mail) {
        System.out.println("MAILING " + mail);
    }
}