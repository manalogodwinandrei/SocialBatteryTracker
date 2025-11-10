import java.time.LocalDateTime;

public class LargeGroupEvent extends SocialInteraction {
    
    public LargeGroupEvent(String description, double duration, LocalDateTime dateTime, int feelingRating) {
        super(description, duration, dateTime, feelingRating);
        this.type = "Large Group Event";
    }
    
    @Override
    public int calculateEnergyImpact(String personalityType) {
        // Base cost for large groups (most draining)
        int baseCost = -30;
        
        // Adjust based on personality
        if (personalityType.equals("Introvert")) {
            baseCost -= 10; // More draining for introverts
        } else if (personalityType.equals("Extrovert")) {
            baseCost += 15; // Less draining for extroverts
        }
        
        // Duration multiplier
        int durationImpact = (int)(baseCost * (duration / 2.0));
        
        // Feeling adjustment
        int feelingAdjustment = (feelingRating - 3) * 5;
        
        return durationImpact + feelingAdjustment;
    }
}
