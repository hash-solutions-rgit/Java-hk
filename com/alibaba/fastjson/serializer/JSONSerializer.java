package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONStreamAware;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

public class JSONSerializer {
  private List<AfterFilter> afterFilters = null;
  
  private List<BeforeFilter> beforeFilters = null;
  
  private final SerializeConfig config;
  
  private SerialContext context;
  
  private DateFormat dateFormat;
  
  private String dateFormatPattern;
  
  private String indent = "\t";
  
  private int indentCount = 0;
  
  private List<NameFilter> nameFilters = null;
  
  private final SerializeWriter out;
  
  private List<PropertyFilter> propertyFilters = null;
  
  private List<PropertyPreFilter> propertyPreFilters = null;
  
  private IdentityHashMap<Object, SerialContext> references = null;
  
  private List<ValueFilter> valueFilters = null;
  
  public JSONSerializer() {
    this(new SerializeWriter(), SerializeConfig.getGlobalInstance());
  }
  
  public JSONSerializer(SerializeConfig paramSerializeConfig) {
    this(new SerializeWriter(), paramSerializeConfig);
  }
  
  public JSONSerializer(SerializeWriter paramSerializeWriter) {
    this(paramSerializeWriter, SerializeConfig.getGlobalInstance());
  }
  
  public JSONSerializer(SerializeWriter paramSerializeWriter, SerializeConfig paramSerializeConfig) {
    this.out = paramSerializeWriter;
    this.config = paramSerializeConfig;
  }
  
  public static final void write(SerializeWriter paramSerializeWriter, Object paramObject) {
    (new JSONSerializer(paramSerializeWriter)).write(paramObject);
  }
  
  public static final void write(Writer paramWriter, Object paramObject) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      jSONSerializer.write(paramObject);
      serializeWriter.writeTo(paramWriter);
      serializeWriter.close();
      return;
    } catch (IOException iOException) {
      paramObject = new JSONException();
      super(iOException.getMessage(), iOException);
      throw paramObject;
    } finally {}
    serializeWriter.close();
    throw paramWriter;
  }
  
  public void close() {
    this.out.close();
  }
  
  public void config(SerializerFeature paramSerializerFeature, boolean paramBoolean) {
    this.out.config(paramSerializerFeature, paramBoolean);
  }
  
  public boolean containsReference(Object paramObject) {
    IdentityHashMap<Object, SerialContext> identityHashMap = this.references;
    return (identityHashMap == null) ? false : identityHashMap.containsKey(paramObject);
  }
  
  public void decrementIdent() {
    this.indentCount--;
  }
  
  public List<AfterFilter> getAfterFilters() {
    if (this.afterFilters == null)
      this.afterFilters = new ArrayList<AfterFilter>(); 
    return this.afterFilters;
  }
  
  public List<AfterFilter> getAfterFiltersDirect() {
    return this.afterFilters;
  }
  
  public List<BeforeFilter> getBeforeFilters() {
    if (this.beforeFilters == null)
      this.beforeFilters = new ArrayList<BeforeFilter>(); 
    return this.beforeFilters;
  }
  
  public List<BeforeFilter> getBeforeFiltersDirect() {
    return this.beforeFilters;
  }
  
  public SerialContext getContext() {
    return this.context;
  }
  
  public DateFormat getDateFormat() {
    if (this.dateFormat == null && this.dateFormatPattern != null)
      this.dateFormat = new SimpleDateFormat(this.dateFormatPattern); 
    return this.dateFormat;
  }
  
  public String getDateFormatPattern() {
    DateFormat dateFormat = this.dateFormat;
    return (dateFormat instanceof SimpleDateFormat) ? ((SimpleDateFormat)dateFormat).toPattern() : this.dateFormatPattern;
  }
  
  public int getIndentCount() {
    return this.indentCount;
  }
  
  public SerializeConfig getMapping() {
    return this.config;
  }
  
  public List<NameFilter> getNameFilters() {
    if (this.nameFilters == null)
      this.nameFilters = new ArrayList<NameFilter>(); 
    return this.nameFilters;
  }
  
  public List<NameFilter> getNameFiltersDirect() {
    return this.nameFilters;
  }
  
  public ObjectSerializer getObjectWriter(Class<?> paramClass) {
    ObjectSerializer objectSerializer2 = (ObjectSerializer)this.config.get(paramClass);
    ObjectSerializer objectSerializer1 = objectSerializer2;
    if (objectSerializer2 == null) {
      if (Map.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, MapSerializer.instance);
      } else if (List.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, ListSerializer.instance);
      } else if (Collection.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, CollectionSerializer.instance);
      } else if (Date.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, DateSerializer.instance);
      } else if (JSONAware.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, JSONAwareSerializer.instance);
      } else if (JSONSerializable.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, JSONSerializableSerializer.instance);
      } else if (JSONStreamAware.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, JSONStreamAwareSerializer.instance);
      } else if (paramClass.isEnum() || (paramClass.getSuperclass() != null && paramClass.getSuperclass().isEnum())) {
        this.config.put(paramClass, EnumSerializer.instance);
      } else if (paramClass.isArray()) {
        Class<?> clazz = paramClass.getComponentType();
        objectSerializer1 = getObjectWriter(clazz);
        this.config.put(paramClass, new ArraySerializer(clazz, objectSerializer1));
      } else if (Throwable.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, new ExceptionSerializer(paramClass));
      } else if (TimeZone.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, TimeZoneCodec.instance);
      } else if (Charset.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, CharsetCodec.instance);
      } else if (Enumeration.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, EnumerationSeriliazer.instance);
      } else if (Calendar.class.isAssignableFrom(paramClass)) {
        this.config.put(paramClass, CalendarCodec.instance);
      } else {
        Class[] arrayOfClass = paramClass.getInterfaces();
        int i = arrayOfClass.length;
        boolean bool = false;
        byte b = 0;
        while (true) {
          boolean bool1 = true;
          if (b < i) {
            Class clazz = arrayOfClass[b];
            if (clazz.getName().equals("net.sf.cglib.proxy.Factory") || clazz.getName().equals("org.springframework.cglib.proxy.Factory")) {
              b = 0;
              bool = true;
              break;
            } 
            if (clazz.getName().equals("javassist.util.proxy.ProxyObject")) {
              b = bool1;
              break;
            } 
            b++;
            continue;
          } 
          b = 0;
          break;
        } 
        if (bool || b != 0) {
          objectSerializer1 = getObjectWriter(paramClass.getSuperclass());
          this.config.put(paramClass, objectSerializer1);
          return objectSerializer1;
        } 
        if (Proxy.isProxyClass(paramClass)) {
          SerializeConfig serializeConfig = this.config;
          serializeConfig.put(paramClass, serializeConfig.createJavaBeanSerializer(paramClass));
        } else {
          SerializeConfig serializeConfig = this.config;
          serializeConfig.put(paramClass, serializeConfig.createJavaBeanSerializer(paramClass));
        } 
      } 
      objectSerializer1 = (ObjectSerializer)this.config.get(paramClass);
    } 
    return objectSerializer1;
  }
  
  public List<PropertyFilter> getPropertyFilters() {
    if (this.propertyFilters == null)
      this.propertyFilters = new ArrayList<PropertyFilter>(); 
    return this.propertyFilters;
  }
  
  public List<PropertyFilter> getPropertyFiltersDirect() {
    return this.propertyFilters;
  }
  
  public List<PropertyPreFilter> getPropertyPreFilters() {
    if (this.propertyPreFilters == null)
      this.propertyPreFilters = new ArrayList<PropertyPreFilter>(); 
    return this.propertyPreFilters;
  }
  
  public List<PropertyPreFilter> getPropertyPreFiltersDirect() {
    return this.propertyPreFilters;
  }
  
  public SerialContext getSerialContext(Object paramObject) {
    IdentityHashMap<Object, SerialContext> identityHashMap = this.references;
    return (identityHashMap == null) ? null : identityHashMap.get(paramObject);
  }
  
  public List<ValueFilter> getValueFilters() {
    if (this.valueFilters == null)
      this.valueFilters = new ArrayList<ValueFilter>(); 
    return this.valueFilters;
  }
  
  public List<ValueFilter> getValueFiltersDirect() {
    return this.valueFilters;
  }
  
  public SerializeWriter getWriter() {
    return this.out;
  }
  
  public void incrementIndent() {
    this.indentCount++;
  }
  
  public boolean isEnabled(SerializerFeature paramSerializerFeature) {
    return this.out.isEnabled(paramSerializerFeature);
  }
  
  public final boolean isWriteClassName(Type paramType, Object paramObject) {
    if (!this.out.isEnabled(SerializerFeature.WriteClassName))
      return false; 
    if (paramType == null && isEnabled(SerializerFeature.NotWriteRootClassName)) {
      boolean bool;
      if (this.context.getParent() == null) {
        bool = true;
      } else {
        bool = false;
      } 
      if (bool)
        return false; 
    } 
    return true;
  }
  
  public void println() {
    this.out.write('\n');
    for (byte b = 0; b < this.indentCount; b++)
      this.out.write(this.indent); 
  }
  
  public void setContext(SerialContext paramSerialContext) {
    this.context = paramSerialContext;
  }
  
  public void setContext(SerialContext paramSerialContext, Object paramObject1, Object paramObject2, int paramInt) {
    if (isEnabled(SerializerFeature.DisableCircularReferenceDetect))
      return; 
    this.context = new SerialContext(paramSerialContext, paramObject1, paramObject2, paramInt);
    if (this.references == null)
      this.references = new IdentityHashMap<Object, SerialContext>(); 
    this.references.put(paramObject1, this.context);
  }
  
  public void setDateFormat(String paramString) {
    this.dateFormatPattern = paramString;
    if (this.dateFormat != null)
      this.dateFormat = null; 
  }
  
  public void setDateFormat(DateFormat paramDateFormat) {
    this.dateFormat = paramDateFormat;
    if (this.dateFormatPattern != null)
      this.dateFormatPattern = null; 
  }
  
  public String toString() {
    return this.out.toString();
  }
  
  public final void write(Object paramObject) {
    if (paramObject == null) {
      this.out.writeNull();
      return;
    } 
    ObjectSerializer objectSerializer = getObjectWriter(paramObject.getClass());
    try {
      objectSerializer.write(this, paramObject, null, null);
      return;
    } catch (IOException iOException) {
      throw new JSONException(iOException.getMessage(), iOException);
    } 
  }
  
  public final void write(String paramString) {
    StringCodec.instance.write(this, paramString);
  }
  
  protected final void writeKeyValue(char paramChar, String paramString, Object paramObject) {
    if (paramChar != '\000')
      this.out.write(paramChar); 
    this.out.writeFieldName(paramString);
    write(paramObject);
  }
  
  public void writeNull() {
    this.out.writeNull();
  }
  
  public void writeReference(Object paramObject) {
    SerialContext serialContext2 = getContext();
    if (paramObject == serialContext2.getObject()) {
      this.out.write("{\"$ref\":\"@\"}");
      return;
    } 
    SerialContext serialContext3 = serialContext2.getParent();
    SerialContext serialContext1 = serialContext2;
    if (serialContext3 != null) {
      serialContext1 = serialContext2;
      if (paramObject == serialContext3.getObject()) {
        this.out.write("{\"$ref\":\"..\"}");
        return;
      } 
    } 
    while (true) {
      if (serialContext1.getParent() == null) {
        if (paramObject == serialContext1.getObject()) {
          this.out.write("{\"$ref\":\"$\"}");
          return;
        } 
        paramObject = getSerialContext(paramObject).getPath();
        this.out.write("{\"$ref\":\"");
        this.out.write((String)paramObject);
        this.out.write("\"}");
        return;
      } 
      serialContext1 = serialContext1.getParent();
    } 
  }
  
  public final void writeWithFieldName(Object paramObject1, Object paramObject2) {
    writeWithFieldName(paramObject1, paramObject2, null, 0);
  }
  
  public final void writeWithFieldName(Object paramObject1, Object paramObject2, Type paramType, int paramInt) {
    if (paramObject1 == null)
      try {
        this.out.writeNull();
        return;
      } catch (IOException iOException) {
        throw new JSONException(iOException.getMessage(), iOException);
      }  
    getObjectWriter(iOException.getClass()).write(this, iOException, paramObject2, paramType);
  }
  
  public final void writeWithFormat(Object paramObject, String paramString) {
    if (paramObject instanceof Date) {
      DateFormat dateFormat2 = getDateFormat();
      DateFormat dateFormat1 = dateFormat2;
      if (dateFormat2 == null)
        dateFormat1 = new SimpleDateFormat(paramString); 
      paramObject = dateFormat1.format((Date)paramObject);
      this.out.writeString((String)paramObject);
      return;
    } 
    write(paramObject);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\JSONSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */