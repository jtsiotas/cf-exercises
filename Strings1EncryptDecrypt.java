package gr.aueb.cf.cf9.exercises;

/**
 * check how branches work
 */
public class Strings1EncryptDecrypt {

    public static void main(String[] args) {
        // Test 1: Basic Shift of 1
        System.out.println("--- Test 1 (Shift 1) ---");
        String st = encrypt("AZZ");
        System.out.println("Encrypted: " + st); // Expect BAA
        String st1 = decrypt(st);
        System.out.println("Decrypted: " + st1); // Expect AZZ

        // Test 2: Custom Shift of 3
        System.out.println("\n--- Test 2 (Shift 3) ---");
        String originalText = "AX2E";
        // Note: We handle the digit '2' by keeping it as is.

        String st2 = encrypt(originalText, 3);
        System.out.println("Encrypted: " + st2); // Expect DA2H

        // To verify, we should DECRYPT st2, not encrypt it again
        String st3 = decrypt(st2, 3);
        System.out.println("Decrypted: " + st3); // Expect AX2E
    }

    // 1. REFACTOR: Reuse logic. This just calls the main method with key 1.
    public static String encrypt(String stringToEncrypt) {
        return encrypt(stringToEncrypt, 1);
    }

    public static String encrypt(String stringToEncrypt, int key) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < stringToEncrypt.length(); i++) {
            char original = stringToEncrypt.charAt(i);
            char encrypted; // No need to init with ' '

            if (Character.isUpperCase(original)) {
                // LOGIC: 'A' is the anchor.
                // We convert char to 0-25 range, add key, wrap with %26, convert back.
                encrypted = (char) ('A' + (original - 'A' + key) % 26);
            }
            else if (Character.isLowerCase(original)) {
                encrypted = (char) ('a' + (original - 'a' + key) % 26);
            }
            else {
                // FIXED: Don't lose digits or symbols! Keep them as is.
                encrypted = original;
            }

            sb.append(encrypted);
        }
        return sb.toString();
    }

    // 1. REFACTOR: Reuse logic.
    public static String decrypt(String stringToDecrypt) {
        return decrypt(stringToDecrypt, 1);
    }

    public static String decrypt(String stringToDecrypt, int key) {
        // Decrypting is the same as Encrypting backwards.
        // However, Java modulo on negative numbers can be tricky.
        // A simple trick: shift by (26 - (key % 26)).

        // But to keep it simple and follow your logic pattern:
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < stringToDecrypt.length(); i++) {
            char original = stringToDecrypt.charAt(i);
            char decrypted;

            if (Character.isUpperCase(original)) {
                // We add 26 before modulo to ensure the result is positive
                decrypted = (char) ('A' + (original - 'A' - key + 26) % 26);
            }
            else if (Character.isLowerCase(original)) {
                decrypted = (char) ('a' + (original - 'a' - key + 26) % 26);
            }
            else {
                decrypted = original;
            }
            sb.append(decrypted);
        }
        return sb.toString();
    }
}