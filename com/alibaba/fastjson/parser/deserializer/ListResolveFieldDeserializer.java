package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

public final class ListResolveFieldDeserializer extends FieldDeserializer {
  private final int index;
  
  private final List list;
  
  private final DefaultJSONParser parser;
  
  public ListResolveFieldDeserializer(DefaultJSONParser paramDefaultJSONParser, List paramList, int paramInt) {
    super(null, null);
    this.parser = paramDefaultJSONParser;
    this.index = paramInt;
    this.list = paramList;
  }
  
  public void parseField(DefaultJSONParser paramDefaultJSONParser, Object paramObject, Type paramType, Map<String, Object> paramMap) {}
  
  public void setValue(Object paramObject1, Object paramObject2) {
    this.list.set(this.index, paramObject2);
    paramObject1 = this.list;
    if (paramObject1 instanceof JSONArray) {
      JSONArray jSONArray = (JSONArray)paramObject1;
      Object object = jSONArray.getRelatedArray();
      if (object != null && Array.getLength(object) > this.index) {
        paramObject1 = paramObject2;
        if (jSONArray.getComponentType() != null)
          paramObject1 = TypeUtils.cast(paramObject2, jSONArray.getComponentType(), this.parser.getConfig()); 
        Array.set(object, this.index, paramObject1);
      } 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\ListResolveFieldDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */