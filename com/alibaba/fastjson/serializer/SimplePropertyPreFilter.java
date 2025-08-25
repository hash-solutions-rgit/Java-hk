package com.alibaba.fastjson.serializer;

import java.util.HashSet;
import java.util.Set;

public class SimplePropertyPreFilter implements PropertyPreFilter {
  private final Class<?> clazz;
  
  private final Set<String> excludes = new HashSet<String>();
  
  private final Set<String> includes = new HashSet<String>();
  
  public SimplePropertyPreFilter(Class<?> paramClass, String... paramVarArgs) {
    this.clazz = paramClass;
    int i = paramVarArgs.length;
    for (byte b = 0; b < i; b++) {
      String str = paramVarArgs[b];
      if (str != null)
        this.includes.add(str); 
    } 
  }
  
  public SimplePropertyPreFilter(String... paramVarArgs) {
    this(null, paramVarArgs);
  }
  
  public boolean apply(JSONSerializer paramJSONSerializer, Object paramObject, String paramString) {
    if (paramObject == null)
      return true; 
    Class<?> clazz = this.clazz;
    return (clazz != null && !clazz.isInstance(paramObject)) ? true : (this.excludes.contains(paramString) ? false : ((this.includes.size() == 0 || this.includes.contains(paramString))));
  }
  
  public Class<?> getClazz() {
    return this.clazz;
  }
  
  public Set<String> getExcludes() {
    return this.excludes;
  }
  
  public Set<String> getIncludes() {
    return this.includes;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\SimplePropertyPreFilter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */