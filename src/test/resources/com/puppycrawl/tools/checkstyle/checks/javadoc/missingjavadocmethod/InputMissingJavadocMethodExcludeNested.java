/*
MissingJavadocMethod
minLineCount = (default)-1
allowedAnnotations = (default)Override
scope = protected
excludeScope = protected
ignoreSurroundingScopeForExclusion = true
allowMissingPropertyJavadoc = (default)false
ignoreMethodNamesRegex = (default)null
tokens = (default)METHOD_DEF, CTOR_DEF, ANNOTATION_FIELD_DEF, COMPACT_CTOR_DEF


*/

package com.puppycrawl.tools.checkstyle.checks.javadoc.missingjavadocmethod;

public class InputMissingJavadocMethodExcludeNested {
    protected class ProtectedNested {
        public void visible() {} // violation 'Missing a Javadoc comment for 'visible'.'

        protected void excluded() {}

        private void privateMethod() {}
    }

    private class PrivateNested {
        public void hidden() {}
    }
}
