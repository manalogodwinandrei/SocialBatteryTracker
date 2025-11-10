import java.time.LocalDateTime;

public class DigitalInteraction extends SocialInteraction {
    
    public DigitalInteraction(String description, double duration, LocalDateTime dateTime, int feelingRating) {
        super(description, duration, dateTime, feelingRating);
        this.type = "Digital Interaction";
    }
    
    @Override
    public int calculateEnergyImpact(String personalityType) {
        // Digital is less draining than in-person but still costs
        int baseCost = -8;
        
        // Personality adjustment
        if (personalityType.equals("Introvert")) {
            baseCost += 3; // Introverts prefer digital
        }
        
        // Duration impact
        int durationImpact = (int)(baseCost * (duration / 1.5));
        
        // Feeling adjustment
        int feelingAdjustment = (feelingRating - 3) * 4;
        
        return durationImpact + feelingAdjustment;
    }
}
