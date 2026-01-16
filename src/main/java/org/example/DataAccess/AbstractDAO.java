package org.example.DataAccess;

import org.example.Connection.ConnectionFactory;

import java.lang.reflect.Field;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class AbstractDAO<T> {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDAO.class.getName());
    private final Class<T> type;
    private final String tableName;

    @SuppressWarnings("unchecked")
    public AbstractDAO(Class<T> type) {
        this.type = type;
        this.tableName = type.getSimpleName().toLowerCase();
    }

    protected T createObject(ResultSet resultSet) throws SQLException {
        return Reflection.createObjectFromResultSet(type, resultSet);
    }

    protected List<T> createObjects(ResultSet resultSet) {
        List<T> list = new ArrayList<>();
        try {
            while (resultSet.next()) {
                T instance = createObject(resultSet);
                if (instance != null) {
                    list.add(instance);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ": Error creating objects from ResultSet", e);
        }
        return list;
    }

    protected String generateInsertQuery() {
        return Reflection.generateInsertQuery(type, tableName);
    }

    protected String generateUpdateQuery() {
        return Reflection.generateUpdateQuery(type, tableName);
    }

    protected int getIdFromObject(T object) {
        return Reflection.getIdFromObject(object);
    }

    public List<T> findAll() {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = "SELECT * FROM " + tableName;
            statement = connection.prepareStatement(query);
            resultSet = statement.executeQuery();
            return createObjects(resultSet);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ": Error finding all objects", e);
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return new ArrayList<>();
    }

    public T findById(int id) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = "SELECT * FROM " + tableName + " WHERE id = ?";
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            resultSet = statement.executeQuery();

            List<T> objects = createObjects(resultSet);
            return objects.isEmpty() ? null : objects.get(0);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ": Error finding object by ID " + id, e);
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return null;
    }

    public T insert(T object) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet generatedKeys = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = generateInsertQuery();
            statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            Reflection.setInsertParameters(statement, object);

            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating object failed, no rows affected.");
            }

            generatedKeys = statement.getGeneratedKeys();
            if (generatedKeys.next()) {
                Field idField = type.getDeclaredField("id");
                idField.setAccessible(true);
                idField.set(object, generatedKeys.getInt(1));
            } else {
                throw new SQLException("Creating object failed, no ID obtained.");
            }

            return object;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, type.getName() + ": Error inserting object", e);
        } finally {
            ConnectionFactory.close(generatedKeys);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return null;
    }

    public T update(T object) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = generateUpdateQuery();
            statement = connection.prepareStatement(query);

            Reflection.setUpdateParameters(statement, object);

            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Updating object failed, no rows affected.");
            }

            return object;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, type.getName() + ": Error updating object", e);
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return null;
    }

    public boolean delete(int id) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = "DELETE FROM " + tableName + " WHERE id = ?";
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ": Error deleting object with ID " + id, e);
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return false;
    }
}