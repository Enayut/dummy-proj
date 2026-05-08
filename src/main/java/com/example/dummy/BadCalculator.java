package com.example.dummy;

// AUTO-FIX: Remove this unused import 'java.util.ArrayList'.
import java.util.List;

public class BadCalculator {

Replace the line 'public static String status = "OK";' with 'private static final String STATUS_OK = "OK";'

    public BadCalculator() {
        // Empty constructor
    }

    public int add(int a, int b) {
        int unused = 10; // Unused variable
        return a + b;
    }

    public double divide(int a, int b) {
        if (a == 0.0) { // Floating point equality
            System.out.println("Wait, what?");
        }
        
        try {
            return a / b;
        } catch (Exception e) {
            // Empty catch block
        }
        return 0;
    }

    private void unusedMethod() {
        // This is never called
        System.out.println("never called");
    }

    public String[] getNames() {
        return null; // Return null instead of empty array
    }
}
