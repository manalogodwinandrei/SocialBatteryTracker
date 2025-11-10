import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class StatisticsManager {
    private User user;
    
    public StatisticsManager(User user) {
        this.user = user;
    }
    
    // Display comprehensive statistics
    public void displayStatistics() {
        ArrayList<SocialInteraction> history = user.getInteractionHistory();
        
        if (history.isEmpty()) {
            System.out.println("\n📊 No data available yet. Log some interactions first!");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              WEEKLY SUMMARY & STATISTICS               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        // Count interactions by type
        Map<String, Integer> typeCounts = new HashMap<>();
        double totalHours = 0;
        int totalEnergyChange = 0;
        int mostDraining = 0;
        int mostEnergizing = 0;
        SocialInteraction mostDrainingInteraction = null;
        SocialInteraction mostEnergizingInteraction = null;
        
        for (SocialInteraction interaction : history) {
            String type = interaction.getType();
            typeCounts.put(type, typeCounts.getOrDefault(type, 0) + 1);
            totalHours += interaction.getDuration();
            
            int impact = interaction.calculateEnergyImpact(user.getPersonalityType());
            totalEnergyChange += impact;
            
            if (impact < mostDraining) {
                mostDraining = impact;
                mostDrainingInteraction = interaction;
            }
            if (impact > mostEnergizing) {
                mostEnergizing = impact;
                mostEnergizingInteraction = interaction;
            }
        }
        
        // Display interaction counts
        System.out.println("\n📊 INTERACTION BREAKDOWN:");
        System.out.println("───────────────────────────────────────");
        for (Map.Entry<String, Integer> entry : typeCounts.entrySet()) {
            System.out.printf("  %s: %d%n", entry.getKey(), entry.getValue());
        }
        
        // Display totals
        System.out.println("\n📈 OVERALL STATS:");
        System.out.println("───────────────────────────────────────");
        System.out.printf("  Total Interactions: %d%n", history.size());
        System.out.printf("  Total Hours: %.1f hours%n", totalHours);
        System.out.printf("  Net Energy Change: %+d%%%n", totalEnergyChange);
        System.out.printf("  Current Battery: %d%%%n", user.getCurrentBattery());
        
        // Display extremes
        System.out.println("\n⚡ ENERGY EXTREMES:");
        System.out.println("───────────────────────────────────────");
        if (mostDrainingInteraction != null) {
            System.out.printf("  Most Draining (%+d%%):%n", mostDraining);
            System.out.printf("    %s%n", mostDrainingInteraction.toString());
        }
        if (mostEnergizingInteraction != null) {
            System.out.printf("  Most Energizing (%+d%%):%n", mostEnergizing);
            System.out.printf("    %s%n", mostEnergizingInteraction.toString());
        }
        
        // Recommendations based on data
        System.out.println("\n💡 INSIGHTS:");
        System.out.println("───────────────────────────────────────");
        giveInsights(typeCounts, totalEnergyChange);
    }
    
    // Give personalized insights
    private void giveInsights(Map<String, Integer> typeCounts, int totalEnergyChange) {
        int aloneTimeCount = typeCounts.getOrDefault("Alone Time", 0);
        int largeGroupCount = typeCounts.getOrDefault("Large Group Event", 0);
        int oneOnOneCount = typeCounts.getOrDefault("One-on-One Chat", 0);
        
        if (totalEnergyChange < -30) {
            System.out.println("  ⚠️  You're experiencing significant energy drain.");
            System.out.println("     Consider scheduling more alone time!");
        } else if (totalEnergyChange > 30) {
            System.out.println("  ✨ Great job managing your energy!");
            System.out.println("     You're maintaining a healthy balance.");
        }
        
        if (largeGroupCount > 3 && aloneTimeCount < 2) {
            System.out.println("  ⚠️  Lots of large group events detected.");
            System.out.println("     Balance with more recovery time.");
        }
        
        if (oneOnOneCount > aloneTimeCount) {
            System.out.println("  💡 One-on-one interactions seem to work well for you.");
            System.out.println("     Consider prioritizing quality over quantity!");
        }
        
        if (user.getCurrentBattery() < 30) {
            System.out.println("  🔴 Your battery is critically low!");
            System.out.println("     Take a break before scheduling more events.");
        }
    }
}
