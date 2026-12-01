package ch.zhaw.it.pm3.nutritionmanager.dao;

import java.io.IOException;

import com.fasterxml.jackson.core.type.TypeReference;

/**
 * An Interface for JSON-based persistence operations.
 */
public interface JsonDao {

    /**
     * Saves an object to a JSON file.
     *
     * @param path   file path
     * @param object object to serialize
     * @param <T>    type of object
     * @throws IOException if writing fails
     */
    <T> void save(String path, T object) throws IOException;

    /**
     * Loads an object from JSON using its class type.
     *
     * @param path file path
     * @param type class of expected type
     * @param <T>  type of object
     * @return deserialized object
     * @throws IOException if reading fails
     */
    <T> T load(String path, Class<T> type) throws IOException;

    /**
     * Loads an object from JSON using generics.
     *
     * @param path    JSON path
     * @param typeRef type reference for generics
     * @param <T>     returned type
     * @return deserialized object
     * @throws IOException if reading fails
     */
    <T> T load(String path, TypeReference<T> typeRef) throws IOException;
}
