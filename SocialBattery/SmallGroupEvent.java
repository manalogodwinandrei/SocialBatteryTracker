import java.time.LocalDateTime;

public class SmallGroupEvent extends SocialInteraction {
    
    public SmallGroupEvent(String description, double duration, LocalDateTime dateTime, int feelingRating) {
        super(description, duration, dateTime, feelingRating);
        this.type = "Small Group Hangout";
    }
    
    @Override
    public int calculateEnergyImpact(String personalityType) {
        // Base cost for small groups (moderate)
        int baseCost = -15;
        
        // Adjust based on personality
        if (personalityType.equals("Introvert")) {
            baseCost -= 5;
        } else if (personalityType.equals("Extrovert")) {
            baseCost += 10;
        }
        
        // Duration multiplier
        int durationImpact = (int)(baseCost * (duration / 2.0));
        
        // Feeling adjustment
        int feelingAdjustment = (feelingRating - 3) * 5;
        
        return durationImpact + feelingAdjustment;
    }
}
