package com.huawei.agconnect.core;

import com.huawei.agconnect.annotation.Singleton;
import java.lang.reflect.Modifier;

public class Service {
  private Class<?> mClass;
  
  private Class<?> mInterface;
  
  private boolean mIsSingleton;
  
  private Service(Class<?> paramClass1, Class<?> paramClass2) {
    this.mInterface = paramClass1;
    this.mClass = paramClass2;
  }
  
  public static Builder builder(Class<?> paramClass) {
    return new Builder(paramClass, paramClass);
  }
  
  public static Builder builder(Class<?> paramClass1, Class<?> paramClass2) {
    return new Builder(paramClass1, paramClass2);
  }
  
  public Class<?> getInterface() {
    return this.mInterface;
  }
  
  public Class<?> getType() {
    return this.mClass;
  }
  
  public boolean isSingleton() {
    return this.mIsSingleton;
  }
  
  public static class Builder {
    Class<?> mClass;
    
    Class<?> mInterface;
    
    private boolean mIsSingleton;
    
    private Builder(Class<?> param1Class1, Class<?> param1Class2) {
      if (param1Class1 != null) {
        if (param1Class2 != null) {
          if (!param1Class2.isInterface() && Modifier.isPublic(param1Class2.getModifiers())) {
            this.mInterface = param1Class1;
            this.mClass = param1Class2;
            this.mIsSingleton = param1Class2.isAnnotationPresent((Class)Singleton.class);
            return;
          } 
          throw new IllegalArgumentException("the clazz parameter must be interface type and public");
        } 
        throw new IllegalArgumentException("the clazz parameter cannot be NULL");
      } 
      throw new IllegalArgumentException("the interface parameter cannot be NULL");
    }
    
    public Service build() {
      Service service = new Service(this.mInterface, this.mClass);
      Service.access$202(service, this.mIsSingleton);
      return service;
    }
    
    public Builder isSingleton(boolean param1Boolean) {
      this.mIsSingleton = param1Boolean;
      return this;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\Service.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */