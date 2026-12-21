/*
SuppressWithNearbyTextFilter
nearbyTextPattern = SUPPRESS (\\w+) - ([+-]\\d+)(?= Lines)
checkPattern = $1
messagePattern = (default)(null)
idPattern = (default)(null)
lineRange = $2

com.puppycrawl.tools.checkstyle.checks.TodoCommentCheck
format = (default)TODO\:


*/

package com.puppycrawl.tools.checkstyle.filters.suppresswithnearbytextfilter;

public class InputSuppressWithNearbyTextFilterLookahead {
    // SUPPRESS TodoComment - +1 Lines
    // TODO: first task // filtered violation 'Comment matches to-do format'
    // TODO: second task // violation 'Comment matches to-do format'
}
