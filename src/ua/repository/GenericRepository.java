package ua.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

// Припускаємо, що IdentityExtractor існує (як функціональний інтерфейс)

public class GenericRepository<T> {

    private final Map<String, T> storage;
    private final IdentityExtractor<T> identityExtractor;

    // !!! ВИПРАВЛЕНО: Змінено на protected, щоб дочірні класи (UserRepository/WorkoutRepository) мали доступ !!!
    protected final Logger LOGGER;

    public GenericRepository(IdentityExtractor<T> identityExtractor, Class<T> entityClass) {
        this.storage = new ConcurrentHashMap<>();
        this.identityExtractor = identityExtractor;
        this.LOGGER = Logger.getLogger(GenericRepository.class.getName() + "-" + entityClass.getSimpleName());
        LOGGER.log(Level.INFO, "Створено репозиторій для типу: {0}", entityClass.getSimpleName());
    }

    public boolean add(T entity) {
        String id = identityExtractor.extract(entity);

        if (storage.containsKey(id)) {
            LOGGER.log(Level.WARNING, "Спроба додати дублікат: ID={0}", id);
            return false;
        }

        storage.put(id, entity);
        LOGGER.log(Level.INFO, "Додано об'єкт з ID={0}", id);
        return true;
    }

    public boolean removeByIdentity(String id) {
        T removed = storage.remove(id);
        if (removed != null) {
            LOGGER.log(Level.INFO, "Видалено об'єкт з ID={0}", id);
            return true;
        }
        LOGGER.log(Level.WARNING, "Спроба видалити неіснуючий об'єкт з ID={0}", id);
        return false;
    }

    // МАЄ БУТИ PUBLIC, щоб до нього можна було звертатися через stream() у дочірніх класах
    public List<T> getAll() {
        LOGGER.log(Level.INFO, "Отримано всі {0} елементів.", storage.size());
        return new ArrayList<>(storage.values());
    }

    public Optional<T> findByIdentity(String id) {
        Optional<T> result = Optional.ofNullable(storage.get(id));

        if (result.isPresent()) {
            LOGGER.log(Level.INFO, "Знайдено об'єкт з ID={0}", id);
        } else {
            LOGGER.log(Level.WARNING, "Об'єкт з ID={0} не знайдено.", id);
        }
        return result;
    }

    public int size() {
        return storage.size();
    }

    // --- МЕТОДИ СОРТУВАННЯ (ЛР 5) ---

    public List<T> sort(Comparator<T> comparator) {
        List<T> list = new ArrayList<>(storage.values());
        list.sort(comparator);
        LOGGER.log(Level.INFO, "Відсортовано {0} елементів за спеціальним Comparator.", list.size());
        return list;
    }

    @SuppressWarnings("unchecked")
    public List<T> sortDefault(String order) {
        List<T> list = new ArrayList<>(storage.values());

        Comparator<T> defaultComparator = (Comparator<T>) Comparator.naturalOrder();

        if (order.equalsIgnoreCase("DESC")) {
            list.sort(defaultComparator.reversed());
            LOGGER.log(Level.INFO, "Відсортовано {0} елементів у DESC порядку (Comparable).", list.size());
        } else {
            list.sort(defaultComparator);
            LOGGER.log(Level.INFO, "Відсортовано {0} елементів у ASC порядку (Comparable).", list.size());
        }
        return list;
    }

    public List<T> sortByIdentity(String order) {
        Comparator<T> identityComparator = Comparator.comparing(identityExtractor::extract);

        if (order.equalsIgnoreCase("DESC")) {
            identityComparator = identityComparator.reversed();
        }

        List<T> list = new ArrayList<>(storage.values());
        list.sort(identityComparator);

        LOGGER.log(Level.INFO, "Відсортовано {0} елементів за Identity ({1}С).", new Object[]{list.size(), order});
        return list;
    }
}