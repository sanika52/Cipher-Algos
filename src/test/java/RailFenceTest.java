import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RailFenceTest {

    @Test
    void testEncryptRailFence() {
        String encrypted = RailFence.encryptRailFence("attack at once", 2);
        assertEquals("atc toctaka ne", encrypted);
    }

    @Test
    void testDecryptRailFence() {
        String decrypted = RailFence.decryptRailFence("atc toctaka ne", 2);
        assertEquals("attack at once", decrypted);
    }

    @Test
    void testEncryptThenDecrypt() {
        String originalText = "GeeksforGeeks";
        String encrypted = RailFence.encryptRailFence(originalText, 3);
        String decrypted = RailFence.decryptRailFence(encrypted, 3);
        assertEquals(originalText, decrypted);
    }

    @Test
    void testProcessRailFenceEncrypt() {
        String result = RailFence.processRailFence("HELLO", 2, true);

        assertTrue(result.contains("Operation : ENCRYPT"));
        assertTrue(result.contains("Input Text: HELLO"));
        assertTrue(result.contains("Key        : 2"));
    }

    @Test
    void testProcessRailFenceDecrypt() {
        String result = RailFence.processRailFence("HLOEL", 2, false);

        assertTrue(result.contains("Operation : DECRYPT"));
        assertTrue(result.contains("Input Text: HLOEL"));
        assertTrue(result.contains("Key        : 2"));
    }

    @Test
    void testLongerString() {
        assertEquals("RFEHALECCPEINIR", RailFence.encryptRailFence("RAILFENCECIPHER", 3));
    }

    @Test
    void testEmptyString() {
        assertEquals("", RailFence.encryptRailFence("", 2));
        assertEquals("", RailFence.decryptRailFence("", 2));
    }

    @Test
    void testSingleCharacter() {
        assertEquals("A", RailFence.encryptRailFence("A", 2));
        assertEquals("A", RailFence.decryptRailFence("A", 2));
    }

    @Test
    void testSingleRailReturnsOriginal() {
        String text = "HELLO";
        assertEquals(text, RailFence.encryptRailFence(text, 1));
        assertEquals(text, RailFence.decryptRailFence(text, 1));
    }

    @Test
    void testRailsGreaterThanTextLength() {
        String text = "HI";
        String encrypted = RailFence.encryptRailFence(text, 5);
        assertEquals(text, encrypted);
        assertEquals(text, RailFence.decryptRailFence(encrypted, 5));
    }

    @Test
    void testInvalidRailCountThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> RailFence.encryptRailFence("HELLO", 0));
        assertThrows(IllegalArgumentException.class, () -> RailFence.encryptRailFence("HELLO", -2));
        assertThrows(IllegalArgumentException.class, () -> RailFence.decryptRailFence("HELLO", 0));
    }

    @Test
    void testNullTextThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> RailFence.encryptRailFence(null, 2));
        assertThrows(IllegalArgumentException.class, () -> RailFence.decryptRailFence(null, 2));
    }

    @Test
    void testRoundTripWithSpacesAndPunctuation() {
        String original = "Hello, World!";
        String encrypted = RailFence.encryptRailFence(original, 3);
        assertEquals(original, RailFence.decryptRailFence(encrypted, 3));
    }
}