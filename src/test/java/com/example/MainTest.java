package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class MainTest {

    @Test
    public void testMainExists() {
        // Simple test to verify Main class exists
        assertNotNull(Main.class);
    }

    @Test
    public void testMainMethod() {
        // Test that main method can be called without errors
        try {
            Main.main(new String[]{});
            assertTrue(true);
        } catch (Exception e) {
            fail("Main method should not throw exception: " + e.getMessage());
        }
    }
}
