/*
ThrowsCount
max = 2
ignorePrivateMethods = (default)true


*/

package com.puppycrawl.tools.checkstyle.checks.design.throwscount;

import java.io.IOException;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.sql.SQLException;

public class InputThrowsCountTypeUseAnnotations {
    @Target(ElementType.TYPE_USE)
    @interface Marker {}

    void atLimit() throws @Marker IOException, @Marker SQLException {}

    // violation below 'Throws count is 3 (max allowed is 2)'
    void overLimit() throws @Marker IOException, @Marker SQLException, RuntimeException {}
}
