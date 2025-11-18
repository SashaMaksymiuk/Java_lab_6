package ua.repository;

import ua.app.User;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.stream.Collectors;

/**
 * Специфічний репозиторій для User, що додає методи сортування та пошуку (ЛР 6).
 */
public class UserRepository extends GenericRepository<User> {

    public UserRepository() {
        // Identity: internalId()
        super(User::internalId, User.class);
    }

    // --- ІСНУЮЧІ МЕТОДИ СОРТУВАННЯ (ЛР 5) ---
    public List<User> sortByLastName(String order) {
        return super.sortDefault(order);
    }

    public List<User> sortByFirstName(String order) {
        Comparator<User> comparator = Comparator.comparing(User::firstName);
        if (order.equalsIgnoreCase("DESC")) {
            comparator = comparator.reversed();
        }
        return super.sort(comparator);
    }

    public List<User> sortByEmail(String order) {
        Comparator<User> comparator = (u1, u2) -> u1.email().compareTo(u2.email());
        if (order.equalsIgnoreCase("DESC")) {
            comparator = comparator.reversed();
        }
        return super.sort(comparator);
    }

    // --- МЕТОДИ ПОШУКУ (ЛР 6: Stream API) ---

    /**
     * Пошук користувачів за частиною прізвища (регістронезалежний).
     * Використання: filter (пошук).
     */
    public List<User> findByLastNameContaining(String partialLastName) {
        LOGGER.log(Level.INFO, "Пошук користувачів за прізвищем, що містить: {0}", partialLastName);

        String lowerCaseSearch = partialLastName.toLowerCase();

        List<User> results = getAll().stream()
                // Фільтруємо за частиною прізвища (регістронезалежно)
                .filter(u -> u.lastName().toLowerCase().contains(lowerCaseSearch))
                // Термінальна операція: Collect
                .collect(Collectors.toList());

        LOGGER.log(Level.INFO, "Знайдено {0} користувачів.", results.size());
        return results;
    }

    /**
     * Пошук користувачів за доменом електронної пошти.
     * Використання: filter (пошук).
     */
    public List<User> findByEmailDomain(String domain) {
        LOGGER.log(Level.INFO, "Пошук користувачів за доменом: {0}", domain);

        List<User> results = getAll().stream()
                // Фільтруємо за закінченням email
                .filter(u -> u.email().endsWith(domain))
                .collect(Collectors.toList());

        LOGGER.log(Level.INFO, "Знайдено {0} користувачів.", results.size());
        return results;
    }
}