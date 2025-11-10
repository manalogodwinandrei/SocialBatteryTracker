import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class InteractionManager {
    private User user;
    private Scanner scanner;
    
    public InteractionManager(User user, Scanner scanner) {
        this.user = user;
        this.scanner = scanner;
    }
    
    // Main method to add new interaction
    public void addNewInteraction() {
        try {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║      LOG NEW INTERACTION           ║");
            System.out.println("╚════════════════════════════════════╝");
            
            // Get interaction type
            System.out.println("\nWhat type of interaction?");
            System.out.println("1. 🎉 Large Group Event (Party, Conference)");
            System.out.println("2. 👥 Small Group Hangout (3-5 people)");
            System.out.println("3. 💬 One-on-One Chat (Coffee, Deep talk)");
            System.out.println("4. 📱 Digital Interaction (Video call, Group chat)");
            System.out.println("5. 🏠 Alone Time (Recharge activity)");
            System.out.print("\nChoose (1-5): ");
            
            int typeChoice = getValidInt(1, 5);
            
            // Get description
            System.out.print("\nBrief description (optional, press Enter to skip): ");
            scanner.nextLine(); // Clear buffer
            String description = scanner.nextLine();
            if (description.trim().isEmpty()) {
                description = getDefaultDescription(typeChoice);
            }
            
            // Get duration
            System.out.print("\nDuration (in hours, e.g., 1.5): ");
            double duration = getValidDouble(0.1, 24.0);
            
            // Get feeling rating
            System.out.println("\nHow did you feel after?");
            System.out.println("1 = 😫 Very Drained");
            System.out.println("2 = 😔 Somewhat Drained");
            System.out.println("3 = 😐 Neutral");
            System.out.println("4 = 😊 Somewhat Energized");
            System.out.println("5 = 🤗 Very Energized");
            System.out.print("\nYour feeling (1-5): ");
            int feeling = getValidInt(1, 5);
            
            // Create appropriate interaction object (POLYMORPHISM)
            SocialInteraction interaction = createInteraction(typeChoice, description, duration, feeling);
            
            // Calculate impact before adding
            int previousBattery = user.getCurrentBattery();
            int energyImpact = interaction.calculateEnergyImpact(user.getPersonalityType());
            
            // Add to user
            user.addInteraction(interaction);
            
            // Show result
            System.out.println("\n✅ Interaction logged successfully!");
            System.out.println("═══════════════════════════════════════");
            System.out.printf("Battery: %d%% → %d%% (%+d%%)%n", 
                previousBattery, user.getCurrentBattery(), energyImpact);
            System.out.println("═══════════════════════════════════════");
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ An error occurred. Please try again.");
        }
    }
    
    // Create interaction based on type (Factory-like pattern)
    private SocialInteraction createInteraction(int type, String description, double duration, int feeling) {
        LocalDateTime now = LocalDateTime.now();
        
        switch(type) {
            case 1:
                return new LargeGroupEvent(description, duration, now, feeling);
            case 2:
                return new SmallGroupEvent(description, duration, now, feeling);
            case 3:
                return new OneOnOneChat(description, duration, now, feeling);
            case 4:
                return new DigitalInteraction(description, duration, now, feeling);
            case 5:
                return new AloneTime(description, duration, now, feeling);
            default:
                throw new IllegalArgumentException("Invalid interaction type");
        }
    }
    
    // Get default description based on type
    private String getDefaultDescription(int type) {
        switch(type) {
            case 1: return "Large group event";
            case 2: return "Small hangout";
            case 3: return "One-on-one conversation";
            case 4: return "Digital interaction";
            case 5: return "Alone time";
            default: return "Social interaction";
        }
    }
    
    // View interaction history
    public void viewHistory() {
        ArrayList<SocialInteraction> history = user.getInteractionHistory();
        
        if (history.isEmpty()) {
            System.out.println("\n📭 No interactions logged yet.");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              INTERACTION HISTORY                       ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.printf("\nTotal Interactions: %d%n%n", history.size());
        
        for (int i = history.size() - 1; i >= 0; i--) {
            SocialInteraction interaction = history.get(i);
            int impact = interaction.calculateEnergyImpact(user.getPersonalityType());
            
            System.out.printf("%d. %s%n", (i + 1), interaction.toString());
            System.out.printf("   Energy Impact: %+d%%%n%n", impact);
        }
    }
    
    // Delete interaction
    public void deleteInteraction() {
        ArrayList<SocialInteraction> history = user.getInteractionHistory();
        
        if (history.isEmpty()) {
            System.out.println("\n📭 No interactions to delete.");
            return;
        }
        
        viewHistory();
        
        System.out.print("\nEnter interaction number to delete (0 to cancel): ");
        int choice = getValidInt(0, history.size());
        
        if (choice == 0) {
            System.out.println("Deletion cancelled.");
            return;
        }
        
        try {
            user.removeInteraction(choice - 1);
            System.out.println("\n✅ Interaction deleted successfully!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("\n❌ Invalid interaction number.");
        }
    }
    
    // Helper method to get valid integer input
    private int getValidInt(int min, int max) {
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
    
    // Helper method to get valid double input
    private double getValidDouble(double min, double max) {
        while (true) {
            try {
                double value = scanner.nextDouble();
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.printf("Please enter a number between %.1f and %.1f: ", min, max);
                }
            } catch (Exception e) {
                System.out.printf("Invalid input. Enter a number between %.1f and %.1f: ", min, max);
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
}
