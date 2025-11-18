package ua.app;

public enum Intensity {
    LOW("Низька"),
    MEDIUM("Середня"),
    HIGH("Висока"),
    EXTREME("Екстремальна");

    private final String ukrainianName;

    Intensity(String ukrainianName) {
        this.ukrainianName = ukrainianName;
    }

    public String getUkrainianName() {
        return ukrainianName;
    }
}