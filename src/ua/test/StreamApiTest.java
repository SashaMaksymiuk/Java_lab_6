package ua.test;

import ua.app.Intensity;
import ua.app.User;
import ua.app.Workout;
import ua.repository.UserRepository;
import ua.repository.WorkoutRepository;
import java.util.List;

public class StreamApiTest {

    public static void runTests() {
        System.out.println("\n--- Запуск тестів Stream API (ЛР 6) ---");
        try {
            testUserFilters();
            testWorkoutFilters();
            testWorkoutReduce();
        } catch (AssertionError e) {
            System.err.println("ПОМИЛКА ТЕСТУВАННЯ Stream API: " + e.getMessage());
        }
        System.out.println("--- Тести Stream API завершено ---\n");
    }

    private static void setupUsers(UserRepository repo) {
        repo.add(new User("U1", "Іван", "Петров", "ivan@mail.com"));
        repo.add(new User("U2", "Олег", "Петренко", "oleg@test.ua"));
        repo.add(new User("U3", "Марія", "Смирнова", "mariia@mail.com"));
        repo.add(new User("U4", "Андрій", "Сидоренко", "andriy@test.ua"));
    }

    private static void setupWorkouts(WorkoutRepository repo) {
        // Калорії (для перевірки reduce):
        // 40 хв, LOW (Коеф 1.0) -> 200 кал
        // 60 хв, HIGH (Коеф 2.0) -> 600 кал
        // 90 хв, MEDIUM (Коеф 1.5) -> 675 кал
        // 20 хв, LOW (Коеф 1.0) -> 100 кал
        repo.add(new Workout("Йога", 40, Intensity.LOW));
        repo.add(new Workout("Біг", 60, Intensity.HIGH));
        repo.add(new Workout("Вело", 90, Intensity.MEDIUM));
        repo.add(new Workout("Розтяжка", 20, Intensity.LOW));
    }

    private static void testUserFilters() {
        UserRepository repo = new UserRepository();
        setupUsers(repo);

        // 1. Пошук за частиною прізвища (filter)
        List<User> petrUsers = repo.findByLastNameContaining("петр");
        assert petrUsers.size() == 2 : "[FAIL] Фільтр прізвища: Очікувалося 2 користувачі.";
        System.out.println("[PASS] Фільтр User за прізвищем (filter): ОК.");

        // 2. Пошук за доменом (filter)
        List<User> mailUsers = repo.findByEmailDomain("mail.com");
        assert mailUsers.size() == 2 : "[FAIL] Фільтр домену: Очікувалося 2 користувачі.";
        System.out.println("[PASS] Фільтр User за доменом (filter): ОК.");
    }

    private static void testWorkoutFilters() {
        WorkoutRepository repo = new WorkoutRepository();
        setupWorkouts(repo);

        // 1. Пошук за діапазоном тривалості (filter)
        List<Workout> longWorkouts = repo.findByDurationRange(50, 100);
        assert longWorkouts.size() == 2 : "[FAIL] Фільтр діапазону: Очікувалося 2 тренування (Біг, Вело).";
        System.out.println("[PASS] Фільтр Workout за діапазоном (filter): ОК.");

        // 2. Пошук за інтенсивністю (filter)
        List<Workout> lowIntensity = repo.findByIntensity(Intensity.LOW);
        assert lowIntensity.size() == 2 : "[FAIL] Фільтр інтенсивності: Очікувалося 2 тренування (Йога, Розтяжка).";
        System.out.println("[PASS] Фільтр Workout за інтенсивністю (filter): ОК.");
    }

    private static void testWorkoutReduce() {
        WorkoutRepository repo = new WorkoutRepository();
        setupWorkouts(repo);

        // 200 + 600 + 675 + 100 = 1575
        double totalCalories = repo.calculateTotalCaloriesBurned();
        assert Math.abs(totalCalories - 1575.0) < 0.001 : "[FAIL] Reduce: Загальні калорії мають бути 1575.0, а отримано " + totalCalories;
        System.out.println("[PASS] Reduce: Обчислення загальних калорій (map + reduce): ОК.");
    }
}