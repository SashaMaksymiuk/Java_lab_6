package ua.repository;

/**
 * Функціональний інтерфейс для вилучення унікального ідентифікатора
 * (Identity) з об'єкта заданого типу T.
 * * Використовується Generics <T>.
 */
@FunctionalInterface
public interface IdentityExtractor<T> {

    /**
     * @param entity Об'єкт, з якого потрібно отримати ідентифікатор.
     * @return Унікальний строковий ідентифікатор.
     */
    String extract(T entity);
}