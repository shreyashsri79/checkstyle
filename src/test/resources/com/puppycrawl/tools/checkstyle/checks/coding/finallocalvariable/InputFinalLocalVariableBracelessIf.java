/*
FinalLocalVariable
validateEnhancedForLoopVariable = (default)false
validateUnnamedVariables = (default)false
tokens = (default)IDENT,CTOR_DEF,METHOD_DEF,SLIST,OBJBLOCK,COMPACT_COMPILATION_UNIT,LITERAL_BREAK, \
          LITERAL_FOR,VARIABLE_DEF,EXPR

*/
package com.puppycrawl.tools.checkstyle.checks.coding.finallocalvariable;

public class InputFinalLocalVariableBracelessIf {
    void bothBraceless(int k) {
        int u; // violation "Variable 'u' should be declared final"
        if (k > 0) u = 1;
        else u = 2;
        System.out.println(u);
    }

    void bracedElse(int k) {
        int u5; // violation "Variable 'u5' should be declared final"
        if (k > 0) u5 = 1;
        else { u5 = 2; }
    }

    void elseIfChain(int k) {
        int u3; // violation "Variable 'u3' should be declared final"
        if (k > 0) u3 = 1;
        else if (k > 2) u3 = 2;
        else u3 = 3;
    }

    void noElse(int k) {
        int u4; // violation "Variable 'u4' should be declared final"
        if (k > 0) u4 = 1;
    }

    void reassignedAfterIf(int k) {
        int value;
        if (k > 0) value = 1;
        else value = 2;
        value = 3;
    }

    void assignedTwiceInBranch(int k) {
        int value;
        if (k > 0) value = (value = 1) + 2;
        else value = 3;
    }

    void assignedInCondition(int k) {
        int value;
        if ((value = k) > 0) System.out.println(value);
        else value = 2;
    }
}
