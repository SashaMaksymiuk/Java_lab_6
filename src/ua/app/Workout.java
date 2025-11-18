package ua.app;

import java.util.logging.Level;
import java.util.logging.Logger;

public record Workout(String title, int durationMinutes, Intensity intensity) implements Comparable<Workout> {

    private static final Logger LOGGER = Logger.getLogger(Workout.class.getName());

    public Workout {
        if (title == null || title.trim().isEmpty()) {
            LOGGER.log(Level.SEVERE, "Валідація: Назва тренування не може бути порожньою.");
            throw new IllegalArgumentException("Назва тренування не може бути порожньою.");
        }
        if (durationMinutes <= 0) {
            LOGGER.log(Level.SEVERE, "Валідація: Тривалість має бути більше 0.");
            throw new IllegalArgumentException("Тривалість має бути більше 0.");
        }

        LOGGER.log(Level.INFO, "Створено Workout: {0}", title);
    }

    public double calculateCaloriesBurned() {
        double baseCalories = (double) durationMinutes() * 5.0;

        return switch (intensity()) {
            case LOW -> baseCalories * 1.0;
            case MEDIUM -> baseCalories * 1.5;
            case HIGH -> baseCalories * 2.0;
            case EXTREME -> baseCalories * 2.5;
        };
    }

    /**
     * Реалізація Comparable: сортуємо за тривалістю (durationMinutes) як основним критерієм.
     */
    @Override
    public int compareTo(Workout other) {
        return Integer.compare(this.durationMinutes, other.durationMinutes);
    }
}