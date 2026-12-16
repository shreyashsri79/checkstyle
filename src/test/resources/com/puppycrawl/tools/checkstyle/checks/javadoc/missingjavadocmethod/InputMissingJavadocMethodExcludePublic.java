/*
MissingJavadocMethod
minLineCount = (default)-1
allowedAnnotations = (default)Override
scope = private
excludeScope = public
ignoreSurroundingScopeForExclusion = true
allowMissingPropertyJavadoc = (default)false
ignoreMethodNamesRegex = (default)null
tokens = (default)METHOD_DEF, CTOR_DEF, ANNOTATION_FIELD_DEF, COMPACT_CTOR_DEF


*/

package com.puppycrawl.tools.checkstyle.checks.javadoc.missingjavadocmethod;

public class InputMissingJavadocMethodExcludePublic {
    public void publicMethod() {}

    // violation below 'Missing a Javadoc comment for 'protectedMethod'.'
    protected void protectedMethod() {}

    // violation below 'Missing a Javadoc comment for 'packageMethod'.'
    void packageMethod() {}

    // violation below 'Missing a Javadoc comment for 'privateMethod'.'
    private void privateMethod() {}
}
