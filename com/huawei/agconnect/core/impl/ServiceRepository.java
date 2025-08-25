package com.huawei.agconnect.core.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.core.Service;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ServiceRepository {
  private static final String TAG = "ServiceRepository";
  
  private Map<Class<?>, Object> mInstantiateMap = new HashMap<Class<?>, Object>();
  
  private Map<Class<?>, Service> mServiceMap = new HashMap<Class<?>, Service>();
  
  ServiceRepository(List<Service> paramList) {
    if (paramList == null)
      return; 
    for (Service service : paramList)
      this.mServiceMap.put(service.getInterface(), service); 
  }
  
  private Object instantiate(AGConnectInstance paramAGConnectInstance, Service paramService) {
    Class<AGConnectInstance> clazz = paramService.getType();
    if (clazz == null)
      return null; 
    try {
      Constructor constructor = matchConstructor(clazz, new Class[] { Context.class, AGConnectInstance.class });
      if (constructor != null)
        return constructor.newInstance(new Object[] { paramAGConnectInstance.getContext(), paramAGConnectInstance }); 
      constructor = matchConstructor(clazz, new Class[] { Context.class });
      return (constructor != null) ? constructor.newInstance(new Object[] { paramAGConnectInstance.getContext() }) : clazz.newInstance();
    } catch (Exception exception) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Instantiate service exception ");
      stringBuilder.append(exception.getLocalizedMessage());
      Log.e("ServiceRepository", stringBuilder.toString());
      return null;
    } 
  }
  
  private static Constructor matchConstructor(Class paramClass, Class... paramVarArgs) {
    Constructor[] arrayOfConstructor = (Constructor[])paramClass.getDeclaredConstructors();
    int i = arrayOfConstructor.length;
    byte b2 = 0;
    for (byte b1 = 0; b2 < i; b1 = b) {
      Constructor constructor = arrayOfConstructor[b2];
      Class[] arrayOfClass = constructor.getParameterTypes();
      byte b = b1;
      if (arrayOfClass.length == paramVarArgs.length) {
        for (b = 0; b < paramVarArgs.length; b++) {
          if (arrayOfClass[b] == paramVarArgs[b]) {
            b1 = 1;
          } else {
            b1 = 0;
          } 
        } 
        b = b1;
        if (b1 != 0)
          return constructor; 
      } 
      b2++;
    } 
    return null;
  }
  
  public <T> T getService(AGConnectInstance paramAGConnectInstance, Class<?> paramClass) {
    Service service = this.mServiceMap.get(paramClass);
    if (service == null)
      return null; 
    if (service.isSingleton()) {
      Object object1 = this.mInstantiateMap.get(paramClass);
      if (object1 != null)
        return (T)object1; 
    } 
    Object object = instantiate(paramAGConnectInstance, service);
    if (object != null && service.isSingleton())
      this.mInstantiateMap.put(paramClass, object); 
    return (T)object;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\impl\ServiceRepository.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */