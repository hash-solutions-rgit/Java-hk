package com.huawei.hms.feature.dynamic;

import android.os.IBinder;
import java.lang.reflect.Field;

public class ObjectWrapper<T> extends IObjectWrapper.Stub {
  private final T a;
  
  private ObjectWrapper(T paramT) {
    this.a = paramT;
  }
  
  public static <T> T unwrap(IObjectWrapper paramIObjectWrapper) {
    if (paramIObjectWrapper instanceof ObjectWrapper)
      return ((ObjectWrapper)paramIObjectWrapper).a; 
    IBinder iBinder = paramIObjectWrapper.asBinder();
    Field[] arrayOfField = iBinder.getClass().getDeclaredFields();
    int j = arrayOfField.length;
    byte b = 0;
    int i;
    for (i = 0; b < j; i = k) {
      int k = i;
      if (!arrayOfField[b].isSynthetic())
        k = i + 1; 
      b++;
    } 
    if (i == 1) {
      if (!arrayOfField[0].isAccessible()) {
        arrayOfField[0].setAccessible(true);
        try {
          return (T)arrayOfField[0].get(iBinder);
        } catch (Exception exception) {
          throw new IllegalArgumentException("Get binder failed: null or not permitted.");
        } 
      } 
      throw new IllegalArgumentException("The field is accessible.");
    } 
    StringBuilder stringBuilder = new StringBuilder("Got ");
    stringBuilder.append(exception.length);
    stringBuilder.append(" fields, The number of field number should be 1.");
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public static <T> IObjectWrapper wrap(T paramT) {
    return new ObjectWrapper<T>(paramT);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\ObjectWrapper.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */