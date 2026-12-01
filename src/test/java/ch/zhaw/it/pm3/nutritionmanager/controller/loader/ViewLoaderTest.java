package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ViewLoaderTest {

    @Test
    @DisplayName("Tests the getViewLoaderManager method for each ViewLoader enum constant")
    void testGetViewLoaderManager() {
        assertInstanceOf(MainLoader.class, ViewLoader.MAIN.getViewLoaderManager(),
                "Expected MAIN to return an instance of MainLoader");
        assertInstanceOf(ProfileLoader.class, ViewLoader.PROFILE.getViewLoaderManager(),
                "Expected PROFILE to return an instance of ProfileLoader");
    }
}