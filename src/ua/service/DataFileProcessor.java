package ua.service;

import ua.app.Intensity;
import ua.app.Workout;
import ua.exception.InvalidDataException;

import java.io.BufferedReader;
import java.io.FileReader;
// Видалили FileNotFoundException, оскільки він покривається IOException
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DataFileProcessor {

    private static final Logger LOGGER = Logger.getLogger(DataFileProcessor.class.getName());

    /**
     * Зчитує дані тренувань з CSV-файлу.
     */
    public List<Workout> processWorkoutData(String filePath) {
        List<Workout> workouts = new ArrayList<>();
        int lineNumber = 0;

        // try-with-resources: автоматично закриває ресурс
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;

                try {
                    Workout workout = parseWorkoutLine(line);
                    workouts.add(workout);
                    LOGGER.log(Level.INFO, "Успішно оброблено рядок {0}", lineNumber);

                } catch (InvalidDataException e) {
                    // Обробка власного виключення (InvalidDataException)
                    LOGGER.log(Level.WARNING,
                            "Некоректні дані в рядку {0}. Помилка: {1}",
                            new Object[]{lineNumber, e.getMessage()});

                } catch (IllegalArgumentException e) {
                    // Обробка логічних помилок (наприклад, duration <= 0)
                    LOGGER.log(Level.WARNING,
                            "Помилка валідації Workout в рядку {0}. Помилка: {1}",
                            new Object[]{lineNumber, e.getMessage()});
                }
            }

            // ВИПРАВЛЕННЯ: Залишаємо лише IOException, який покриває FileNotFoundException
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Критична помилка при роботі з файлом: {0}", filePath);
            System.err.println("Помилка: Не вдалося прочитати файл. " + e.getMessage());
        }

        return workouts;
    }

    private Workout parseWorkoutLine(String line) throws InvalidDataException {
        // Формат: Title;DurationMinutes;Intensity
        String[] parts = line.split(";");

        if (parts.length != 3) {
            throw new InvalidDataException("Некоректна кількість полів. Очікується 3, знайдено " + parts.length);
        }

        try {
            String title = parts[0].trim();
            int duration = Integer.parseInt(parts[1].trim());
            Intensity intensity = Intensity.valueOf(parts[2].trim().toUpperCase());

            return new Workout(title, duration, intensity);

        } catch (NumberFormatException e) {
            throw new InvalidDataException("Некоректний формат числа для тривалості.", e);
        } catch (IllegalArgumentException e) {
            // Виключення, якщо Enum.valueOf не знайде відповідне значення
            throw new InvalidDataException("Некоректне значення інтенсивності. Очікується LOW/MEDIUM/HIGH/EXTREME.", e);
        }
    }
}