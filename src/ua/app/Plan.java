package ua.app;

import java.util.Objects;

// Класичний клас (НЕ record)
public class Plan {

    // Використання нових record як полів
    private User user;
    private Workout workout;

    // public конструктор
    public Plan(User user, Workout workout) {
        if (user == null || workout == null) {
            throw new IllegalArgumentException("User and Workout must not be null.");
        }
        this.user = user;
        this.workout = workout;
    }

    // --- Гетери ---
    public User getUser() { return user; }
    public Workout getWorkout() { return workout; }

    @Override
    public String toString() {
        // Використовуємо геттери record (наприклад, user.firstName())
        return "Plan{" +
                "User ID=" + user.internalId() +
                ", User=" + user.firstName() +
                ", Workout=" + workout.title() +
                '}';
    }

    // ... equals/hashCode залишаємо, якщо потрібно
}