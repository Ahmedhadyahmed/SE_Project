import java.util.Scanner;

public class Main {
    private static final IAdmin admin = new SecureAdminProxy();
    private static final UserManager userManager = UserManager.getInstance();
    private static final SegmentManager segmentManager = new SegmentManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Audience Segmentation System ===");

        if (login()) {
            System.out.println("\nLogin successful! Welcome Admin.");
            segmentManager.addObserver(new SegmentLogger()); // Attach global observer
            showMainMenu();
        } else {
            System.out.println("Login failed. Exiting system.");
        }
    }

    private static boolean login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        return admin.login(username, password);
    }

    private static void showMainMenu() {
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. User Management");
            System.out.println("2. Segment Management");
            System.out.println("3. Assign User to Segment");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    userManagementMenu();
                    break;
                case "2":
                    segmentManagementMenu();
                    break;
                case "3":
                    assignUserToSegment();
                    break;
                case "4":
                    System.out.println("Exiting system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void userManagementMenu() {
        while (true) {
            System.out.println("\n===== USER MANAGEMENT =====");
            System.out.println("1. Add User");
            System.out.println("2. Search User");
            System.out.println("3. List All Users");
            System.out.println("4. Back to Main Menu");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    addUser();
                    break;
                case "2":
                    searchUser();
                    break;
                case "3":
                    userManager.listUsers();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void addUser() {
        System.out.println("\n--- Add New User ---");
        System.out.print("Enter User ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter User Email: ");
        String email = scanner.nextLine();

        if (userManager.addUser(id, email)) {
            System.out.println("User added successfully!");
        } else {
            System.out.println("Failed to add user. ID might already exist.");
        }
    }

    private static void searchUser() {
        System.out.println("\n--- Search User ---");
        System.out.print("Enter User ID or Email: ");
        String query = scanner.nextLine();

        User user = userManager.searchUser(query);
        if (user != null) {
            System.out.println("User found:");
            System.out.println(user);
        } else {
            System.out.println("User not found.");
        }
    }

    private static void segmentManagementMenu() {
        while (true) {
            System.out.println("\n===== SEGMENT MANAGEMENT =====");
            System.out.println("1. Create Segment");
            System.out.println("2. Edit Segment Description");
            System.out.println("3. List All Segments");
            System.out.println("4. Back to Main Menu");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    createSegment();
                    break;
                case "2":
                    editSegmentDescription();
                    break;
                case "3":
                    segmentManager.listSegments();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void createSegment() {
        System.out.println("\n--- Create New Segment ---");
        System.out.print("Enter Segment ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Segment Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Segment Description: ");
        String description = scanner.nextLine();

        try {
            AudienceSegment segment = new AudienceSegment(id, name, description);
            segmentManager.createSegment(segment);
            System.out.println("Segment created successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating segment: " + e.getMessage());
        }
    }

    private static void editSegmentDescription() {
        System.out.println("\n--- Edit Segment Description ---");
        System.out.print("Enter Segment ID: ");
        String segmentId = scanner.nextLine();
        System.out.print("Enter New Description: ");
        String newDescription = scanner.nextLine();

        segmentManager.editSegmentDescription(segmentId, newDescription);
    }

    private static void assignUserToSegment() {
        System.out.println("\n--- Assign User to Segment ---");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Segment ID: ");
        String segmentId = scanner.nextLine();

        if (userManager.searchUser(userId) == null) {
            System.out.println("Error: User not found!");
            return;
        }

        segmentManager.assignUserToSegment(userId, segmentId);
    }
}
