
class ApplicationConfig {

    static String applicationName;
    static String version;
    static int maxUserSessions;

    // Static block
    static {
        applicationName = "SmartApp";
        version = "2.0";
        maxUserSessions = 100;

        System.out.println("Application Configuration Initialized");
        System.out.println();
    }

    // Display configuration details
    static void displayConfiguration() {
        System.out.println("Application Name: " + applicationName);
        System.out.println("Version: " + version);
        System.out.println("Maximum User Sessions: " + maxUserSessions);
        System.out.println();
    }

    // Check supported version
    static void checkVersion(String requestedVersion) {
        if (version.equals(requestedVersion)) {
            System.out.println("Version " + requestedVersion + " is supported.");
        } else {
            System.out.println("Version " + requestedVersion + " is not supported.");
        }
    }
}

public class ApplicationConfigurationManagement {
    public static void main(String[] args) {

        ApplicationConfig.displayConfiguration();

        ApplicationConfig.checkVersion("2.0");
        ApplicationConfig.checkVersion("3.0");
    }
}
