package androidx.annotation.experimental;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({ElementType.ANNOTATION_TYPE})
public @interface Experimental {
  Level level() default Level.ERROR;
  
  public enum Level {
    ERROR, WARNING;
    
    private static final Level[] $VALUES;
    
    static {
      Level level1 = new Level("WARNING", 0);
      WARNING = level1;
      Level level2 = new Level("ERROR", 1);
      ERROR = level2;
      $VALUES = new Level[] { level1, level2 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\annotation\experimental\Experimental.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */