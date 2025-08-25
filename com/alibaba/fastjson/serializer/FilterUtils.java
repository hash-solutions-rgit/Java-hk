package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;

public class FilterUtils {
  public static boolean apply(JSONSerializer paramJSONSerializer, Object paramObject1, String paramString, Object paramObject2) {
    List<PropertyFilter> list = paramJSONSerializer.getPropertyFiltersDirect();
    if (list == null)
      return true; 
    Iterator<PropertyFilter> iterator = list.iterator();
    while (iterator.hasNext()) {
      if (!((PropertyFilter)iterator.next()).apply(paramObject1, paramString, paramObject2))
        return false; 
    } 
    return true;
  }
  
  public static boolean applyName(JSONSerializer paramJSONSerializer, Object paramObject, String paramString) {
    List<PropertyPreFilter> list = paramJSONSerializer.getPropertyPreFiltersDirect();
    if (list == null)
      return true; 
    Iterator<PropertyPreFilter> iterator = list.iterator();
    while (iterator.hasNext()) {
      if (!((PropertyPreFilter)iterator.next()).apply(paramJSONSerializer, paramObject, paramString))
        return false; 
    } 
    return true;
  }
  
  public static Type getExtratype(DefaultJSONParser paramDefaultJSONParser, Object paramObject, String paramString) {
    Type type;
    List list = paramDefaultJSONParser.getExtraTypeProvidersDirect();
    paramDefaultJSONParser = null;
    if (list == null)
      return null; 
    Iterator<ExtraTypeProvider> iterator = list.iterator();
    while (iterator.hasNext())
      type = ((ExtraTypeProvider)iterator.next()).getExtraType(paramObject, paramString); 
    return type;
  }
  
  public static void processExtra(DefaultJSONParser paramDefaultJSONParser, Object paramObject1, String paramString, Object paramObject2) {
    List list = paramDefaultJSONParser.getExtraProcessorsDirect();
    if (list == null)
      return; 
    Iterator<ExtraProcessor> iterator = list.iterator();
    while (iterator.hasNext())
      ((ExtraProcessor)iterator.next()).processExtra(paramObject1, paramString, paramObject2); 
  }
  
  public static String processKey(JSONSerializer paramJSONSerializer, Object paramObject1, String paramString, Object paramObject2) {
    List<NameFilter> list = paramJSONSerializer.getNameFiltersDirect();
    String str = paramString;
    if (list != null) {
      Iterator<NameFilter> iterator = list.iterator();
      while (true) {
        str = paramString;
        if (iterator.hasNext()) {
          paramString = ((NameFilter)iterator.next()).process(paramObject1, paramString, paramObject2);
          continue;
        } 
        break;
      } 
    } 
    return str;
  }
  
  public static Object processValue(JSONSerializer paramJSONSerializer, Object paramObject1, String paramString, Object paramObject2) {
    List<ValueFilter> list = paramJSONSerializer.getValueFiltersDirect();
    Object object = paramObject2;
    if (list != null) {
      Iterator<ValueFilter> iterator = list.iterator();
      while (true) {
        object = paramObject2;
        if (iterator.hasNext()) {
          paramObject2 = ((ValueFilter)iterator.next()).process(paramObject1, paramString, paramObject2);
          continue;
        } 
        break;
      } 
    } 
    return object;
  }
  
  public static char writeAfter(JSONSerializer paramJSONSerializer, Object paramObject, char paramChar) {
    List<AfterFilter> list = paramJSONSerializer.getAfterFiltersDirect();
    char c = paramChar;
    if (list != null) {
      Iterator<AfterFilter> iterator = list.iterator();
      while (true) {
        c = paramChar;
        if (iterator.hasNext()) {
          paramChar = ((AfterFilter)iterator.next()).writeAfter(paramJSONSerializer, paramObject, paramChar);
          continue;
        } 
        break;
      } 
    } 
    return c;
  }
  
  public static char writeBefore(JSONSerializer paramJSONSerializer, Object paramObject, char paramChar) {
    List<BeforeFilter> list = paramJSONSerializer.getBeforeFiltersDirect();
    char c = paramChar;
    if (list != null) {
      Iterator<BeforeFilter> iterator = list.iterator();
      while (true) {
        c = paramChar;
        if (iterator.hasNext()) {
          paramChar = ((BeforeFilter)iterator.next()).writeBefore(paramJSONSerializer, paramObject, paramChar);
          continue;
        } 
        break;
      } 
    } 
    return c;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\FilterUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */