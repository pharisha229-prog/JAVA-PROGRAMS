
class User {
    String username;
    String password;
    int loginAttempts = 0;
    boolean isLocked = false;

    static int maxAttempts;

    // Static block
    static {
        maxAttempts = 3;
        System.out.println("Login Security Policy Initialized");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println();
    }

    // Constructor
    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Login method
    void login(String enteredPassword) {

        if (!checkEligibility(this)) {
            System.out.println(username + "'s account is locked.");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println(username + " logged in successfully.");
            loginAttempts = 0;
        } else {
            loginAttempts++;
            System.out.println("Incorrect password for " + username);
            System.out.println("Attempts: " + loginAttempts);

            if (loginAttempts >= maxAttempts) {
                isLocked = true;
                System.out.println(username + "'s account is locked.");
            }
        }

        System.out.println();
    }

    // Static method
    static boolean checkEligibility(User user) {
        return !user.isLocked && user.loginAttempts < maxAttempts;
    }
}

public class LoginSecurityManagementSystem {
    public static void main(String[] args) {

        User u1 = new User("Arun", "1234");
        User u2 = new User("Priya", "5678");
        User u3 = new User("Kavin", "9999");

        // User 1: Successful login
        System.out.println("User 1 Login:");
        u1.login("1234");

        // User 2: Incorrect password followed by successful login
        System.out.println("User 2 Login:");
        u2.login("0000");
        u2.login("5678");

        // User 3: Three incorrect attempts
        System.out.println("User 3 Login:");
        u3.login("1111");
        u3.login("2222");
        u3.login("3333");

        // Check account eligibility
        System.out.println("Login Eligibility:");

        System.out.println("Arun: " + User.checkEligibility(u1));
        System.out.println("Priya: " + User.checkEligibility(u2));
        System.out.println("Kavin: " + User.checkEligibility(u3));
    }
}
