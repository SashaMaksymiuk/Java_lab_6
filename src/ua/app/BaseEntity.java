package ua.app;

// Класичний клас (НЕ record)
public class BaseEntity {

    // protected поле
    protected String internalId;

    // Поле, яке використовується для демонстрації
    private String entityName;

    // Публічний конструктор
    public BaseEntity(String internalId, String entityName) {
        if (internalId == null || internalId.trim().isEmpty()) {
            throw new IllegalArgumentException("Internal ID cannot be empty.");
        }
        this.internalId = internalId;
        this.entityName = entityName;
    }

    // protected метод
    protected String getInternalIdForChild() {
        return "ID: " + internalId;
    }

    @Override
    public String toString() {
        return "BaseEntity{" +
                "internalId='" + internalId + '\'' +
                ", entityName='" + entityName + '\'' +
                '}';
    }
}