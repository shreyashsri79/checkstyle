/*
UnusedTryResourceShouldBeUnnamed


*/

package com.puppycrawl.tools.checkstyle.checks.coding.unusedtryresourceshouldbeunnamed;

import java.util.function.LongSupplier;
import java.util.stream.Stream;

public class InputUnusedTryResourceShouldBeUnnamedMethodReference {
    void methodNameMatchesResource() {
        // violation below 'Unused try resource 'lines' should be unnamed'
        try (var lines = Stream.of("unused")) {
            Stream.of("a\nb").flatMap(String::lines).forEach(System.out::println);
        }
    }

    void resourceAsReceiver() {
        try (var lines = Stream.of("a", "b")) {
            LongSupplier count = lines::count;
            System.out.println(count.getAsLong());
        }
    }
}
