package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.util.IOUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateSerializer implements ObjectSerializer {
  public static final DateSerializer instance = new DateSerializer();
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    Object object;
    paramObject2 = paramJSONSerializer.getWriter();
    if (paramObject1 == null) {
      paramObject2.writeNull();
      return;
    } 
    if (paramObject2.isEnabled(SerializerFeature.WriteClassName) && paramObject1.getClass() != paramType) {
      if (paramObject1.getClass() == Date.class) {
        paramObject2.write("new Date(");
        paramObject2.writeLongAndChar(((Date)paramObject1).getTime(), ')');
      } else {
        paramObject2.write('{');
        paramObject2.writeFieldName(JSON.DEFAULT_TYPE_KEY);
        paramJSONSerializer.write(paramObject1.getClass().getName());
        paramObject2.writeFieldValue(',', "val", ((Date)paramObject1).getTime());
        paramObject2.write('}');
      } 
      return;
    } 
    Date date = (Date)paramObject1;
    if (paramObject2.isEnabled(SerializerFeature.WriteDateUseDateFormat)) {
      paramObject1 = paramJSONSerializer.getDateFormat();
      object = paramObject1;
      if (paramObject1 == null)
        object = new SimpleDateFormat(JSON.DEFFAULT_DATE_FORMAT); 
      paramObject2.writeString(object.format(date));
      return;
    } 
    long l = date.getTime();
    if (object.isEnabled(SerializerFeature.UseISO8601DateFormat)) {
      if (object.isEnabled(SerializerFeature.UseSingleQuotes)) {
        paramObject2.append('\'');
      } else {
        paramObject2.append('"');
      } 
      paramObject1 = Calendar.getInstance();
      paramObject1.setTimeInMillis(l);
      int k = paramObject1.get(1);
      int i2 = paramObject1.get(2) + 1;
      int n = paramObject1.get(5);
      int j = paramObject1.get(11);
      int i1 = paramObject1.get(12);
      int i = paramObject1.get(13);
      int m = paramObject1.get(14);
      if (m != 0) {
        paramObject1 = "0000-00-00T00:00:00.000".toCharArray();
        IOUtils.getChars(m, 23, (char[])paramObject1);
        IOUtils.getChars(i, 19, (char[])paramObject1);
        IOUtils.getChars(i1, 16, (char[])paramObject1);
        IOUtils.getChars(j, 13, (char[])paramObject1);
        IOUtils.getChars(n, 10, (char[])paramObject1);
        IOUtils.getChars(i2, 7, (char[])paramObject1);
        IOUtils.getChars(k, 4, (char[])paramObject1);
      } else if (i == 0 && i1 == 0 && j == 0) {
        paramObject1 = "0000-00-00".toCharArray();
        IOUtils.getChars(n, 10, (char[])paramObject1);
        IOUtils.getChars(i2, 7, (char[])paramObject1);
        IOUtils.getChars(k, 4, (char[])paramObject1);
      } else {
        paramObject1 = "0000-00-00T00:00:00".toCharArray();
        IOUtils.getChars(i, 19, (char[])paramObject1);
        IOUtils.getChars(i1, 16, (char[])paramObject1);
        IOUtils.getChars(j, 13, (char[])paramObject1);
        IOUtils.getChars(n, 10, (char[])paramObject1);
        IOUtils.getChars(i2, 7, (char[])paramObject1);
        IOUtils.getChars(k, 4, (char[])paramObject1);
      } 
      paramObject2.write((char[])paramObject1);
      if (object.isEnabled(SerializerFeature.UseSingleQuotes)) {
        paramObject2.append('\'');
      } else {
        paramObject2.append('"');
      } 
    } else {
      paramObject2.writeLong(l);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\DateSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */