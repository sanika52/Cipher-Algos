/**
 * Rail Fence cipher: writes the plaintext in a zigzag across a given number of rails,
 * then reads row by row. Non-letter characters are treated like any other character.
 */
public class RailFence {

    public static String encryptRailFence(String text, int key) {
        validateInput(text, key);

        if (text.isEmpty() || key == 1) {
            return text;
        }

        int length = text.length();
        char[][] rail = new char[key][length];
        boolean[][] filled = new boolean[key][length];

        boolean goingDown = false;
        int row = 0;
        int col = 0;

        for (int i = 0; i < length; i++) {
            if (row == 0 || row == key - 1) {
                goingDown = !goingDown;
            }

            rail[row][col] = text.charAt(i);
            filled[row][col] = true;
            col++;
            row += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < length; j++) {
                if (filled[i][j]) {
                    result.append(rail[i][j]);
                }
            }
        }
        return result.toString();
    }

    public static String decryptRailFence(String cipher, int key) {
        validateInput(cipher, key);

        if (cipher.isEmpty() || key == 1) {
            return cipher;
        }

        int length = cipher.length();
        char[][] rail = new char[key][length];
        boolean[][] marked = new boolean[key][length];

        boolean goingDown = true;
        int row = 0;
        int col = 0;

        for (int i = 0; i < length; i++) {
            if (row == 0) {
                goingDown = true;
            }
            if (row == key - 1) {
                goingDown = false;
            }

            marked[row][col] = true;
            col++;
            row += goingDown ? 1 : -1;
        }

        int index = 0;
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < length; j++) {
                if (marked[i][j] && index < length) {
                    rail[i][j] = cipher.charAt(index++);
                }
            }
        }

        StringBuilder result = new StringBuilder();
        row = 0;
        col = 0;

        for (int i = 0; i < length; i++) {
            if (row == 0) {
                goingDown = true;
            }
            if (row == key - 1) {
                goingDown = false;
            }

            result.append(rail[row][col]);
            col++;
            row += goingDown ? 1 : -1;
        }

        return result.toString();
    }

    public static String processRailFence(String text, int key, boolean encrypt) {
        String output = encrypt
                ? encryptRailFence(text, key)
                : decryptRailFence(text, key);

        return "Operation : " + (encrypt ? "ENCRYPT" : "DECRYPT") + "\n"
                + "Input Text: " + text + "\n"
                + "Key        : " + key + "\n"
                + "Output     : " + output + "\n"
                + "------------------------------";
    }

    private static void validateInput(String text, int key) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        if (key < 1) {
            throw new IllegalArgumentException("Number of rails must be at least 1");
        }
    }
}
