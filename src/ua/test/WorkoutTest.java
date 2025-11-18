package ua.test;

import ua.app.Intensity;
import ua.app.Workout;

public class WorkoutTest {

    public static void runTests() {
        System.out.println("--- Запуск базових тестів ---");
        testCorrectObjectCreation();
        testInvalidDataExceptionHandling();
        testBusinessLogic();
        System.out.println("--- Тестування завершено ---\n");
    }

    private static void testCorrectObjectCreation() {
        try {
            Workout w = new Workout("Біг", 30, Intensity.MEDIUM);
            System.out.println("[PASS] Тест створення об'єкта.");
        } catch (Exception e) {
            System.err.println("[FAIL] Тест створення об'єкта: " + e.getMessage());
        }
    }

    private static void testInvalidDataExceptionHandling() {
        // Сценарій 1: Некоректна тривалість (спрацьовує валідація в конструкторі)
        try {
            new Workout("Ходьба", 0, Intensity.LOW);
            System.err.println("[FAIL] Очікувалася IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Тест валідації duration <= 0: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("[FAIL] Невірний тип виключення.");
        }
    }

    private static void testBusinessLogic() {
        // Тест на коректність Switch Expression
        Workout w = new Workout("Кардіо", 40, Intensity.HIGH);
        double expectedCalories = 40 * 5.0 * 2.0; // 400 ккал

        if (w.calculateCaloriesBurned() == expectedCalories) {
            System.out.println("[PASS] Тест логіки (Calories): Коректно.");
        } else {
            System.err.println("[FAIL] Тест логіки (Calories): Некоректний результат.");
        }
    }
}