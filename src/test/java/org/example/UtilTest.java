package org.example;

import org.example.util.Util;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class UtilTest {
    @Test
    public void convertsEachWordToTitleCase() {
        assertEquals("Yi Wang", Util.toTitleCase("yi wang"));
        assertEquals("Computer Science And Math", Util.toTitleCase("COMPUTER SCIENCE and math"));
        assertEquals("Java", Util.toTitleCase("jAVA"));
    }

    @Test
    public void handlesEmptyAndNullStrings() {
        assertEquals("", Util.toTitleCase(""));
        assertNull(Util.toTitleCase(null));
    }
}
