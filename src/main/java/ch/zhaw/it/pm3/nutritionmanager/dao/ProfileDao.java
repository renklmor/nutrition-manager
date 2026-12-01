package ch.zhaw.it.pm3.nutritionmanager.dao;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import ch.zhaw.it.pm3.nutritionmanager.model.Profile;

/**
 * DAO for loading and saving {@link Profile} data.
 */
public class ProfileDao {

    private final JsonAccessor json = new JsonAccessor();
    // Holds the API key and personal data, so it lives in the user's home, not in the project folder.
    private String profileJsonPath =
            Path.of(System.getProperty("user.home"), ".nutritionmanager", "profile.json").toString();

    /**
     * Saves a profile to the configured profile file.
     *
     * @param profile profile to save
     * @throws IOException if writing fails
     */
    public void save(Profile profile) throws IOException {
        json.save(profileJsonPath, profile);
    }

    /**
     * Loads a profile from the configured profile file.
     *
     * @return profile instance or {@code null} if file invalid or unreadable
     */
    public Profile load() {
        try {
            File file = new File(profileJsonPath);

            if (!file.exists() || file.length() == 0) {
                return null;
            }
            return json.load(profileJsonPath, Profile.class);

        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Sets the path for profile storage (used in tests).
     *
     * @param path custom path
     */
    public void setPath(String path) {
        profileJsonPath = path;
    }
}
