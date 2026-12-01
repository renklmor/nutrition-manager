package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Set;

import ch.zhaw.it.pm3.nutritionmanager.dao.ProfileDao;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

/**
 * Unit tests for {@link Profile}.
 */
class ProfileTest {

    private MockedStatic<AIUtility> aiUtilityMock;
    private Profile testProfile;

    @BeforeEach
    void openMock() {
        aiUtilityMock = Mockito.mockStatic(AIUtility.class);
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("validKey")).thenReturn(true);

        testProfile = new Profile("validKey");
        testProfile.setAge(25);
        testProfile.setName("John");
        testProfile.setGender(Gender.MALE);
        testProfile.setWeight(70);
        testProfile.setHeight(180);
        testProfile.setActivity(Activity.MEDIUM);
        testProfile.setSelectedConstituents(Set.of(Constituent.GLUTEN));
    }

    @AfterEach
    void closeMock() {
        aiUtilityMock.close();
    }

    @Test
    @DisplayName("setOpenRouterKey: rejects invalid keys and retains previous key")
    void testSetOpenRouterKeyInvalid() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("validKey")).thenReturn(true);
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("invalidKey")).thenReturn(false);

        Profile profile = new Profile("validKey");
        assertEquals("validKey", profile.getOpenRouterKey(),
                "Profile should initialize with the provided valid key");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> profile.setOpenRouterKey("invalidKey"),
                "Setting an invalid API key should throw IllegalArgumentException");
        String message = ex.getMessage().toLowerCase();
        assertTrue(message.contains("ungültig") || message.contains("invalid"),
                "Exception message should indicate the key is invalid");
        assertEquals("validKey", profile.getOpenRouterKey(),
                "Existing key should remain unchanged after attempting to set an invalid key");
    }

    @Test
    @DisplayName("default constructor")
    void testDefaultConstructor() {
        Profile profile = new Profile();
        assertEquals(0, profile.getAge(), "Age should be 0 by default");
        assertNull(profile.getName(), "Name should be null by default");
        assertNull(profile.getGender(), "Gender should be null by default");
        assertEquals(0, profile.getWeight(), "Weight should be 0 by default");
        assertEquals(0, profile.getHeight(), "Height should be 0 by default");
        assertNull(profile.getActivity(), "Activity should be null by default");
        assertNull(profile.getOpenRouterKey(), "OpenRouter key should be null by default");
        assertTrue(profile.getSelectedConstituents().isEmpty(), "Constituents should be empty by default");
    }

    @Test
    @DisplayName("setOpenRouterKey: accepts valid keys and updates stored key")
    void testSetOpenRouterKeyValid() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("validKey")).thenReturn(true);

        Profile profile = new Profile("validKey");
        assertEquals("validKey", profile.getOpenRouterKey(),
                "Constructor should store the provided valid API key");

        aiUtilityMock.when(() -> AIUtility.validateAPIKey("anotherValid")).thenReturn(true);
        profile.setOpenRouterKey("anotherValid");
        assertEquals("anotherValid", profile.getOpenRouterKey(),
                "setOpenRouterKey should update the stored API key when the key is valid");
    }

    @Test
    @DisplayName("constructor: throws when initial API key is invalid")
    void testConstructorInvalidKey() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("badKey")).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> new Profile("badKey"),
                "Constructor should throw IllegalArgumentException for invalid API key");
    }

    @Test
    @DisplayName("null handling: constructor and setter reject null API keys")
    void testSetOpenRouterKeyNull() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey(null))
                .thenThrow(new NullPointerException("API key must not be null"));

        assertThrows(NullPointerException.class, () -> new Profile(null),
                "Constructor should throw when provided a null API key if validation fails");

        aiUtilityMock.when(() -> AIUtility.validateAPIKey("validKey")).thenReturn(true);
        Profile profile = new Profile("validKey");
        assertThrows(NullPointerException.class, () -> profile.setOpenRouterKey(null),
                "Setter should throw when provided null API key if validation fails");
        assertEquals("validKey", profile.getOpenRouterKey(),
                "Stored key should remain unchanged after setting null key attempt");
    }

    @Test
    @DisplayName("Test age getter")
    void testGetAgeDefault() {
        Profile profile = new Profile();
        assertEquals(0, profile.getAge(), "Default age should be 0");
    }

    @Test
    @DisplayName("Test age setter with valid value")
    void testSetAgeValid() {
        Profile profile = new Profile();
        profile.setAge(25);
        assertEquals(25, profile.getAge(), "Age should be set to 25");
    }

    @Test
    @DisplayName("Test age setter with invalid negative value")
    void testSetAgeNegative() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setAge(-5),
                "Setting a negative age should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test age setter with excessive high value")
    void testSetAgeExcessive() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setAge(500),
                "Setting an excessively high age should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test name getter with default value")
    void testGetNameDefault() {
        Profile profile = new Profile();
        assertNull(profile.getName(), "Default name should be null");
    }

    @Test
    @DisplayName("Test name setter with valid value")
    void testSetNameValid() {
        Profile profile = new Profile();
        profile.setName("Alice");
        assertEquals("Alice", profile.getName(), "Name should be set to 'Alice'");
    }

    @Test
    @DisplayName("Test name setter with empty value")
    void testSetNameEmpty() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setName(""),
                "Setting an empty name should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test name setter with null value")
    void testSetNameNull() {
        Profile profile = new Profile();
        assertThrows(NullPointerException.class, () -> profile.setName(null),
                "Setting a null name should throw NullPointerException");
    }

    @Test
    @DisplayName("Test gender getter with default value")
    void testGetGenderDefault() {
        Profile profile = new Profile();
        assertNull(profile.getGender(), "Default gender should be null");
    }

    @Test
    @DisplayName("Test gender setter with valid value")
    void testSetGenderValid() {
        Profile profile = new Profile();
        profile.setGender(Gender.MALE);
        assertEquals(Gender.MALE, profile.getGender(), "Gender should be set to 'Male'");
    }

    @Test
    @DisplayName("Test gender setter with null value")
    void testSetGenderNull() {
        Profile profile = new Profile();
        assertThrows(NullPointerException.class, () -> profile.setGender(null),
                "Setting null as gender should throw NullPointerException");
    }

    @Test
    @DisplayName("Test weight getter with default value")
    void testGetWeightDefault() {
        Profile profile = new Profile();
        assertEquals(0, profile.getWeight(), "Default weight should be 0");
    }

    @Test
    @DisplayName("Test weight setter with valid value")
    void testSetWeightValid() {
        Profile profile = new Profile();
        profile.setWeight(70);
        assertEquals(70, profile.getWeight(), "Weight should be set to 70");
    }

    @Test
    @DisplayName("Test weight setter with negative value")
    void testSetWeightNegative() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setWeight(-10),
                "Setting a negative weight should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test weight setter with zero value")
    void testSetWeightZero() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setWeight(0),
                "Setting zero weight should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test weight setter with excessively high value")
    void testSetWeightExcessive() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setWeight(9999),
                "Setting an excessively high weight should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test height getter with default value")
    void testGetHeightDefault() {
        Profile profile = new Profile();
        assertEquals(0, profile.getHeight(), "Default height should be 0");
    }

    @Test
    @DisplayName("Test height setter with valid value")
    void testSetHeightValid() {
        Profile profile = new Profile();
        profile.setHeight(175);
        assertEquals(175, profile.getHeight(), "Height should be set to 175");
    }

    @Test
    @DisplayName("Test height setter with negative value")
    void testSetHeightNegative() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setHeight(-20),
                "Setting a negative height should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test height setter with zero value")
    void testSetHeightZero() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setHeight(0),
                "Setting zero height should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test height setter with excessively high value")
    void testSetHeightExcessive() {
        Profile profile = new Profile();
        assertThrows(IllegalArgumentException.class, () -> profile.setHeight(400),
                "Setting an excessively high height should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test activity getter with default value")
    void testGetActivityDefault() {
        Profile profile = new Profile();
        assertNull(profile.getActivity(), "Default activity should be null");
    }

    @Test
    @DisplayName("Test activity setter with valid value")
    void testSetActivityValid() {
        Profile profile = new Profile();
        profile.setActivity(Activity.MEDIUM);
        assertEquals(Activity.MEDIUM, profile.getActivity(), "Activity should be set to 'Moderate'");
    }

    @Test
    @DisplayName("Test activity setter with null value")
    void testSetActivityNull() {
        Profile profile = new Profile();
        assertThrows(NullPointerException.class, () -> profile.setActivity(null),
                "Setting null as activity should throw NullPointerException");
    }

    @Test
    @DisplayName("Test selected constituents getter with default value")
    void testGetSelectedConstituentsDefault() {
        Profile profile = new Profile();
        assertTrue(profile.getSelectedConstituents().isEmpty(), "Default selected constituents should be empty");
    }

    @Test
    @DisplayName("Test selected constituents getter returns unmodifiable list")
    void testGetSelectedConstituentsUnmodifiable() {
        Profile profile = new Profile();
        profile.setSelectedConstituents(Set.of(Constituent.GLUTEN));
        Set<Constituent> constituents = profile.getSelectedConstituents();
        assertThrows(UnsupportedOperationException.class, () -> constituents.add(Constituent.VEGAN),
                "Modifying the returned constituents list should throw UnsupportedOperationException");
    }

    @Test
    @DisplayName("Test selected constituents setter with valid value")
    void testSetSelectedConstituentsValid() {
        Profile profile = new Profile();
        profile.setSelectedConstituents(Set.of(Constituent.GLUTEN, Constituent.VEGAN));
        assertEquals(2, profile.getSelectedConstituents().size(),
                "Selected constituents should contain 2 items");
        assertTrue(profile.getSelectedConstituents().contains(Constituent.GLUTEN),
                "Selected constituents should contain GLUTEN");
        assertTrue(profile.getSelectedConstituents().contains(Constituent.VEGAN),
                "Selected constituents should contain VEGAN");
    }

    @Test
    @DisplayName("Test selected constituents setter with empty list")
    void testSetSelectedConstituentsEmpty() {
        Profile profile = new Profile();
        profile.setSelectedConstituents(Set.of());
        assertTrue(profile.getSelectedConstituents().isEmpty(),
                "Selected constituents should be empty after setting an empty list");
    }

    @Test
    @DisplayName("Test selected constituents setter with null value")
    void testSetSelectedConstituentsNull() {
        Profile profile = new Profile();
        assertThrows(NullPointerException.class, () -> profile.setSelectedConstituents(null),
                "Setting null as selected constituents should throw NullPointerException");
    }

    @Test
    @DisplayName("loadFromJSON: loads valid JSON file")
    void testLoadFromJsonValid() throws IOException {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("validKey")).thenReturn(true);

        Path tmp = Files.createTempFile("profile-valid", ".json");
        String json = "{"
                + "\"apiKey\":\"validKey\","
                + "\"age\":30,"
                + "\"name\":\"Bob\","
                + "\"gender\":\"MALE\","
                + "\"weight\":70,"
                + "\"height\":180,"
                + "\"activity\":\"MEDIUM\","
                + "\"constituents\":[\"GLUTEN\",\"VEGAN\"]}";
        Files.writeString(tmp, json, StandardOpenOption.TRUNCATE_EXISTING);

        ProfileDao profileDao = new ProfileDao();
        profileDao.setPath(tmp.toString());
        Profile p = profileDao.load();

        assertNotNull(p, "Profile should be loaded from valid JSON");
        assertEquals("validKey", p.getOpenRouterKey(), "API key should match");
        assertEquals(30, p.getAge(), "Age should match");
        assertEquals("Bob", p.getName(), "Name should match");
        assertEquals(Gender.MALE, p.getGender(), "Gender should match");
        assertEquals(70, p.getWeight(), "Weight should match");
        assertEquals(180, p.getHeight(), "Height should match");
        assertEquals(Activity.MEDIUM, p.getActivity(), "Activity should match");
        assertTrue(p.getSelectedConstituents().contains(Constituent.GLUTEN),
                "Constituents should contain GLUTEN");
    }

    @Test
    @DisplayName("loadFromJSON: invalid JSON returns null")
    void testLoadFromJsonInvalid() throws IOException {
        Path tmp = Files.createTempFile("profile-invalid", ".json");
        Files.writeString(tmp, "{ invalid json }", StandardOpenOption.TRUNCATE_EXISTING);

        ProfileDao profileDao = new ProfileDao();
        profileDao.setPath(tmp.toString());
        Profile p = profileDao.load();
        assertNull(p, "Invalid JSON should result in null (Profile.loadFromJSON swallows IOException)");
    }

    @Test
    @DisplayName("loadFromJSON: non-existent file returns null")
    void testLoadFromJsonNotFound() {
        String path = "non-existent-file-" + System.nanoTime() + ".json";
        ProfileDao profileDao = new ProfileDao();
        profileDao.setPath(path);
        Profile p = profileDao.load();
        assertNull(p, "Non-existent file should result in null (profileDao.load(path) catches IOException)");
    }

    @Test
    @DisplayName("saveToJSON: saves to a valid file path")
    void testSaveToJsonValid() throws IOException {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("validKey")).thenReturn(true);

        Path tmp = Files.createTempFile("profile-out", ".json");
        Profile p = new Profile("validKey");
        p.setName("SavedName");

        ProfileDao profileDao = new ProfileDao();
        profileDao.setPath(tmp.toString());
        profileDao.save(p);
        String content = Files.readString(tmp);
        assertTrue(content.contains("SavedName"), "Saved file should contain the profile name");
    }

    @Test
    @DisplayName("saveToJSON: invalid path (directory) throws IOException")
    void testSaveToJsonInvalid() throws IOException {
        Profile p = new Profile();
        Path dir = Files.createTempDirectory("profile-dir");
        String path = dir.toString();
        ProfileDao profileDao = new ProfileDao();
        profileDao.setPath(path);
        assertThrows(IOException.class, () -> profileDao.save(p),
                "Saving to a directory path should throw IOException");
    }

    @Test
    @DisplayName("equals: same object returns true")
    void testEqualsSameObject() {
        assertTrue(testProfile.equals(testProfile), "Profile should equal itself");
    }

    @Test
    @DisplayName("equals: null object returns false")
    void testEqualsNull() {
        assertFalse(testProfile.equals(null), "Profile should not equal null");
    }

    @Test
    @DisplayName("equals: different class returns false")
    void testEqualsDifferentClass() {
        assertFalse(testProfile.equals("not a profile"), "Profile should not equal different class");
    }

    @Test
    @DisplayName("equals: identical profiles return true")
    void testEqualsIdenticalProfiles() {
        Profile identicalProfile = new Profile("validKey");
        identicalProfile.setAge(25);
        identicalProfile.setName("John");
        identicalProfile.setGender(Gender.MALE);
        identicalProfile.setWeight(70);
        identicalProfile.setHeight(180);
        identicalProfile.setActivity(Activity.MEDIUM);
        identicalProfile.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        assertTrue(testProfile.equals(identicalProfile), "Identical profiles should be equal");
    }

    @Test
    @DisplayName("equals: different profiles return false")
    void testEqualsDifferentProfiles() {
        Profile differentProfile = new Profile("validKey");
        differentProfile.setAge(30); // Different age
        differentProfile.setName("Jane"); // Different name

        assertFalse(testProfile.equals(differentProfile), "Different profiles should not be equal");
    }

    @Test
    @DisplayName("hashCode: equal objects have equal hash codes")
    void testHashCodeEqualObjects() {
        Profile identicalProfile = new Profile("validKey");
        identicalProfile.setAge(25);
        identicalProfile.setName("John");
        identicalProfile.setGender(Gender.MALE);
        identicalProfile.setWeight(70);
        identicalProfile.setHeight(180);
        identicalProfile.setActivity(Activity.MEDIUM);
        identicalProfile.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        assertEquals(testProfile.hashCode(), identicalProfile.hashCode(),
                "Equal profiles should have equal hash codes");
    }

    @Test
    @DisplayName("hashCode: different objects typically have different hash codes")
    void testHashCodeDifferentObjects() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("differentKey")).thenReturn(true);

        Profile differentProfile = new Profile("differentKey");
        differentProfile.setAge(30);
        differentProfile.setName("Jane");

        // Note: Hash codes can collide, but it's unlikely with different data
        // This test documents expected behavior rather than guaranteeing it
        assertNotEquals(testProfile.hashCode(), differentProfile.hashCode(),
                "Different profiles should typically have different hash codes");
    }

    @Test
    @DisplayName("hashCode: consistent across multiple calls")
    void testHashCodeConsistent() {
        int hashCode1 = testProfile.hashCode();
        int hashCode2 = testProfile.hashCode();

        assertEquals(hashCode1, hashCode2, "Hash code should be consistent across multiple calls");
    }

    @Test
    @DisplayName("calculateBMR: valid values for male should compute expected BMR")
    void testCalculateBMRValidMale() {
        Profile p = new Profile();
        p.setGender(Gender.MALE);
        p.setWeight(70);
        p.setHeight(180);
        p.setAge(25);
        double expected = 10.0 * 70 + 6.25 * 180 - 5.0 * 25 + 5.0; // = 1705.0
        assertEquals(expected, p.calculateBMR(), 1e-6, "BMR calculation for male should match expected value");
    }

    @Test
    @DisplayName("calculateBMR: valid values for female should compute expected BMR")
    void testCalculateBMRValidFemale() {
        Profile p = new Profile();
        p.setGender(Gender.FEMALE);
        p.setWeight(70);
        p.setHeight(180);
        p.setAge(25);
        double expected = 10.0 * 70 + 6.25 * 180 - 5.0 * 25 - 161.0; // = 1539.0
        assertEquals(expected, p.calculateBMR(), 1e-6, "BMR calculation for female should match expected value");
    }

    @Test
    @DisplayName("calculateDailyCalorieNeeds: uses activity multiplier")
    void testCalculateDailyCalorieNeeds() {
        Profile p = new Profile();
        p.setGender(Gender.MALE);
        p.setWeight(70);
        p.setHeight(180);
        p.setAge(25);
        p.setActivity(Activity.MEDIUM);
        double expectedBmr = p.calculateBMR();
        double expected = expectedBmr * Activity.MEDIUM.getBMRMultiplier();
        assertEquals(expected, p.calculateDailyCalorieNeeds(), 1e-6,
                "Daily calorie needs should equal BMR times activity multiplier");
    }

    @Test
    @DisplayName("calculateBMR: missing gender throws IllegalStateException")
    void testCalculateBMRMissingGender() {
        Profile p = new Profile();
        p.setWeight(70);
        p.setHeight(180);
        p.setAge(25);
        assertThrows(IllegalStateException.class, p::calculateBMR,
                "calculateBMR should throw if gender is missing");
    }

    @Test
    @DisplayName("calculateBMR: invalid weight field (too low) throws IllegalStateException")
    void testCalculateBMRInvalidWeight() throws Exception {
        Profile p = new Profile();
        p.setGender(Gender.MALE);
        // set a valid height/age
        p.setHeight(180);
        p.setAge(25);
        // bypass setter to inject an invalid weight value
        setPrivateFieldInt(p, "weight", 30); // below WEIGHT_MIN (40)
        assertThrows(IllegalStateException.class, p::calculateBMR,
                "calculateBMR should throw when weight is out of acceptable range");
    }

    @Test
    @DisplayName("calculateBMR: invalid height field (too low) throws IllegalStateException")
    void testCalculateBMRInvalidHeight() throws Exception {
        Profile p = new Profile();
        p.setGender(Gender.MALE);
        p.setWeight(70);
        p.setAge(25);
        setPrivateFieldInt(p, "height", 100); // below HEIGHT_MIN (130)
        assertThrows(IllegalStateException.class, p::calculateBMR,
                "calculateBMR should throw when height is out of acceptable range");
    }

    @Test
    @DisplayName("calculateBMR: invalid age field (too low) throws IllegalStateException")
    void testCalculateBMRInvalidAge() throws Exception {
        Profile p = new Profile();
        p.setGender(Gender.MALE);
        p.setWeight(70);
        p.setHeight(180);
        setPrivateFieldInt(p, "age", 10); // below AGE_MIN (14)
        assertThrows(IllegalStateException.class, p::calculateBMR,
                "calculateBMR should throw when age is below the minimum required");
    }

    @Test
    @DisplayName("calculateBMR: invalid weight field (too high) throws IllegalStateException")
    void testCalculateBMRInvalidWeightHigh() throws Exception {
        Profile p = new Profile();
        p.setGender(Gender.MALE);
        p.setHeight(180);
        p.setAge(25);
        setPrivateFieldInt(p, "weight", 2000);
        assertThrows(IllegalStateException.class, p::calculateBMR,
                "calculateBMR should throw when weight is above the acceptable range");
    }

    @Test
    @DisplayName("calculateBMR: invalid height field (too high) throws IllegalStateException")
    void testCalculateBMRInvalidHeightHigh() throws Exception {
        Profile p = new Profile();
        p.setGender(Gender.MALE);
        p.setWeight(70);
        p.setAge(25);
        setPrivateFieldInt(p, "height", 400);
        assertThrows(IllegalStateException.class, p::calculateBMR,
                "calculateBMR should throw when height is above the acceptable range");
    }

    /**
     * Reflection helper to set private int fields on Profile instances for negative-path tests.
     */
    private static void setPrivateFieldInt(Profile profile, String fieldName, int value) throws Exception {
        java.lang.reflect.Field f = Profile.class.getDeclaredField(fieldName);
        f.setAccessible(true);
        f.setInt(profile, value);
    }

    @Test
    @DisplayName("equals: different openRouterKey returns false")
    void testEqualsDifferentOpenRouterKey() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("keyA")).thenReturn(true);
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("keyB")).thenReturn(true);

        Profile a = new Profile("keyA");
        a.setAge(25);
        a.setName("John");
        a.setGender(Gender.MALE);
        a.setWeight(70);
        a.setHeight(180);
        a.setActivity(Activity.MEDIUM);

        Profile b = new Profile("keyB");
        b.setAge(25);
        b.setName("John");
        b.setGender(Gender.MALE);
        b.setWeight(70);
        b.setHeight(180);
        b.setActivity(Activity.MEDIUM);

        assertNotEquals(a, b, "Profiles that differ only by API key should not be equal");
        assertNotEquals(b, a, "Equals should be symmetric when API keys differ");
    }

    @Test
    @DisplayName("equals: different selectedConstituents returns false")
    void testEqualsDifferentConstituents() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("validKey2")).thenReturn(true);

        Profile a = new Profile("validKey2");
        a.setAge(25);
        a.setName("John");
        a.setGender(Gender.MALE);
        a.setWeight(70);
        a.setHeight(180);
        a.setActivity(Activity.MEDIUM);
        a.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        Profile b = new Profile("validKey2");
        b.setAge(25);
        b.setName("John");
        b.setGender(Gender.MALE);
        b.setWeight(70);
        b.setHeight(180);
        b.setActivity(Activity.MEDIUM);
        b.setSelectedConstituents(Set.of(Constituent.VEGAN));

        assertNotEquals(a, b, "Profiles with different constituent sets should not be equal");
    }

    @Test
    @DisplayName("equals: both names null but otherwise identical should be equal")
    void testEqualsBothNamesNull() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("nullNameKey")).thenReturn(true);

        Profile a = new Profile("nullNameKey");
        a.setAge(25);
        a.setGender(Gender.MALE);
        a.setWeight(70);
        a.setHeight(180);
        a.setActivity(Activity.MEDIUM);

        Profile b = new Profile("nullNameKey");
        b.setAge(25);
        b.setGender(Gender.MALE);
        b.setWeight(70);
        b.setHeight(180);
        b.setActivity(Activity.MEDIUM);

        assertEquals(a, b, "Profiles with both null names and identical other fields should be equal");
    }

    @Test
    @DisplayName("equals: symmetry and transitivity")
    void testEqualsSymmetryTransitivity() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("symKey")).thenReturn(true);

        Profile a = new Profile("symKey");
        a.setAge(40);
        a.setName("Sam");
        a.setGender(Gender.MALE);
        a.setWeight(80);
        a.setHeight(185);
        a.setActivity(Activity.HIGH);

        Profile b = new Profile("symKey");
        b.setAge(40);
        b.setName("Sam");
        b.setGender(Gender.MALE);
        b.setWeight(80);
        b.setHeight(185);
        b.setActivity(Activity.HIGH);

        Profile c = new Profile("symKey");
        c.setAge(40);
        c.setName("Sam");
        c.setGender(Gender.MALE);
        c.setWeight(80);
        c.setHeight(185);
        c.setActivity(Activity.HIGH);

        assertEquals(a, b, "a should equal b");
        assertEquals(b, a, "b should equal a (symmetry)");

        assertEquals(b, c, "b should equal c");
        assertEquals(a, c, "a should equal c (transitivity)");
    }

    @Test
    @DisplayName("equals: different weight returns false")
    void testEqualsDifferentWeight() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("wKey")).thenReturn(true);

        Profile a = new Profile("wKey");
        a.setAge(30);
        a.setName("WeightTest");
        a.setGender(Gender.MALE);
        a.setWeight(70);
        a.setHeight(175);
        a.setActivity(Activity.LOW);

        Profile b = new Profile("wKey");
        b.setAge(30);
        b.setName("WeightTest");
        b.setGender(Gender.MALE);
        b.setWeight(80); // different weight
        b.setHeight(175);
        b.setActivity(Activity.LOW);

        assertNotEquals(a, b, "Profiles that differ only by weight should not be equal");
        assertNotEquals(b, a, "Equals should be symmetric when weight differs");
    }

    @Test
    @DisplayName("equals: different height returns false")
    void testEqualsDifferentHeight() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("hKey")).thenReturn(true);

        Profile a = new Profile("hKey");
        a.setAge(30);
        a.setName("HeightTest");
        a.setGender(Gender.FEMALE);
        a.setWeight(60);
        a.setHeight(165);
        a.setActivity(Activity.LOW);

        Profile b = new Profile("hKey");
        b.setAge(30);
        b.setName("HeightTest");
        b.setGender(Gender.FEMALE);
        b.setWeight(60);
        b.setHeight(170); // different height
        b.setActivity(Activity.LOW);

        assertNotEquals(a, b, "Profiles that differ only by height should not be equal");
    }

    @Test
    @DisplayName("equals: only name differs returns false")
    void testEqualsOnlyNameDiffers() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("nKey")).thenReturn(true);

        Profile a = new Profile("nKey");
        a.setAge(28);
        a.setName("Alice");
        a.setGender(Gender.FEMALE);
        a.setWeight(60);
        a.setHeight(165);
        a.setActivity(Activity.MEDIUM);
        a.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        Profile b = new Profile("nKey");
        b.setAge(28);
        b.setName("Alicia"); // only name differs
        b.setGender(Gender.FEMALE);
        b.setWeight(60);
        b.setHeight(165);
        b.setActivity(Activity.MEDIUM);
        b.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        assertNotEquals(a, b, "Profiles that differ only by name should not be equal");
    }

    @Test
    @DisplayName("equals: only gender differs returns false")
    void testEqualsOnlyGenderDiffers() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("gKey")).thenReturn(true);

        Profile a = new Profile("gKey");
        a.setAge(33);
        a.setName("Pat");
        a.setGender(Gender.MALE);
        a.setWeight(75);
        a.setHeight(180);
        a.setActivity(Activity.MEDIUM);
        a.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        Profile b = new Profile("gKey");
        b.setAge(33);
        b.setName("Pat");
        b.setGender(Gender.FEMALE); // only gender differs
        b.setWeight(75);
        b.setHeight(180);
        b.setActivity(Activity.MEDIUM);
        b.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        assertFalse(a.equals(b), "Profiles that differ only by gender should not be equal");
    }

    @Test
    @DisplayName("equals: only selectedConstituents differs returns false")
    void testEqualsOnlyConstituentsDiffers() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("cKey")).thenReturn(true);

        Profile a = new Profile("cKey");
        a.setAge(45);
        a.setName("ConTest");
        a.setGender(Gender.MALE);
        a.setWeight(90);
        a.setHeight(190);
        a.setActivity(Activity.MEDIUM);
        a.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        Profile b = new Profile("cKey");
        b.setAge(45);
        b.setName("ConTest");
        b.setGender(Gender.MALE);
        b.setWeight(90);
        b.setHeight(190);
        b.setActivity(Activity.MEDIUM);
        b.setSelectedConstituents(Set.of(Constituent.GLUTEN, Constituent.VEGAN)); // only constituents differ

        assertNotEquals(a, b, "Profiles that differ only by selectedConstituents should not be equal");
    }

    @Test
    @DisplayName("equals: only activity differs returns false")
    void testEqualsOnlyActivityDiffers() {
        aiUtilityMock.when(() -> AIUtility.validateAPIKey("actKey")).thenReturn(true);

        Profile a = new Profile("actKey");
        a.setAge(50);
        a.setName("ActTest");
        a.setGender(Gender.MALE);
        a.setWeight(85);
        a.setHeight(178);
        a.setActivity(Activity.LOW);
        a.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        Profile b = new Profile("actKey");
        b.setAge(50);
        b.setName("ActTest");
        b.setGender(Gender.MALE);
        b.setWeight(85);
        b.setHeight(178);
        b.setActivity(Activity.HIGH); // only activity differs
        b.setSelectedConstituents(Set.of(Constituent.GLUTEN));

        assertNotEquals(a, b, "Profiles that differ only by activity should not be equal");
    }
}
