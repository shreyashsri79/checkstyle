/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="MissingOverrideOnRecordAccessor"/>
  </module>
</module>
*/

package com.puppycrawl.tools.checkstyle.checks.annotation.missingoverrideonrecordaccessor;

/**
 * Record with explicit receiver parameters on accessors and an overload.
 */
public record InputMissingOverrideOnRecordAccessorReceiver(int count, int size) {

    public int count(InputMissingOverrideOnRecordAccessorReceiver this) {
// violation above 'Record component accessor method must include @java.lang.Override annotation.'
        return count;
    }

    public int count(InputMissingOverrideOnRecordAccessorReceiver this, int offset) {
        return count + offset;
    }

    @Override
    public int size(InputMissingOverrideOnRecordAccessorReceiver this) {
        return size;
    }
}
