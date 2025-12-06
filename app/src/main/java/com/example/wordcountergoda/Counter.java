package com.example.wordcountergoda;

public class Counter {

    public int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        return words.length;
    }

    public int countChars(String text) {
        if (text == null) {
            return 0;
        }
        return text.length();
    }
}
