package ua.test;

import ua.app.Intensity;
import ua.app.User;
import ua.app.Workout;
import ua.repository.GenericRepository;

public class RepositoryTest {

    public static void runTests() {
        System.out.println("--- Запуск тестів репозиторію ---");
        testUserRepository();
        testWorkoutRepository();
        System.out.println("--- Тести репозиторію завершено ---");
    }

    private static void testUserRepository() {
        // 1. Ініціалізація репозиторію для User. Використовуємо лямбда-вираз для IdentityExtractor.
        // Identity: internalId()
        GenericRepository<User> userRepository = new GenericRepository<>(User::internalId, User.class);

        User u1 = new User("UID1", "Alice", "Smith", "a@test.ua");
        User u2 = new User("UID2", "Bob", "Johnson", "b@test.ua");
        User u1Duplicate = new User("UID1", "Alice", "Smith", "a@test.ua");

        // Тест 1: Додавання та розмір
        assert userRepository.add(u1) : "[FAIL] Додавання u1";
        assert userRepository.add(u2) : "[FAIL] Додавання u2";
        assert userRepository.size() == 2 : "[FAIL] Розмір після додавання";
        System.out.println("[PASS] Додавання: 2 об'єкти успішно додано.");

        // Тест 2: Дублікати
        assert !userRepository.add(u1Duplicate) : "[FAIL] Дублікат був доданий";
        assert userRepository.size() == 2 : "[FAIL] Розмір після дубліката";
        System.out.println("[PASS] Дублікати: Дублікат проігноровано.");

        // Тест 3: Пошук
        assert userRepository.findByIdentity("UID2").isPresent() : "[FAIL] Пошук UID2";
        assert userRepository.findByIdentity("UID_NON").isEmpty() : "[FAIL] Пошук неіснуючого ID";
        System.out.println("[PASS] Пошук: UID2 знайдено, неіснуючий ID не знайдено.");

        // Тест 4: Видалення
        assert userRepository.removeByIdentity("UID1") : "[FAIL] Видалення UID1";
        assert userRepository.size() == 1 : "[FAIL] Розмір після видалення";
        System.out.println("[PASS] Видалення: UID1 успішно видалено.");
    }

    private static void testWorkoutRepository() {
        // Ініціалізація репозиторію для Workout. Identity: title()
        GenericRepository<Workout> workoutRepository = new GenericRepository<>(Workout::title, Workout.class);

        Workout w1 = new Workout("Cardio", 45, Intensity.HIGH);
        Workout w2 = new Workout("Yoga", 60, Intensity.LOW);

        workoutRepository.add(w1);
        workoutRepository.add(w2);

        // Тест 5: Отримання всіх
        assert workoutRepository.getAll().size() == 2 : "[FAIL] Отримання всіх";
        System.out.println("[PASS] Колекції: getAll() повернув 2 елементи.");
    }
}