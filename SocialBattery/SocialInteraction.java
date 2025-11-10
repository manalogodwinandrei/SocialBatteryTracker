import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class SocialInteraction {
    protected String description;
    protected double duration; // in hours
    protected LocalDateTime dateTime;
    protected int feelingRating; // 1-5 scale
    protected String type;
    
    public SocialInteraction(String description, double duration, LocalDateTime dateTime, int feelingRating) {
        this.description = description;
        this.duration = duration;
        this.dateTime = dateTime;
        setFeelingRating(feelingRating);
    }
    
    // Abstract method - each subclass implements differently (POLYMORPHISM)
    public abstract int calculateEnergyImpact(String personalityType);
    
    // Getters and Setters (ENCAPSULATION)
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public double getDuration() {
        return duration;
    }
    
    public void setDuration(double duration) throws IllegalArgumentException {
        if (duration < 0 || duration > 24) {
            throw new IllegalArgumentException("Duration must be between 0 and 24 hours");
        }
        this.duration = duration;
    }
    
    public LocalDateTime getDateTime() {
        return dateTime;
    }
    
    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
    
    public int getFeelingRating() {
        return feelingRating;
    }
    
    public void setFeelingRating(int feelingRating) throws IllegalArgumentException {
        if (feelingRating < 1 || feelingRating > 5) {
            throw new IllegalArgumentException("Feeling rating must be between 1 and 5");
        }
        this.feelingRating = feelingRating;
    }
    
    public String getType() {
        return type;
    }
    
    public String getFormattedDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm");
        return dateTime.format(formatter);
    }
    
    public String getFeelingEmoji() {
        switch(feelingRating) {
            case 1: return "😫 Very Drained";
            case 2: return "😔 Somewhat Drained";
            case 3: return "😐 Neutral";
            case 4: return "😊 Somewhat Energized";
            case 5: return "🤗 Very Energized";
            default: return "😐 Neutral";
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Duration: %.1fh | Feeling: %s | Date: %s",
            type, description, duration, getFeelingEmoji(), getFormattedDateTime());
    }
}