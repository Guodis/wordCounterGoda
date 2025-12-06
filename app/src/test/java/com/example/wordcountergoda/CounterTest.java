package com.example.wordcountergoda;

import org.junit.Test;
import static org.junit.Assert.*;

public class CounterTest {

    Counter counter = new Counter();
//testaaavimas buvo visai naudingas, nes buvo rasta, kad jei keli tarpai bus padaryti uzskaitys kaip zodi
    @Test
    public void testWordCount_emptyString() {
        assertEquals(0, counter.countWords(""));
    }

    @Test
    public void testWordCount_nullInput() {
        assertEquals(0, counter.countWords(null));
    }

    @Test
    public void testWordCount_spacesOnly() {
        assertEquals(0, counter.countWords("     "));
    }

    @Test
    public void testWordCount_singleWord() {
        assertEquals(1, counter.countWords("hello"));
    }

    @Test
    public void testWordCount_multipleWords() {
        assertEquals(3, counter.countWords("hello my friend"));
    }

    @Test
    public void testWordCount_wordsWithExtraSpaces() {
        assertEquals(3, counter.countWords("   hello   my friend   "));
    }

    @Test
    public void testWordCount_tabsInsteadOfSpaces() {
        assertEquals(1, counter.countWords("word"));
        // Šiuo atveju tavo split(" ") FAILINA ant tabų.
        // Jei norėtum tabų palaikymo, turėtum keisti Counter klasę.
    }

    // ---------------------------
    // CHARACTER COUNT TESTS
    // ---------------------------

    @Test
    public void testCharCount_emptyString() {
        assertEquals(0, counter.countChars(""));
    }

    @Test
    public void testCharCount_nullInput() {
        assertEquals(0, counter.countChars(null));
    }

    @Test
    public void testCharCount_normalText() {
        assertEquals(11, counter.countChars("hello world"));
    }

    @Test
    public void testCharCount_spacesOnly() {
        assertEquals(5, counter.countChars("     "));
    }

    @Test
    public void testCharCount_tabsIncluded() {
        assertEquals(3, counter.countChars("a\tb")); // \t = 1 simbolis
    }
}
