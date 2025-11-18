package ua.app;


import ua.util.Utils;
import java.util.logging.Level;
import java.util.logging.Logger;

// Додано Comparable: сортування за замовчуванням буде за прізвищем (lastName)
public record User(String internalId, String firstName, String lastName, String email) implements Comparable<User> {

    private static final Logger LOGGER = Logger.getLogger(User.class.getName());

    public User {
        if (internalId == null || internalId.trim().isEmpty()) {
            throw new IllegalArgumentException("Internal ID не може бути порожнім.");
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я не може бути порожнім.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Некоректний формат email.");
        }

        // Якщо використовуєте Utils, розкоментуйте:
        firstName = Utils.formatName(firstName);
        lastName = Utils.formatName(lastName);

        LOGGER.log(Level.INFO, "Створено User: {0}", firstName);
    }

    /**
     * Реалізація Comparable: сортуємо за прізвищем (lastName) як основним критерієм.
     */
    @Override
    public int compareTo(User other) {
        return this.lastName.compareTo(other.lastName);
    }
}