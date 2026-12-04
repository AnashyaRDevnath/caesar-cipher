/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cipher;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Anash
 */
/**
 * Core encryption and decryption logic for a Caesar Cipher Kept separate from
 * the Swing GUI so it can be tested or reused easily.
 */
public class CaesarCipher {

    /**
     * Shifts alphabetic characters by {@code shift} positions while keeping
     * punctuation, spaces, numbers, and letter casing intact.
     *
     * @param text the input message to shift
     * @param shift number of positions to shift (positive = forward, negative =
     * backward)
     * @return the transformed text
     */
    public static String transform(String text, int shift) {
        // Guard against null or empty strings so we don't do unnecessary work
        if (text == null || text.isEmpty()) {
            return "";
        }

        // StringBuilder is faster than concatenating Strings inside a loop
        StringBuilder out = new StringBuilder(text.length());

        // Loop through every character in the input string
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                // Use 'a' for lowercase or 'A' for uppercase as the ASCII starting point
                char base = Character.isLowerCase(ch) ? 'a' : 'A';

                // Convert letter to 0..25 index, add shift, and wrap cleanly around 26 letters.
                // Math.floorMod avoids negative numbers when shifting backward (decrypting).
                int index = Math.floorMod((ch - base) + shift, 26);

                // Convert the new 0..25 index back into a character
                out.append((char) (base + index));
            } else {
                // Leave spaces, digits, and punctuation unchanged
                out.append(ch);
            }
        }

        return out.toString();
    }

    /**
     * Encrypts plain text by shifting letters forward by {@code shift}.
     */
    public static String encrypt(String text, int shift) {
        return transform(text, shift);
    }

    /**
     * Decrypts cipher text by shifting letters backward by {@code shift}.
     */
    public static String decrypt(String text, int shift) {
        return transform(text, -shift);
    }

    /**
     * Tries every possible shift key from 1 to 25 so you can spot readable text
     * when you do not know the key in advance.
     */
    public static List<String> bruteForce(String cipherText) {
        List<String> results = new ArrayList<>(25);
        for (int shift = 1; shift <= 25; shift++) {
            results.add(String.format("Shift %02d: %s", shift, decrypt(cipherText, shift)));
        }
        return results;
    }
}
