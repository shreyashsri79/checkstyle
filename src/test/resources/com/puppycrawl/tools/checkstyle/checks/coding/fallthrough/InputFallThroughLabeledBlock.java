/*
FallThrough
checkLastCaseGroup = (default)false
reliefPattern = (default)falls?[ -]?thr(u|ough)


*/

package com.puppycrawl.tools.checkstyle.checks.coding.fallthrough;

public class InputFallThroughLabeledBlock {
    void run(int n) {
        switch (n) {
            case 1:
                local: {
                    if (n > 0) break local;
                    return;
                }
            case 2: // violation 'Fall through from previous branch of the switch statement.'
                break;
        }
    }

    void targets(int n) {
        outer: switch (n) {
            case 1:
                local: {
                    break local;
                }
            case 2: // violation 'Fall through from previous branch of the switch statement.'
                local: {
                    if (n > 0) break outer;
                    return;
                }
            case 3:
                local: {
                    inner: {
                        if (n > 0) break inner;
                    }
                    break;
                }
            case 4:
                local: {
                    while (n > 0) {
                        if (n == 4) break local;
                        n--;
                    }
                    return;
                }
            case 5: // violation 'Fall through from previous branch of the switch statement.'
                local: {
                    try {
                        break local;
                    } finally {
                        return;
                    }
                }
            case 6:
                local: {
                    class Nested {
                        void run() {
                            local: { break local; }
                        }
                    }
                    return;
                }
            default:
                break;
        }
    }
}
