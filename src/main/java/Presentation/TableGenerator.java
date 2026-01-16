package Presentation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import java.util.List;

/**
 * Utility class that create tables using reflection techniques
 */
public class TableGenerator {

    /**
     * Generate table model for a list of objects using reflection
     * @param objects list of objects for which table is generated
     * @param <T> the type of the objects of the list
     * @return model for the generated table
     * @throws IllegalArgumentException if list is null or empty
     */
    public static <T> DefaultTableModel generateTableModel(List<T> objects) throws IllegalArgumentException {
        if (objects == null || objects.isEmpty()) {
            throw new IllegalArgumentException("Lista de obiecte nu poate fi nula sau goala!");
        }

        Class<?> clazz = objects.get(0).getClass();

        Field[] fields = clazz.getDeclaredFields();


        String[] columnNames = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            columnNames[i] = capitalizeFirstLetter(fields[i].getName());
        }


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);


        for (T object : objects) {
            Object[] rowData = new Object[fields.length];

            for (int i = 0; i < fields.length; i++) {
                Field field = fields[i];
                field.setAccessible(true);

                try {
                    rowData[i] = field.get(object);
                } catch (IllegalAccessException e) {
                    rowData[i] = null;
                }
            }

            model.addRow(rowData);
        }

        return model;
    }

    /**
     * Update JTable with datas of the list using reflections
     * @param table table of updated
     * @param objects list of objects used for update
     * @param <T> type of the objects of the list
     */
    public static <T> void updateTable(JTable table, List<T> objects) {
        DefaultTableModel model = generateTableModel(objects);
        table.setModel(model);
    }

    /**
     * Capitalize first letter
     * @param input string for process
     * @return string with the first letter capitalized
     */
    private static String capitalizeFirstLetter(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return input.substring(0, 1).toUpperCase() + input.substring(1);
    }
}