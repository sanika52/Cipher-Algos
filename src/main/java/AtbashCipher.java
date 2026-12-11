/**
 * Atbash cipher: maps each letter to its reverse-alphabet counterpart (A↔Z, B↔Y).
 * Encryption and decryption use the same transformation. Non-letters are unchanged.
 */
public class AtbashCipher {

    public static String process(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                result.append((char) ('Z' - (ch - 'A')));
            } else if (ch >= 'a' && ch <= 'z') {
                result.append((char) ('z' - (ch - 'a')));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
}
