import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Console menu for running the four classical ciphers.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n===== CIPHER ALGORITHMS MENU =====");
            System.out.println("1. Atbash Cipher");
            System.out.println("2. Caesar Cipher");
            System.out.println("3. Rail Fence Cipher");
            System.out.println("4. Vigenere Cipher");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = readInt(sc);
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Please enter a number from the menu.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        runAtbash(sc);
                        break;
                    case 2:
                        runCaesar(sc);
                        break;
                    case 3:
                        runRailFence(sc);
                        break;
                    case 4:
                        runVigenere(sc);
                        break;
                    case 0:
                        System.out.println("Exiting program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalid numeric input. Please try again.");
            }

        } while (choice != 0);

        sc.close();
    }

    private static void runAtbash(Scanner sc) {
        System.out.print("Enter text: ");
        String atbashText = sc.nextLine();
        System.out.println("Output: " + AtbashCipher.process(atbashText));
    }

    private static void runCaesar(Scanner sc) {
        System.out.print("Enter text: ");
        String caesarText = sc.nextLine();

        System.out.print("Enter shift key: ");
        int shift = readInt(sc);

        System.out.print("1. Encrypt\n2. Decrypt\nChoose operation: ");
        int caesarChoice = readInt(sc);

        if (caesarChoice == 1) {
            System.out.println("Encrypted Text: " + CaesarCipher.encrypt(caesarText, shift));
        } else if (caesarChoice == 2) {
            System.out.println("Decrypted Text: " + CaesarCipher.decrypt(caesarText, shift));
        } else {
            System.out.println("Invalid operation choice.");
        }
    }

    private static void runRailFence(Scanner sc) {
        System.out.print("Enter text: ");
        String railText = sc.nextLine();

        System.out.print("Enter key (number of rails): ");
        int key = readInt(sc);

        System.out.print("1. Encrypt\n2. Decrypt\nChoose operation: ");
        int railChoice = readInt(sc);

        if (railChoice == 1) {
            System.out.println(RailFence.processRailFence(railText, key, true));
        } else if (railChoice == 2) {
            System.out.println(RailFence.processRailFence(railText, key, false));
        } else {
            System.out.println("Invalid operation choice.");
        }
    }

    private static void runVigenere(Scanner sc) {
        System.out.print("Enter text: ");
        String vigText = sc.nextLine();

        System.out.print("Enter key (word): ");
        String vigKey = sc.nextLine();

        System.out.print("1. Encrypt\n2. Decrypt\nChoose operation: ");
        int vigChoice = readInt(sc);

        if (vigChoice == 1) {
            System.out.println("Encrypted Text: " + VigenereCipher.encrypt(vigText, vigKey));
        } else if (vigChoice == 2) {
            System.out.println("Decrypted Text: " + VigenereCipher.decrypt(vigText, vigKey));
        } else {
            System.out.println("Invalid operation choice.");
        }
    }

    private static int readInt(Scanner sc) {
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }
}
