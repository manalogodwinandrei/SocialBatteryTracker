public class RechargeManager {
    private User user;
    
    public RechargeManager(User user) {
        this.user = user;
    }
    
    // Display recharge suggestions based on current battery
    public void showRechargeSuggestions() {
        int battery = user.getCurrentBattery();
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║            RECHARGE ACTIVITY SUGGESTIONS               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        System.out.printf("\nCurrent Battery: %d%% %s%n", battery, user.getBatteryBar());
        System.out.printf("Status: %s%n", user.getBatteryStatus());
        
        System.out.println("\n💡 RECOMMENDED RECHARGE ACTIVITIES:");
        System.out.println("════════════════════════════════════════════════════════");
        
        // Suggestions based on personality
        String personality = user.getPersonalityType();
        
        System.out.println("\n🛌 REST & RELAXATION:");
        System.out.println("  • Power nap (20-30 mins)          → +10-15%");
        System.out.println("  • Full sleep cycle (7-8 hours)     → +50-60%");
        
        System.out.println("\n📚 SOLO ACTIVITIES:");
        System.out.println("  • Reading a book (1 hour)          → +15%");
        System.out.println("  • Journaling (30 mins)             → +10%");
        System.out.println("  • Listening to music (1 hour)      → +12%");
        
        System.out.println("\n🎮 ENTERTAINMENT:");
        System.out.println("  • Solo gaming (1 hour)             → +12%");
        System.out.println("  • Watching shows/movies (2 hours)  → +18%");
        System.out.println("  • Creative hobby (1 hour)          → +15%");
        
        System.out.println("\n🌳 NATURE & MOVEMENT:");
        System.out.println("  • Solo walk in nature (1 hour)     → +20%");
        System.out.println("  • Yoga/Stretching (30 mins)        → +12%");
        System.out.println("  • Gardening (1 hour)               → +15%");
        
        System.out.println("\n🧘 MINDFULNESS:");
        System.out.println("  • Meditation (20 mins)             → +10%");
        System.out.println("  • Breathing exercises (10 mins)    → +8%");
        System.out.println("  • Quiet reflection (30 mins)       → +10%");
        
        // Personalized recommendation
        System.out.println("\n⭐ PERSONALIZED FOR " + personality.toUpperCase() + "S:");
        System.out.println("════════════════════════════════════════════════════════");
        
        if (personality.equals("Introvert")) {
            System.out.println("  As an introvert, you recharge best through:");
            System.out.println("  ✓ Complete solitude");
            System.out.println("  ✓ Low-stimulation activities");
            System.out.println("  ✓ Deep focus on individual interests");
            System.out.println("  ✓ Quiet, calm environments");
        } else if (personality.equals("Extrovert")) {
            System.out.println("  As an extrovert, even your recharge might include:");
            System.out.println("  ✓ Low-key social activities");
            System.out.println("  ✓ Background presence of others (café work)");
            System.out.println("  ✓ Physical activities");
            System.out.println("  ⚠️  You still need SOME alone time!");
        } else {
            System.out.println("  As an ambivert, you benefit from:");
            System.out.println("  ✓ Balance of alone and social time");
            System.out.println("  ✓ Flexible recharge strategies");
            System.out.println("  ✓ Variety in activities");
        }
        
        // Emergency recommendations for critical battery
        if (battery < 25) {
            System.out.println("\n🚨 URGENT - BATTERY CRITICAL!");
            System.out.println("════════════════════════════════════════════════════════");
            System.out.println("  Your battery is dangerously low. Priority actions:");
            System.out.println("  1. Cancel non-essential social plans TODAY");
            System.out.println("  2. Take at least 3-4 hours of complete alone time");
            System.out.println("  3. Get quality sleep tonight");
            System.out.println("  4. Avoid overstimulation (screens, noise, crowds)");
        }
        
        System.out.println("\n💡 Remember: Quality recharge time > Quantity!");
        System.out.println("   Focus on what truly restores YOUR energy.");
    }
}
