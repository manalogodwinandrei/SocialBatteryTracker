import java.time.LocalDateTime;

public class OneOnOneChat extends SocialInteraction {
    
    public OneOnOneChat(String description, double duration, LocalDateTime dateTime, int feelingRating) {
        super(description, duration, dateTime, feelingRating);
        this.type = "One-on-One Chat";
    }
    
    @Override
    public int calculateEnergyImpact(String personalityType) {
        // One-on-one can be energizing or draining depending on feeling
        int baseCost = -10;
        
        // Personality adjustment
        if (personalityType.equals("Extrovert")) {
            baseCost += 5;
        }
        
        // Duration impact
        int durationImpact = (int)(baseCost * (duration / 1.5));
        
        // Strong feeling influence (can be very positive!)
        int feelingAdjustment = (feelingRating - 3) * 8;
        
        return durationImpact + feelingAdjustment;
    }
}
