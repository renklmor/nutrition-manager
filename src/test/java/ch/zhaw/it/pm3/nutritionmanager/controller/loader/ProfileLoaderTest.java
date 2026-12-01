package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

import ch.zhaw.it.pm3.nutritionmanager.model.Profile;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProfileLoaderTest {

    ProfileLoader profileLoader = new ProfileLoader();
    Profile mockProfile = mock(Profile.class);

    @Test
    @DisplayName("Test ProfileLoader instantiation")
    void testProfileLoaderInstantiation() {
        assertNotNull(profileLoader, "ProfileLoader should be instantiated");
    }
}