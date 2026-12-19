package io.redtrace.setb;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TextUtilsTest {

    @Test
    void buildsInitials() {
        assertEquals("AL", TextUtils.initials("ada lovelace"));
    }

    @Test
    void initialsOfNullIsEmpty() {
        assertEquals("", TextUtils.initials(null));
    }

    @Test
    void countsWords() {
        assertEquals(3, TextUtils.wordCount("one two  three"));
        assertEquals(0, TextUtils.wordCount("   "));
    }
}
