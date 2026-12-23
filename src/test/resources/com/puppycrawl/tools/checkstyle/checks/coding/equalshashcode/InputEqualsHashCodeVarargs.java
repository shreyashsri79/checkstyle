/*
EqualsHashCode


*/

package com.puppycrawl.tools.checkstyle.checks.coding.equalshashcode;

public class InputEqualsHashCodeVarargs {
    public boolean equals(Object... values) {
        return false;
    }

    static class WithHashCode {
        public boolean equals(java.lang.Object... values) {
            return false;
        }

        // violation below 'without corresponding definition of 'equals()'.'
        public int hashCode() {
            return 1;
        }
    }
}
