package com.huawei.agconnect.core.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.huawei.agconnect.core.ServiceRegistrar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ServiceRegistrarParser {
  private static final int DEFAULT_PRIORITY = 1000;
  
  private static final String SERVICE_FLAG = "com.huawei.agconnect.core.ServiceRegistrar";
  
  private static final String TAG = "ServiceRegistrarParser";
  
  private Context mContext;
  
  ServiceRegistrarParser(Context paramContext) {
    this.mContext = paramContext;
  }
  
  private Bundle getMetaData() {
    PackageManager packageManager = this.mContext.getPackageManager();
    if (packageManager == null)
      return null; 
    try {
      ComponentName componentName = new ComponentName();
      this(this.mContext, ServiceDiscovery.class);
      ServiceInfo serviceInfo = packageManager.getServiceInfo(componentName, 128);
      if (serviceInfo == null) {
        Log.e("ServiceRegistrarParser", "Can not found ServiceDiscovery service.");
      } else {
        return serviceInfo.metaData;
      } 
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("get ServiceDiscovery exception.");
      stringBuilder.append(nameNotFoundException.getLocalizedMessage());
      Log.e("ServiceRegistrarParser", stringBuilder.toString());
    } 
    return null;
  }
  
  private List<String> getServiceList() {
    ArrayList<String> arrayList = new ArrayList();
    Bundle bundle = getMetaData();
    if (bundle == null)
      return arrayList; 
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    for (String str : bundle.keySet()) {
      if ("com.huawei.agconnect.core.ServiceRegistrar".equals(bundle.getString(str))) {
        String[] arrayOfString = str.split(":");
        if (arrayOfString.length == 2) {
          try {
            hashMap.put(arrayOfString[0], Integer.valueOf(arrayOfString[1]));
          } catch (NumberFormatException numberFormatException) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("registrar configuration format error:");
            stringBuilder.append(numberFormatException.getMessage());
            Log.e("ServiceRegistrarParser", stringBuilder.toString());
          } 
          continue;
        } 
        if (stringBuilder.length == 1) {
          hashMap.put(stringBuilder[0], Integer.valueOf(1000));
          continue;
        } 
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("registrar configuration error, ");
        stringBuilder.append((String)numberFormatException);
        Log.e("ServiceRegistrarParser", stringBuilder.toString());
      } 
    } 
    ArrayList<?> arrayList1 = new ArrayList(hashMap.entrySet());
    Collections.sort(arrayList1, new ValueComparator());
    Iterator<?> iterator = arrayList1.iterator();
    while (iterator.hasNext())
      arrayList.add((String)((Map.Entry)iterator.next()).getKey()); 
    return arrayList;
  }
  
  private <T extends ServiceRegistrar> T instantiate(String paramString) {
    try {
      StringBuilder stringBuilder;
      Class<?> clazz = Class.forName(paramString);
      if (!ServiceRegistrar.class.isAssignableFrom(clazz)) {
        stringBuilder = new StringBuilder();
        this();
        stringBuilder.append(clazz);
        stringBuilder.append(" must extends from ServiceRegistrar.");
        Log.e("ServiceRegistrarParser", stringBuilder.toString());
        return null;
      } 
      return (T)Class.forName((String)stringBuilder).newInstance();
    } catch (ClassNotFoundException classNotFoundException) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Can not found service class, ");
      stringBuilder.append(classNotFoundException.getMessage());
      Log.e("ServiceRegistrarParser", stringBuilder.toString());
    } catch (Exception exception) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("instantiate service class exception ");
      stringBuilder.append(exception.getLocalizedMessage());
      Log.e("ServiceRegistrarParser", stringBuilder.toString());
    } 
    return null;
  }
  
  public List<Service> getServices() {
    List<String> list = getServiceList();
    ArrayList<Service> arrayList = new ArrayList();
    Iterator<String> iterator = list.iterator();
    while (iterator.hasNext()) {
      ServiceRegistrar serviceRegistrar = (ServiceRegistrar)instantiate(iterator.next());
      if (serviceRegistrar != null) {
        serviceRegistrar.initialize(this.mContext);
        List list1 = serviceRegistrar.getServices(this.mContext);
        if (list1 != null)
          arrayList.addAll(list1); 
      } 
    } 
    return arrayList;
  }
  
  private static class ValueComparator implements Comparator<Map.Entry<String, Integer>>, Serializable {
    private static final long serialVersionUID = 44523L;
    
    private ValueComparator() {}
    
    public int compare(Map.Entry<String, Integer> param1Entry1, Map.Entry<String, Integer> param1Entry2) {
      return ((Integer)param1Entry1.getValue()).intValue() - ((Integer)param1Entry2.getValue()).intValue();
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\impl\ServiceRegistrarParser.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */