package ua;

import ua.app.Intensity;
import ua.app.User;
import ua.app.Workout;
import ua.repository.UserRepository;
import ua.repository.WorkoutRepository;
import ua.service.DataFileProcessor;
import ua.test.WorkoutTest;
import ua.test.SortingTest;
import ua.test.StreamApiTest; // <--- ДОДАНО

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    private static final String TEST_FILE_PATH = "workout_data.csv";
    // Збільшуємо обсяг для кращої демонстрації parallelStream
    private static final int PARALLEL_STREAM_SIZE = 1_000_000;

    public static void main(String[] args) {

        // Запуск тестів з ЛР 1-5
        setupTestDataFile();
        WorkoutTest.runTests();
        // Якщо існує: RepositoryTest.runTests();
        SortingTest.runTests();

        // --- БЛОК ЛР 6: Stream API ---
        System.out.println("\n=============================================");
        System.out.println("--- ЛР 6: Stream API ---");

        // 1. Запуск тестів Stream API
        StreamApiTest.runTests();

        // 2. Демонстрація Stream API
        UserRepository userRepository = new UserRepository();
        WorkoutRepository workoutRepository = new WorkoutRepository();

        // Додаємо дані для демонстрації пошуку
        userRepository.add(new User("S1", "Сергій", "Коваль", "serhii@global.net"));
        userRepository.add(new User("S2", "Ірина", "Петренко", "ira@global.net"));
        userRepository.add(new User("S3", "Микола", "Ковальчук", "mykola@local.org"));
        workoutRepository.add(new Workout("Силове тренування", 75, Intensity.HIGH));
        workoutRepository.add(new Workout("Легкий біг", 15, Intensity.LOW));
        workoutRepository.add(new Workout("Кругове", 40, Intensity.MEDIUM));

        System.out.println("\n--- Демонстрація Stream API методів ---");

        // ******************************************************
        // Демо: filter
        // ******************************************************
        List<User> kovals = userRepository.findByLastNameContaining("Коваль");
        System.out.println("\n[Пошук - Filter] Прізвище містить 'Коваль':");
        kovals.forEach(u -> System.out.println("-> " + u.firstName() + " " + u.lastName()));

        List<Workout> longWorkouts = workoutRepository.findByDurationRange(40, 100);
        System.out.println("\n[Пошук - Filter] Тривалість 40+ хв:");
        longWorkouts.forEach(w -> System.out.println("-> " + w.title() + " (" + w.durationMinutes() + " хв)"));

        // ******************************************************
        // Демо: reduce, map, forEach
        // ******************************************************
        // reduce/map
        double totalCal = workoutRepository.calculateTotalCaloriesBurned();
        System.out.printf("\n[Агрегація - Reduce/Map] Загальна спалена калорійність: %.2f кал.\n", totalCal);

        // forEach/map
        workoutRepository.printAllTitles();

        // 3. Порівняння продуктивності Stream vs ParallelStream
        System.out.println("\n--- Порівняння Sequential Stream vs Parallel Stream ---");
        compareStreamPerformance(PARALLEL_STREAM_SIZE);

        System.out.println("\n--- Обробка файлу (з ЛР 3) ---");
        DataFileProcessor processor = new DataFileProcessor();
        // Примітка: якщо клас DataFileProcessor.java відсутній або вимкнений, розкоментуйте:
        // processor.processWorkoutData(TEST_FILE_PATH);

        LOGGER.log(Level.INFO, "Програма завершила роботу.");
    }

    /**
     * Порівнює час виконання послідовного та паралельного стрімів.
     */
    private static void compareStreamPerformance(int size) {
        // Створюємо масив int для тестування (великий обсяг)
        int[] data = IntStream.range(0, size).toArray();
        System.out.println("Тестування на обсязі: " + size + " елементів.");

        // 1. Послідовний Stream (stream())
        long startTime = System.nanoTime();
        // Тут виконуємо просту операцію, щоб час був помітний (наприклад, сума)
        long sequentialSum = IntStream.of(data).sum();
        long sequentialTime = System.nanoTime() - startTime;

        // 2. Паралельний Stream (parallelStream())
        startTime = System.nanoTime();
        long parallelSum = IntStream.of(data).parallel().sum();
        long parallelTime = System.nanoTime() - startTime;

        // Вивід результатів
        System.out.println("Контрольна сума: " + sequentialSum);
        System.out.printf("1. Sequential Stream Time: %d мс\n", sequentialTime / 1_000_000);
        System.out.printf("2. Parallel Stream Time:   %d мс\n", parallelTime / 1_000_000);

        if (sequentialTime > parallelTime) {
            System.out.println("-> Висновок: Parallel Stream виявився швидшим, що очікувано для великих обсягів даних.");
        } else {
            System.out.println("-> Висновок: Sequential Stream виявився швидшим (може бути через накладні витрати на розпаралелювання для даної операції).");
        }
    }

    private static void setupTestDataFile() {
        // ... (метод залишаємо як був)
        String data = """
                Біг;30;HIGH
                Плавання;45;MEDIUM
                Розтяжка;20;LOW
                """;
        try (java.io.FileWriter fw = new java.io.FileWriter(TEST_FILE_PATH)) {
            fw.write(data);
            LOGGER.log(Level.INFO, "Успішно створено тестовий файл.");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Не вдалося створити тестовий файл: {0}", e.getMessage());
        }
    }
}