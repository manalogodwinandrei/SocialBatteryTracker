import java.util.Scanner;

public class EnergyCalculator {
    private User user;
    private Scanner scanner;
    
    public EnergyCalculator(User user, Scanner scanner) {
        this.user = user;
        this.scanner = scanner;
    }
    
    // Preview energy impact of upcoming event
    public void previewEnergyImpact() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     ENERGY IMPACT CALCULATOR       ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("\nShould you go? Let's calculate...\n");
        
        try {
            // Get event type
            System.out.println("What type of event are you considering?");
            System.out.println("1. 🎉 Large Group Event");
            System.out.println("2. 👥 Small Group Hangout");
            System.out.println("3. 💬 One-on-One Chat");
            System.out.println("4. 📱 Digital Interaction");
            System.out.print("\nChoose (1-4): ");
            
            int typeChoice = getValidInt(1, 4);
            
            // Get expected duration
            System.out.print("\nExpected duration (hours): ");
            double duration = getValidDouble(0.1, 24.0);
            
            // Get expected feeling (estimate)
            System.out.println("\nHow do you expect to feel?");
            System.out.println("1-2 = Probably draining");
            System.out.println("3 = Neutral");
            System.out.println("4-5 = Probably energizing");
            System.out.print("\nExpected feeling (1-5): ");
            int expectedFeeling = getValidInt(1, 5);
            
            // Create temporary interaction for calculation
            SocialInteraction tempInteraction = createTempInteraction(typeChoice, duration, expectedFeeling);
            
            // Calculate impact
            int energyImpact = tempInteraction.calculateEnergyImpact(user.getPersonalityType());
            int projectedBattery = user.getCurrentBattery() + energyImpact;
            
            // Ensure projected battery doesn't go below 0 or above 100
            if (projectedBattery > 100) projectedBattery = 100;
            if (projectedBattery < 0) projectedBattery = 0;
            
            // Display results
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("            CALCULATION RESULTS         ");
            System.out.println("═══════════════════════════════════════");
            System.out.printf("Current Battery:    %d%%%n", user.getCurrentBattery());
            System.out.printf("Estimated Cost:     %+d%%%n", energyImpact);
            System.out.printf("Projected Battery:  %d%%%n", projectedBattery);
            
            // Calculate recovery time
            if (energyImpact < 0) {
                double recoveryHours = Math.abs(energyImpact) / 10.0;
                System.out.printf("Recovery Needed:    %.1f hours alone time%n", recoveryHours);
            }
            
            // Give recommendation
            System.out.println("\n💡 RECOMMENDATION:");
            System.out.println("───────────────────────────────────────");
            if (projectedBattery >= 50) {
                System.out.println("✅ You can handle this! Go ahead.");
            } else if (projectedBattery >= 25) {
                System.out.println("⚠️  You'll be quite drained after.");
                System.out.println("   Consider going briefly or scheduling recovery time.");
            } else {
                System.out.println("🔴 This will leave you exhausted!");
                System.out.println("   Consider declining or rescheduling.");
            }
            System.out.println("═══════════════════════════════════════");
            
        } catch (Exception e) {
            System.out.println("\n❌ Error calculating energy impact.");
        }
    }
    
    // Create temporary interaction for preview
    private SocialInteraction createTempInteraction(int type, double duration, int feeling) {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        
        switch(type) {
            case 1:
                return new LargeGroupEvent("Preview event", duration, now, feeling);
            case 2:
                return new SmallGroupEvent("Preview event", duration, now, feeling);
            case 3:
                return new OneOnOneChat("Preview event", duration, now, feeling);
            case 4:
                return new DigitalInteraction("Preview event", duration, now, feeling);
            default:
                return new SmallGroupEvent("Preview event", duration, now, feeling);
        }
    }
    
    // Helper methods for input validation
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
                scanner.nextLine();
            }
        }
    }
    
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
                scanner.nextLine();
            }
        }
    }
}
