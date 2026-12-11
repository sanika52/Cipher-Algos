/**
 * Caesar cipher: shifts letters by a given number of positions, wrapping around the alphabet.
 * Non-letters are left unchanged. Shift values may be negative or larger than 26.
 */
public class CaesarCipher {

    private static final int ALPHABET_SIZE = 26;

    public static String encrypt(String text, int s) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        int shift = Math.floorMod(s, ALPHABET_SIZE);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                result.append((char) ((ch - 'A' + shift) % ALPHABET_SIZE + 'A'));
            } else if (ch >= 'a' && ch <= 'z') {
                result.append((char) ((ch - 'a' + shift) % ALPHABET_SIZE + 'a'));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static String decrypt(String cipherText, int s) {
        return encrypt(cipherText, -s);
    }
}
