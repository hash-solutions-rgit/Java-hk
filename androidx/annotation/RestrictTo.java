package androidx.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
public @interface RestrictTo {
  Scope[] value();
  
  public enum Scope {
    GROUP_ID, LIBRARY, LIBRARY_GROUP, LIBRARY_GROUP_PREFIX, SUBCLASSES, TESTS;
    
    private static final Scope[] $VALUES;
    
    static {
      Scope scope5 = new Scope("LIBRARY", 0);
      LIBRARY = scope5;
      Scope scope6 = new Scope("LIBRARY_GROUP", 1);
      LIBRARY_GROUP = scope6;
      Scope scope1 = new Scope("LIBRARY_GROUP_PREFIX", 2);
      LIBRARY_GROUP_PREFIX = scope1;
      Scope scope4 = new Scope("GROUP_ID", 3);
      GROUP_ID = scope4;
      Scope scope2 = new Scope("TESTS", 4);
      TESTS = scope2;
      Scope scope3 = new Scope("SUBCLASSES", 5);
      SUBCLASSES = scope3;
      $VALUES = new Scope[] { scope5, scope6, scope1, scope4, scope2, scope3 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\annotation\RestrictTo.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */