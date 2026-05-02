package com.library.exception;

/**
 * Custom exception thrown when a requested entity is not found in the database.
 * Using a specific exception type (rather than raw RuntimeException) allows
 * controllers and the global handler to respond precisely.
 */
public class EntityNotFoundException extends RuntimeException {

    private final String entityType;
    private final Object entityId;

    public EntityNotFoundException(String entityType, Object entityId) {
        super(entityType + " not found with id: " + entityId);
        this.entityType = entityType;
        this.entityId = entityId;
    }

    public EntityNotFoundException(String message) {
        super(message);
        this.entityType = "Entity";
        this.entityId = null;
    }

    public String getEntityType() { return entityType; }
    public Object getEntityId()   { return entityId; }
}
