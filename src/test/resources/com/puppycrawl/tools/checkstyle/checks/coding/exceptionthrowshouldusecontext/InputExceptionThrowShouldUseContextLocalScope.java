/*
ExceptionThrowShouldUseContext


*/

package com.puppycrawl.tools.checkstyle.checks.coding.exceptionthrowshouldusecontext;

public class InputExceptionThrowShouldUseContextLocalScope {

    void localInsideTry() {
        try {
            int value = Integer.parseInt("42");
            System.out.println(value);
        }
        catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid number", ex);
        }
    }

    void nestedTry() {
        try (System.in) {
            String value = new java.util.Scanner(System.in).nextLine();
            try {
                Integer.parseInt(value);
            }
            catch (NumberFormatException ex) {
                // violation below 'Exception throw should always use context variables.'
                throw new IllegalArgumentException("Invalid number", ex);
            }
        }
        catch (Exception ex) {
            throw new IllegalStateException("Invalid input", ex);
        }
    }

    void resourceInsideTry() {
        try (AutoCloseable resource = () -> {}) {
            System.out.println(resource);
        }
        catch (Exception ex) {
            throw new IllegalStateException("Cannot close resource", ex);
        }
    }
}
