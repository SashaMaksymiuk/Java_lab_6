package ua.test;

import ua.app.Intensity;
import ua.app.User;
import ua.app.Workout;
import ua.repository.UserRepository;
import ua.repository.WorkoutRepository;

import java.util.List;

public class SortingTest {

    public static void runTests() {
        System.out.println("\n--- Запуск тестів сортування ---");
        try {
            testUserSorting();
            testWorkoutSorting();
        } catch (AssertionError e) {
            System.err.println("ПОМИЛКА ТЕСТУВАННЯ: " + e.getMessage());
        }
        System.out.println("--- Тести сортування завершено ---\n");
    }

    private static void testUserSorting() {
        UserRepository repo = new UserRepository();

        // Прізвища: Коваль, Зайцев, Іванов
        repo.add(new User("U1", "Іван", "Іванов", "b@test.ua"));
        repo.add(new User("U2", "Марія", "Коваль", "a@test.ua"));
        repo.add(new User("U3", "Олег", "Зайцев", "c@test.ua"));

        // 1. Тест: Comparable (За прізвищем - ASC)
        List<User> byLastName = repo.sortByLastName("ASC");
        assert byLastName.get(0).lastName().equals("Зайцев") : "[FAIL] Comparable (Прізвище): Зайцев має бути першим.";
        System.out.println("[PASS] Сортування Comparable (Прізвище): ОК.");

        // 2. Тест: Method Reference (За ім'ям - DESC)
        List<User> byFirstNameDesc = repo.sortByFirstName("DESC");
        assert byFirstNameDesc.get(0).firstName().equals("Олег") : "[FAIL] Method Ref (Ім'я): Олег має бути першим.";
        System.out.println("[PASS] Сортування Method Reference (Ім'я): ОК.");

        // 3. Тест: Lambda Expression (За Email - ASC)
        List<User> byEmail = repo.sortByEmail("ASC");
        assert byEmail.get(0).email().equals("a@test.ua") : "[FAIL] Lambda (Email): Email a@test.ua має бути першим.";
        System.out.println("[PASS] Сортування Lambda (Email): ОК.");
    }

    private static void testWorkoutSorting() {
        WorkoutRepository repo = new WorkoutRepository();

        // Duration: 60, 30, 90
        repo.add(new Workout("Йога", 60, Intensity.LOW));
        repo.add(new Workout("Пробіжка", 30, Intensity.HIGH));
        repo.add(new Workout("Вело", 90, Intensity.MEDIUM));

        // 1. Тест: Comparable (За тривалістю - DESC)
        List<Workout> byDurationDesc = repo.sortByDuration("DESC");
        assert byDurationDesc.get(0).durationMinutes() == 90 : "[FAIL] Comparable (Тривалість): 90 хв має бути першим.";
        System.out.println("[PASS] Сортування Comparable (Тривалість): ОК.");

        // 2. Тест: Lambda Expression (За Intensity - ASC: LOW < MEDIUM < HIGH)
        List<Workout> byIntensity = repo.sortByIntensity("ASC");
        assert byIntensity.get(0).intensity() == Intensity.LOW : "[FAIL] Lambda (Intensity): LOW має бути першим.";
        System.out.println("[PASS] Сортування Lambda (Intensity): ОК.");
    }
}