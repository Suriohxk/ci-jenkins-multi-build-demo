package com.demo;

public class App {
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println(" CI Jenkins Multi-Build Demo");
        System.out.println("=================================");
        System.out.println("Jenkins Java project is working!");
        System.out.println("Hello from Maven / Ant / Gradle!");

        // Intentional failure for CI demonstration
        int expected = 6;
        int actual = 5;

        if (expected != actual) {
            throw new AssertionError(
                "Test failed: expected " + expected + " but received " + actual
            );
        }
    }
}