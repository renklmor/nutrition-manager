package ch.zhaw.it.pm3.nutritionmanager.dao;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Implementation of {@link JsonDao} using the Jackson ObjectMapper.
 */
public class JsonAccessor implements JsonDao {

    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * Saves an object as JSON to the given path.
     *
     * @param path   target file path
     * @param object object to serialize
     * @param <T>    object type
     * @throws IOException if writing fails
     */
    @Override
    public <T> void save(String path, T object) throws IOException {
        File file = new File(path);

        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            if (!parent.mkdirs()) {
                throw new IOException("Could not create directories for path: " + path);
            }
        }

        mapper.writerWithDefaultPrettyPrinter().writeValue(file, object);
    }


    /**
     * Loads an object from JSON by type.
     *
     * @param path file path
     * @param type expected class type
     * @param <T>  object type
     * @return deserialized object
     * @throws IOException if reading fails
     */
    @Override
    public <T> T load(String path, Class<T> type) throws IOException {
        return mapper.readValue(new File(path), type);
    }

    /**
     * Loads an object using a TypeReference (supports generics).
     *
     * @param path    JSON file path
     * @param typeRef type reference (e.g. List&lt;Ingredient&gt;)
     * @param <T>     returned type
     * @return deserialized object
     * @throws IOException if reading fails
     */
    @Override
    public <T> T load(String path, TypeReference<T> typeRef) throws IOException {
        return mapper.readValue(new File(path), typeRef);
    }
}
