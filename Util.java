package org.example.util;

public class Util {

    /**
     * converts each word of a string to title case, words are separated by a space
     * e.g. "yi wang" -> "Yi Wang"
     * @param str the string to convert
     * @return the string in title case, or null if str is null
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }
        String[] words = str.split(" ");
        String result = "";
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.length() > 0) {
                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }
            if (i < words.length - 1) {
                result += " ";
            }
        }
        return result;
    }
}
