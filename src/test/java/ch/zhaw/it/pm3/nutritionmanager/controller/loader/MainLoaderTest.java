package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MainLoaderTest {

    @Test
    @DisplayName("Test MainLoader instantiation")
    void testMainLoaderInstantiation() {
        MainLoader mainLoader = new MainLoader();
        assertNotNull(mainLoader, "MainLoader should be instantiated");
    }
}