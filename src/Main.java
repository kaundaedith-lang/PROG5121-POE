import java.util.Scanner;

class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Registration
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.print("Enter cell phone number (+27...): ");
        String cellPhone = sc.nextLine();

        Login login = new Login(username, password, cellPhone);
        System.out.println(login.registerUser());

        // Login attempt
        System.out.print("\nLogin - Enter username: ");
        String enteredUsername = sc.nextLine();

        System.out.print("Login - Enter password: ");
        String enteredPassword = sc.nextLine();

        System.out.print("Enter first name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter last name: ");
        String lastName = sc.nextLine();

        System.out.println(login.returnLoginStatus(enteredUsername, enteredPassword, firstName, lastName));
    }
}
