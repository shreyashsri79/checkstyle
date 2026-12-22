/*
FallThrough
checkLastCaseGroup = (default)false
reliefPattern = (default)falls?[ -]?thr(u|ough)


*/

package com.puppycrawl.tools.checkstyle.checks.coding.fallthrough;

public class InputFallThroughNestedSwitch {
    int run(int outer, int inner) {
        switch (outer) {
            case 1:
                switch (inner) {
                    case 0: return 10;
                }
            case 2: // violation 'Fall through from previous branch of the switch statement.'
                return 20;
            default:
                return 30;
        }
    }

    void rules(int outer, int inner) {
        top: switch (outer) {
            case 1:
                switch (inner) {
                    case 0 -> { return; }
                }
            case 2: // violation 'Fall through from previous branch of the switch statement.'
                switch (inner) {
                    case 0 -> throw new IllegalArgumentException();
                    default -> { break top; }
                }
            case 3:
                switch (inner) {
                    case 0 -> System.out.println(inner);
                    default -> { return; }
                }
            case 4: // violation 'Fall through from previous branch of the switch statement.'
                switch (inner) {
                    case 0 -> { break; }
                    default -> { return; }
                }
            default: // violation 'Fall through from previous branch of the switch statement.'
                break;
        }
    }

    enum Choice { YES, NO }
    record Point(int x) { }

    void exhaustive(int outer, Object value, Choice choice, Point point) {
        switch (outer) {
            case 1:
                switch (value) {
                    case String s when s.isEmpty(): return;
                    case Object o: throw new IllegalArgumentException();
                }
            case 2:
                switch (value) {
                    case Object o -> { return; }
                }
            case 3:
                switch (choice) {
                    case null: throw new IllegalArgumentException();
                    case YES, NO: return;
                }
            case 4:
                switch (outer) {
                    case 0:
                    default:
                        return;
                }
            case 5:
                switch (point) {
                    case Point(int x): return;
                }
            default:
                break;
        }
    }
}
