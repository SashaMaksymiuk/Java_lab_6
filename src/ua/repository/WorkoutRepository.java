package ua.repository;

import ua.app.Workout;
import ua.app.Intensity;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.stream.Collectors;

/**
 * Специфічний репозиторій для Workout, що додає методи сортування та пошуку (ЛР 6).
 */
public class WorkoutRepository extends GenericRepository<Workout> {

    public WorkoutRepository() {
        super(Workout::title, Workout.class);
    }

    // --- ІСНУЮЧІ МЕТОДИ СОРТУВАННЯ (ЛР 5) ---
    public List<Workout> sortByDuration(String order) {
        return super.sortDefault(order);
    }

    public List<Workout> sortByTitle(String order) {
        Comparator<Workout> comparator = Comparator.comparing(Workout::title);
        if (order.equalsIgnoreCase("DESC")) {
            comparator = comparator.reversed();
        }
        return super.sort(comparator);
    }

    public List<Workout> sortByIntensity(String order) {
        Comparator<Workout> comparator = Comparator.comparing(w -> w.intensity().ordinal());
        if (order.equalsIgnoreCase("DESC")) {
            comparator = comparator.reversed();
        }
        return super.sort(comparator);
    }

    // --- МЕТОДИ ПОШУКУ (ЛР 6: Stream API) ---

    /**
     * Пошук тренувань у заданому діапазоні тривалості.
     * Використання: filter (діапазон).
     */
    public List<Workout> findByDurationRange(int minMinutes, int maxMinutes) {
        LOGGER.log(Level.INFO, "Пошук тренувань у діапазоні тривалості: {0}-{1} хв", new Object[]{minMinutes, maxMinutes});

        List<Workout> results = getAll().stream()
                // Фільтруємо за числовим діапазоном
                .filter(w -> w.durationMinutes() >= minMinutes && w.durationMinutes() <= maxMinutes)
                .collect(Collectors.toList());

        LOGGER.log(Level.INFO, "Знайдено {0} тренувань.", results.size());
        return results;
    }

    /**
     * Пошук тренувань за інтенсивністю.
     * Використання: filter (за Enum).
     */
    public List<Workout> findByIntensity(Intensity intensity) {
        LOGGER.log(Level.INFO, "Пошук тренувань за інтенсивністю: {0}", intensity);

        List<Workout> results = getAll().stream()
                .filter(w -> w.intensity() == intensity)
                .collect(Collectors.toList());

        LOGGER.log(Level.INFO, "Знайдено {0} тренувань.", results.size());
        return results;
    }

    // --- ДЕМОНСТРАЦІЯ ТЕРМІНАЛЬНИХ ОПЕРАЦІЙ ---

    /**
     * Обчислює загальну спалену калорійність.
     * Використання: map, reduce.
     */
    public double calculateTotalCaloriesBurned() {
        LOGGER.log(Level.INFO, "Обчислення загальної спаленої калорійності...");

        Optional<Double> total = getAll().stream()
                // map: перетворює Workout на double (калорії)
                .map(Workout::calculateCaloriesBurned)
                // reduce: сумує всі значення
                .reduce(Double::sum);

        double result = total.orElse(0.0);
        LOGGER.log(Level.INFO, "Загальні спалені калорії: {0}", result);
        return result;
    }

    /**
     * Демонстрація forEach: вивід всіх назв тренувань.
     * Використання: map, forEach.
     */
    public void printAllTitles() {
        System.out.println("\n--- Демонстрація forEach (Назви тренувань): ---");
        getAll().stream()
                .map(Workout::title)
                .forEach(title -> System.out.println("> " + title)); // forEach - термінальна операція
        System.out.println("----------------------------------------------");
    }
}