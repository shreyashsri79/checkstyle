/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="MissingJavadocMethod">
      <property name="scope" value="private"/>
      <property name="excludeScope" value="public"/>
      <property name="ignoreSurroundingScopeForExclusion" value="true"/>
    </module>
  </module>
</module>
*/
package com.puppycrawl.tools.checkstyle.checks.javadoc.missingjavadocmethod;

// xdoc section - start
public class Example9 {
  public void run() {} // ok, public methods are excluded

  // violation below 'Missing a Javadoc comment for 'prepare'.'
  protected void prepare() {}

  void process() {} // violation 'Missing a Javadoc comment for 'process'.'

  private void finish() {} // violation 'Missing a Javadoc comment for 'finish'.'
}
// xdoc section - end
