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

        String loginStatus = login.returnLoginStatus(enteredUsername, enteredPassword, firstName, lastName);
        System.out.println(loginStatus);

        // ✅ Only show QuickChat menu if login succeeds
        if (loginStatus.contains("successfully")) {
            System.out.println("\nWelcome to QuickChat.");

            // Ask how many messages user wants to enter
            System.out.print("How many messages would you like to enter? ");
            int numMessages = sc.nextInt();
            sc.nextLine(); // consume newline

            int messageCounter = 0;
            boolean running = true;

            while (running) {
                System.out.println("\nMenu:");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        if (messageCounter < numMessages) {
                            System.out.print("Enter recipient cell number: ");
                            String recipient = sc.nextLine();

                            System.out.print("Enter your message: ");
                            String body = sc.nextLine();

                            // Create Message object
                            Message msg = new Message(recipient, body, messageCounter + 1);

                            // Validate recipient and message length
                            System.out.println(msg.checkRecipientCell());
                            System.out.println(msg.checkMessageLength());

                            // Ask lifecycle option
                            System.out.print("Choose action (send / discard / store): ");
                            String action = sc.nextLine().toLowerCase();
                            System.out.println(msg.sendMessage(action));

                            // Print message details if sent
                            if (action.equals("send")) {
                                System.out.println(msg.printMessage());
                            }

                            messageCounter++;
                        } else {
                            System.out.println("You have reached your message limit.");
                        }
                        break;

                    case 2:
                        System.out.println("Coming Soon.");
                        break;

                    case 3:
                        running = false;
                        System.out.println("Exiting QuickChat...");
                        break;

                    default:
                        System.out.println("Invalid option. Try again.");
                }
            }

            // Show total messages sent
            System.out.println("Total messages sent: " + Message.returnTotalMessages());
        }

        sc.close();
    }
}