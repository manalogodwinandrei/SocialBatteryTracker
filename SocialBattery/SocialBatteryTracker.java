import java.util.Scanner;

public class SocialBatteryTracker {
    private static User user;
    private static Scanner scanner;
    private static InteractionManager interactionManager;
    private static StatisticsManager statisticsManager;
    private static EnergyCalculator energyCalculator;
    private static RechargeManager rechargeManager;
    
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        // Welcome and setup
        displayWelcome();
        setupUser();
        
        // Initialize managers
        interactionManager = new InteractionManager(user, scanner);
        statisticsManager = new StatisticsManager(user);
        energyCalculator = new EnergyCalculator(user, scanner);
        rechargeManager = new RechargeManager(user);
        
        // Main application loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getMenuChoice();
            
            switch (choice) {
                case 1:
                    interactionManager.addNewInteraction();
                    break;
                case 2:
                    displayBatteryStatus();
                    break;
                case 3:
                    interactionManager.viewHistory();
                    break;
                case 4:
                    statisticsManager.displayStatistics();
                    break;
                case 5:
                    energyCalculator.previewEnergyImpact();
                    break;
                case 6:
                    rechargeManager.showRechargeSuggestions();
                    break;
                case 7:
                    interactionManager.deleteInteraction();
                    break;
                case 8:
                    manageSettings();
                    break;
                case 9:
                    running = exitApplication();
                    break;
                default:
                    System.out.println("\n❌ Invalid option. Please try again.");
            }
            
            if (running) {
                pressEnterToContinue();
            }
        }
        
        scanner.close();
    }
    
    // Display welcome banner
    private static void displayWelcome() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                                                        ║");
        System.out.println("║           SOCIAL BATTERY TRACKER v1.0                  ║");
        System.out.println("║                                                        ║");
        System.out.println("║    \"Because Your Energy is Finite, and That's Okay\"   ║");
        System.out.println("║                                                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("\nManage your social energy like you manage your phone battery!");
    }
    
    // Setup user profile
    private static void setupUser() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║         USER SETUP                 ║");
        System.out.println("╚════════════════════════════════════╝");
        
        // Get name
        System.out.print("\nEnter your name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = "User";
        }
        
        // Get personality type
        System.out.println("\nWhat's your personality type?");
        System.out.println("1. Introvert  - Recharge through alone time");
        System.out.println("2. Ambivert  - Balance of both");
        System.out.println("3. Extrovert - Recharge through social interaction");
        System.out.print("\nChoose (1-3): ");
        
        int personalityChoice = getValidInt(1, 3);
        String personality;
        
        switch (personalityChoice) {
            case 1:
                personality = "Introvert";
                break;
            case 2:
                personality = "Ambivert";
                break;
            case 3:
                personality = "Extrovert";
                break;
            default:
                personality = "Ambivert";
        }
        
        // Create user
        user = new User(name, personality);
        
        System.out.println("\n✅ Profile created successfully!");
        System.out.printf("Welcome, %s the %s!%n", name, personality);
        System.out.println("Your battery starts at 100% 🔋");
    }
    
    // Display main menu
    private static void displayMainMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    MAIN MENU                           ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        // Show current battery prominently
        System.out.printf("\n🔋 Current Battery: %d%% %s%n", 
            user.getCurrentBattery(), user.getBatteryBar());
        System.out.printf("   %s%n", user.getBatteryStatus());
        
        System.out.println("\n┌────────────────────────────────────────────────────────┐");
        System.out.println("│  1. 📝 Log New Interaction                             │");
        System.out.println("│  2. 🔋 Check Battery Status                            │");
        System.out.println("│  3. 📜 View Interaction History                        │");
        System.out.println("│  4. 📊 View Statistics & Insights                      │");
        System.out.println("│  5. 🧮 Energy Impact Calculator (Preview)              │");
        System.out.println("│  6. 💡 Recharge Activity Suggestions                   │");
        System.out.println("│  7. 🗑️  Delete Interaction                             │");
        System.out.println("│  8. ⚙️  Settings                                        │");
        System.out.println("│  9. 🚪 Exit                                            │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.print("\nChoose an option (1-9): ");
    }
    
    // Get menu choice with validation
    private static int getMenuChoice() {
        return getValidInt(1, 9);
    }
    
    // Display detailed battery status
    private static void displayBatteryStatus() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              BATTERY STATUS REPORT                     ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        System.out.printf("\n👤 User: %s (%s)%n", user.getName(), user.getPersonalityType());
        System.out.println("════════════════════════════════════════════════════════");
        
        System.out.printf("\n🔋 CURRENT BATTERY: %d%%%n", user.getCurrentBattery());
        System.out.printf("   %s%n", user.getBatteryBar());
        
        System.out.printf("\n📊 STATUS: %s%n", user.getBatteryStatus());
        
        System.out.println("\n💡 RECOMMENDATION:");
        System.out.println("   " + user.getRecommendation());
        
        // Show interaction count
        int interactionCount = user.getInteractionHistory().size();
        System.out.printf("\n📈 TOTAL INTERACTIONS LOGGED: %d%n", interactionCount);
        
        // Warning if battery is low
        if (user.getCurrentBattery() < 30) {
            System.out.println("\n⚠️  WARNING: Battery critically low!");
            System.out.println("   Consider these actions:");
            System.out.println("   • Cancel upcoming social plans if possible");
            System.out.println("   • Schedule at least 3 hours of alone time");
            System.out.println("   • Avoid overstimulating environments");
            System.out.println("   • Prioritize rest and sleep");
        }
    }
    
    // Settings menu
    private static void manageSettings() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║           SETTINGS                 ║");
        System.out.println("╚════════════════════════════════════╝");
        
        System.out.println("\n1. View Profile");
        System.out.println("2. Change Personality Type");
        System.out.println("3. Reset Battery to 100%");
        System.out.println("4. Clear All Data");
        System.out.println("5. Back to Main Menu");
        System.out.print("\nChoose option (1-5): ");
        
        int choice = getValidInt(1, 5);
        
        switch (choice) {
            case 1:
                viewProfile();
                break;
            case 2:
                changePersonalityType();
                break;
            case 3:
                resetBattery();
                break;
            case 4:
                clearAllData();
                break;
            case 5:
                // Return to main menu
                break;
        }
    }
    
    // View user profile
    private static void viewProfile() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║         USER PROFILE               ║");
        System.out.println("╚════════════════════════════════════╝");
        
        System.out.printf("\nName: %s%n", user.getName());
        System.out.printf("Personality Type: %s%n", user.getPersonalityType());
        System.out.printf("Current Battery: %d%%%n", user.getCurrentBattery());
        System.out.printf("Total Interactions: %d%n", user.getInteractionHistory().size());
    }
    
    // Change personality type
    private static void changePersonalityType() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║    CHANGE PERSONALITY TYPE         ║");
        System.out.println("╚════════════════════════════════════╝");
        
        System.out.printf("\nCurrent: %s%n", user.getPersonalityType());
        System.out.println("\nSelect new personality type:");
        System.out.println("1. Introvert");
        System.out.println("2. Ambivert");
        System.out.println("3. Extrovert");
        System.out.print("\nChoose (1-3): ");
        
        int choice = getValidInt(1, 3);
        String newPersonality;
        
        switch (choice) {
            case 1:
                newPersonality = "Introvert";
                break;
            case 2:
                newPersonality = "Ambivert";
                break;
            case 3:
                newPersonality = "Extrovert";
                break;
            default:
                newPersonality = user.getPersonalityType();
        }
        
        user.setPersonalityType(newPersonality);
        System.out.printf("\n✅ Personality type changed to: %s%n", newPersonality);
        System.out.println("⚠️  Battery will be recalculated based on new type.");
    }
    
    // Reset battery
    private static void resetBattery() {
        System.out.print("\n⚠️  Are you sure you want to reset battery to 100%? (y/n): ");
        scanner.nextLine(); // Clear buffer
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("y") || confirm.equals("yes")) {
            user.resetBattery();
            System.out.println("\n✅ Battery reset to 100%!");
        } else {
            System.out.println("\n❌ Reset cancelled.");
        }
    }
    
    // Clear all data
    private static void clearAllData() {
        System.out.println("\n⚠️  WARNING: This will delete ALL interaction history!");
        System.out.print("Are you absolutely sure? Type 'DELETE' to confirm: ");
        scanner.nextLine(); // Clear buffer
        String confirm = scanner.nextLine().trim();
        
        if (confirm.equals("DELETE")) {
            user.getInteractionHistory().clear();
            user.resetBattery();
            System.out.println("\n✅ All data cleared. Battery reset to 100%.");
        } else {
            System.out.println("\n❌ Deletion cancelled.");
        }
    }
    
    // Exit application
    private static boolean exitApplication() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              THANK YOU FOR USING                       ║");
        System.out.println("║           SOCIAL BATTERY TRACKER!                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        System.out.println("\n💡 Remember:");
        System.out.println("   • Your energy is finite, and that's okay");
        System.out.println("   • Setting boundaries is healthy, not selfish");
        System.out.println("   • Quality interactions > Quantity");
        System.out.println("   • Listen to your body and mind");
        
        System.out.printf("\n👋 Goodbye, %s! Take care of your battery! 🔋%n", user.getName());
        
        return false; // Stop the main loop
    }
    
    // Helper method for input validation
    private static int getValidInt(int min, int max) {
        while (true) {
            try {
                int value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.printf("Please enter a number between %d and %d: ", min, max);
                }
            } catch (Exception e) {
                System.out.printf("Invalid input. Enter a number between %d and %d: ", min, max);
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
    
    // Press enter to continue
    private static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        try {
            scanner.nextLine();
            System.in.read();
        } catch (Exception e) {
            // Ignore
        }
    }
}

