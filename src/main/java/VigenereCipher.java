/**
 * Vigenère cipher: shifts each letter by the corresponding letter of a repeating key.
 * Non-letters in the text are left unchanged and do not consume a key character.
 */
public class VigenereCipher {

    public static String encrypt(String text, String key) {
        return process(text, key, true);
    }

    public static String decrypt(String cipherText, String key) {
        return process(cipherText, key, false);
    }

    private static String process(String text, String key, boolean encrypt) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        String normalizedKey = normalizeKey(key);
        StringBuilder result = new StringBuilder();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {
                boolean isUpper = Character.isUpperCase(ch);
                char base = isUpper ? 'A' : 'a';

                int textVal = ch - base;
                int keyVal = normalizedKey.charAt(keyIndex % normalizedKey.length()) - 'A';
                int shifted = encrypt
                        ? (textVal + keyVal) % 26
                        : (textVal - keyVal + 26) % 26;

                result.append((char) (shifted + base));
                keyIndex++;
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    /**
     * Accepts mixed-case keys and ignores non-letter characters in the key.
     * At least one letter is required.
     */
    private static String normalizeKey(String key) {
        if (key == null) {
            throw new IllegalArgumentException("Key must not be null or empty");
        }

        StringBuilder letters = new StringBuilder();
        for (int i = 0; i < key.length(); i++) {
            char ch = key.charAt(i);
            if (Character.isLetter(ch)) {
                letters.append(Character.toUpperCase(ch));
            }
        }

        if (letters.length() == 0) {
            throw new IllegalArgumentException("Key must contain at least one letter");
        }
        return letters.toString();
    }
}
