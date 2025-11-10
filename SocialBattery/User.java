import java.util.ArrayList;

public class User {
    private String name;
    private int currentBattery;
    private String personalityType; // "Introvert", "Ambivert", "Extrovert"
    private ArrayList<SocialInteraction> interactionHistory;
    
    public User(String name, String personalityType) {
        this.name = name;
        this.personalityType = personalityType;
        this.currentBattery = 100; // Start at full battery
        this.interactionHistory = new ArrayList<>();
    }
    
    // Getters and Setters (ENCAPSULATION)
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getCurrentBattery() {
        return currentBattery;
    }
    
    public void setCurrentBattery(int battery) {
        // Ensure battery stays within 0-100 range
        if (battery > 100) {
            this.currentBattery = 100;
        } else if (battery < 0) {
            this.currentBattery = 0;
        } else {
            this.currentBattery = battery;
        }
    }
    
    public String getPersonalityType() {
        return personalityType;
    }
    
    public void setPersonalityType(String personalityType) {
        this.personalityType = personalityType;
    }
    
    public ArrayList<SocialInteraction> getInteractionHistory() {
        return interactionHistory;
    }
    
    // Add interaction and update battery
    public void addInteraction(SocialInteraction interaction) {
        interactionHistory.add(interaction);
        int energyImpact = interaction.calculateEnergyImpact(this.personalityType);
        setCurrentBattery(currentBattery + energyImpact);
    }
    
    // Remove interaction and recalculate battery
    public void removeInteraction(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= interactionHistory.size()) {
            throw new IndexOutOfBoundsException("Invalid interaction index");
        }
        interactionHistory.remove(index);
        recalculateBattery();
    }
    
    // Recalculate battery from scratch
    private void recalculateBattery() {
        currentBattery = 100;
        for (SocialInteraction interaction : interactionHistory) {
            int energyImpact = interaction.calculateEnergyImpact(this.personalityType);
            setCurrentBattery(currentBattery + energyImpact);
        }
    }
    
    // Reset battery to full
    public void resetBattery() {
        this.currentBattery = 100;
    }
    
    // Get battery status description
    public String getBatteryStatus() {
        if (currentBattery >= 80) {
            return "🟢 Fully Charged - You're feeling social!";
        } else if (currentBattery >= 50) {
            return "🟡 Moderate Energy - You're doing okay";
        } else if (currentBattery >= 25) {
            return "🟠 Low Energy - Consider recharging soon";
        } else {
            return "🔴 Critical - You need alone time NOW";
        }
    }
    
    // Get battery bar visualization
    public String getBatteryBar() {
        int filledBlocks = currentBattery / 10;
        int emptyBlocks = 10 - filledBlocks;
        
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < filledBlocks; i++) {
            bar.append("█");
        }
        for (int i = 0; i < emptyBlocks; i++) {
            bar.append("░");
        }
        bar.append("]");
        
        return bar.toString();
    }
    
    // Get recommendation based on battery
    public String getRecommendation() {
        if (currentBattery >= 80) {
            return "You can handle 2-3 more interactions today!";
        } else if (currentBattery >= 50) {
            return "Maybe one more small interaction, then rest.";
        } else if (currentBattery >= 25) {
            return "Time to recharge! Suggest 3+ hours alone.";
        } else {
            return "Cancel plans if possible. You're running on empty!";
        }
    }
}
