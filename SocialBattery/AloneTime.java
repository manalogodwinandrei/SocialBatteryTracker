import java.time.LocalDateTime;

public class AloneTime extends SocialInteraction {
    
    public AloneTime(String description, double duration, LocalDateTime dateTime, int feelingRating) {
        super(description, duration, dateTime, feelingRating);
        this.type = "Alone Time";
    }
    
    @Override
    public int calculateEnergyImpact(String personalityType) {
        // RECHARGING activity (positive!)
        int baseRecharge = 20;
        
        // Personality adjustment
        if (personalityType.equals("Introvert")) {
            baseRecharge += 5; // Introverts recharge more from alone time
        } else if (personalityType.equals("Extrovert")) {
            baseRecharge -= 5; // Extroverts recharge less
        }
        
        // Duration impact (more time = more recharge, but diminishing returns)
        int durationImpact = (int)(baseRecharge * Math.min(duration, 4) / 2.0);
        
        // Feeling adjustment (quality of alone time matters)
        int feelingAdjustment = (feelingRating - 3) * 3;
        
        return durationImpact + feelingAdjustment;
    }
}
