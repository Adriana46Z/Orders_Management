package org.example.DataAccess;

import java.lang.reflect.Field;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Reflection {
    private static final Logger LOGGER = Logger.getLogger(Reflection.class.getName());

    public static <T> T createObjectFromResultSet(Class<T> type, ResultSet resultSet) throws SQLException {
        try {
            T instance = type.getDeclaredConstructor().newInstance();
            Field[] fields = type.getDeclaredFields();

            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();
                try {
                    setFieldValueFromResultSet(instance, field, resultSet, fieldName);
                } catch (SQLException e) {
                    LOGGER.log(Level.FINE, "Field " + fieldName + " not found in ResultSet - skipping");
                }
            }
            return instance;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error creating object of type " + type.getName(), e);
            throw new SQLException("Error creating object", e);
        }
    }

    private static <T> void setFieldValueFromResultSet(T instance, Field field, ResultSet resultSet, String fieldName)
            throws SQLException, IllegalAccessException {
        Object value = resultSet.getObject(fieldName);
        if (value != null) {
            Class<?> fieldType = field.getType();

            if (fieldType == int.class || fieldType == Integer.class) {
                field.set(instance, resultSet.getInt(fieldName));
            } else if (fieldType == double.class || fieldType == Double.class) {
                field.set(instance, resultSet.getDouble(fieldName));
            } else if (fieldType == long.class || fieldType == Long.class) {
                field.set(instance, resultSet.getLong(fieldName));
            } else if (fieldType == boolean.class || fieldType == Boolean.class) {
                field.set(instance, resultSet.getBoolean(fieldName));
            } else if (fieldType == Date.class) {
                field.set(instance, resultSet.getDate(fieldName));
            } else if (fieldType == String.class) {
                field.set(instance, resultSet.getString(fieldName));
            } else {
                field.set(instance, value);
            }
        }
    }

    public static <T> String generateInsertQuery(Class<T> type, String tableName) {
        StringBuilder columns = new StringBuilder();
        StringBuilder values = new StringBuilder();
        boolean isFirst = true;

        for (Field field : type.getDeclaredFields()) {
            field.setAccessible(true);
            String fieldName = field.getName();

            if (!"id".equalsIgnoreCase(fieldName)) {
                if (!isFirst) {
                    columns.append(", ");
                    values.append(", ");
                }
                columns.append(fieldName);
                values.append("?");
                isFirst = false;
            }
        }

        return "INSERT INTO " + tableName + " (" + columns + ") VALUES (" + values + ")";
    }

    public static <T> String generateUpdateQuery(Class<T> type, String tableName) {
        StringBuilder query = new StringBuilder("UPDATE " + tableName + " SET ");
        boolean isFirst = true;

        for (Field field : type.getDeclaredFields()) {
            field.setAccessible(true);
            String fieldName = field.getName();

            if (!"id".equalsIgnoreCase(fieldName)) {
                if (!isFirst) {
                    query.append(", ");
                }
                query.append(fieldName).append(" = ?");
                isFirst = false;
            }
        }

        query.append(" WHERE id = ?");
        return query.toString();
    }

    public static <T> int getIdFromObject(T object) throws IllegalArgumentException {
        try {
            Field idField = object.getClass().getDeclaredField("id");
            idField.setAccessible(true);
            Object value = idField.get(object);
            if (value instanceof Number) {
                return ((Number) value).intValue();
            }
            throw new IllegalArgumentException("ID field is not a number");
        } catch (Exception e) {
            throw new IllegalArgumentException("Object does not have an accessible 'id' field", e);
        }
    }

    public static <T> void setInsertParameters(PreparedStatement statement, T object) throws SQLException {
        int paramIndex = 1;
        Field[] fields = object.getClass().getDeclaredFields();

        try {
            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();

                if (!"id".equalsIgnoreCase(fieldName)) {
                    Object value = field.get(object);
                    statement.setObject(paramIndex++, value);
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error setting insert parameters for " + object.getClass().getName(), e);
        }
    }

    public static <T> void setUpdateParameters(PreparedStatement statement, T object) throws SQLException {
        int paramIndex = 1;
        Field[] fields = object.getClass().getDeclaredFields();

        try {
            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();

                if (!"id".equalsIgnoreCase(fieldName)) {
                    Object value = field.get(object);
                    statement.setObject(paramIndex++, value);
                }
            }
            Field idField = object.getClass().getDeclaredField("id");
            idField.setAccessible(true);
            statement.setObject(paramIndex, idField.get(object));
        } catch (Exception e) {
            throw new SQLException("Error setting update parameters for " + object.getClass().getName(), e);
        }
    }
}