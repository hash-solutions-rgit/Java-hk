package com.huawei.hms.common.util;

import com.huawei.hms.common.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Objects {
  private Objects() {
    throw new AssertionError("illegal argument");
  }
  
  public static boolean equal(Object paramObject1, Object paramObject2) {
    return (paramObject1 == paramObject2 || (paramObject1 != null && paramObject1.equals(paramObject2)));
  }
  
  public static int hashCode(Object... paramVarArgs) {
    return Arrays.hashCode(paramVarArgs);
  }
  
  public static ToStringHelper toStringHelper(Object paramObject) {
    return new ToStringHelper(paramObject, (byte)0);
  }
  
  public static final class ToStringHelper {
    private final List<String> a;
    
    private final Object b;
    
    private ToStringHelper(Object param1Object) {
      this.b = Preconditions.checkNotNull(param1Object);
      this.a = new ArrayList<String>();
    }
    
    public final ToStringHelper add(String param1String, Object param1Object) {
      param1String = (String)Preconditions.checkNotNull(param1String);
      String str = String.valueOf(param1Object);
      List<String> list = this.a;
      param1Object = new StringBuilder();
      param1Object.append(param1String);
      param1Object.append("=");
      param1Object.append(str);
      list.add(param1Object.toString());
      return this;
    }
    
    public final String toString() {
      StringBuilder stringBuilder = new StringBuilder(100);
      stringBuilder.append(this.b.getClass().getSimpleName());
      stringBuilder.append('{');
      int i = this.a.size();
      for (byte b = 0; b < i; b++) {
        stringBuilder.append(this.a.get(b));
        if (b < i - 1)
          stringBuilder.append(", "); 
      } 
      stringBuilder.append('}');
      return stringBuilder.toString();
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\commo\\util\Objects.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */