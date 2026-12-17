/*
ExplicitInitialization
onlyObjectReferences = (default)false


*/

package com.puppycrawl.tools.checkstyle.checks.coding.explicitinitialization;

public class InputExplicitInitializationZeroCharEscapes {
    char unicode = '\u0000'; // violation ''unicode' explicitly initialized'
    char longOctal = '\000'; // violation ''longOctal' explicitly initialized'
    char shortOctal = '\00'; // violation ''shortOctal' explicitly initialized'
    char zero = '\0'; // violation ''zero' explicitly initialized'
    char repeatedU = '\uu0000'; // violation ''repeatedU' explicitly initialized'
    char nonzeroUnicode = '\u0001';
    char nonzeroOctal = '\1';
    char paddedOctal = '\001';
    char digit = '0';
    char backslash = '\\';
}
