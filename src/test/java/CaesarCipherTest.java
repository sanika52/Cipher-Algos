import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class CaesarCipherTest {

    @Test
    void testEncryptUppercase() {
        String result = CaesarCipher.encrypt("ABD", 3);
        assertEquals("DEG", result);
    }

    @Test
    void testEncryptLowercase() {
        String result = CaesarCipher.encrypt("abc", 3);
        assertEquals("def", result);
    }

    @Test
    void testEncryptMixedCase() {
        String result = CaesarCipher.encrypt("AbC", 3);
        assertEquals("DeF", result);
    }

    @Test
    void testEncryptWithSpaces() {
        String result = CaesarCipher.encrypt("Hello World", 3);
        assertEquals("Khoor Zruog", result);
    }

    @Test
    void testEncryptWithSpecialCharacters() {
        String result = CaesarCipher.encrypt("Hi! @123", 3);
        assertEquals("Kl! @123", result);
    }

    @Test
    void testDecrypt() {
        String result = CaesarCipher.decrypt("Khoor", 3);
        assertEquals("Hello", result);
    }

    @Test
    void testEncryptWithZeroShift() {
        String result = CaesarCipher.encrypt("Test", 0);
        assertEquals("Test", result);
    }

        @Test
    void testEncryptWithNegativeShift() {
        String result = CaesarCipher.encrypt("DEF", -3);
        assertEquals("ABC", result);
    }

    @Test
    void testEncryptWithLargeShift() {
        String result = CaesarCipher.encrypt("ABC", 29); // 29 = 3 mod 26
        assertEquals("DEF", result);
    }

    @Test
    void testEncryptWrapAroundUppercase() {
        String result = CaesarCipher.encrypt("XYZ", 3);
        assertEquals("ABC", result);
    }

    @Test
    void testEncryptWrapAroundLowercase() {
        String result = CaesarCipher.encrypt("xyz", 3);
        assertEquals("abc", result);
    }

    @Test
    void testEncryptFullAlphabet() {
        String result = CaesarCipher.encrypt("ABCDEFGHIJKLMNOPQRSTUVWXYZ", 1);
        assertEquals("BCDEFGHIJKLMNOPQRSTUVWXYZA", result);
    }

    @Test
    void testEncryptEmptyString() {
        String result = CaesarCipher.encrypt("", 5);
        assertEquals("", result);
    }

    @Test
    void testDecryptWithDifferentShift() {
        String result = CaesarCipher.decrypt("Mjqqt", 5);
        assertEquals("Hello", result);
    }

    @Test
    void testEncryptWithShift26() {
        String result = CaesarCipher.encrypt("Hello", 26);
        assertEquals("Hello", result);
    }

    @Test
    void testEncryptWithShift52() {
        String result = CaesarCipher.encrypt("Hello", 52);
        assertEquals("Hello", result);
    }

    @Test
    void testDecryptWithNegativeShift() {
        assertEquals("DEF", CaesarCipher.decrypt("ABC", -3));
    }

    @Test
    void testDecryptWithLargeShift() {
        assertEquals("XYZ", CaesarCipher.decrypt("ABC", 29));
    }

    @Test
    void testEncryptNegativeShiftWrapAround() {
        assertEquals("XYZ", CaesarCipher.encrypt("ABC", -3));
    }

    @Test
    void testRoundTrip() {
        String original = "Hello, World!";
        assertEquals(original, CaesarCipher.decrypt(CaesarCipher.encrypt(original, 17), 17));
        assertEquals(original, CaesarCipher.decrypt(CaesarCipher.encrypt(original, -11), -11));
    }

    @Test
    void testSingleCharacter() {
        assertEquals("B", CaesarCipher.encrypt("A", 1));
        assertEquals("A", CaesarCipher.decrypt("B", 1));
    }

    @Test
    void testNullTextThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> CaesarCipher.encrypt(null, 3));
        assertThrows(IllegalArgumentException.class, () -> CaesarCipher.decrypt(null, 3));
    }
}
