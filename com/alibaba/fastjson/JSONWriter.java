package com.alibaba.fastjson;

import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

public class JSONWriter implements Closeable, Flushable {
  private JSONStreamContext context;
  
  private JSONSerializer serializer;
  
  private SerializeWriter writer;
  
  public JSONWriter(Writer paramWriter) {
    SerializeWriter serializeWriter = new SerializeWriter(paramWriter);
    this.writer = serializeWriter;
    this.serializer = new JSONSerializer(serializeWriter);
  }
  
  private void afterWriter() {
    short s;
    JSONStreamContext jSONStreamContext = this.context;
    if (jSONStreamContext == null)
      return; 
    switch (jSONStreamContext.getState()) {
      default:
        s = -1;
        if (s != -1)
          this.context.setState(s); 
        return;
      case 1004:
        s = 1005;
        break;
      case 1002:
        s = 1003;
        break;
      case 1001:
      case 1003:
        s = 1002;
        break;
    } 
    if (s != -1)
      this.context.setState(s); 
  }
  
  private void beforeWrite() {
    JSONStreamContext jSONStreamContext = this.context;
    if (jSONStreamContext == null)
      return; 
    int i = jSONStreamContext.getState();
    if (i != 1002) {
      if (i != 1003) {
        if (i == 1005)
          this.writer.write(','); 
      } else {
        this.writer.write(',');
      } 
    } else {
      this.writer.write(':');
    } 
  }
  
  private void beginStructure() {
    StringBuilder stringBuilder;
    int i = this.context.getState();
    switch (i) {
      default:
        stringBuilder = new StringBuilder();
        stringBuilder.append("illegal state : ");
        stringBuilder.append(i);
        throw new JSONException(stringBuilder.toString());
      case 1005:
        this.writer.write(',');
        break;
      case 1002:
        this.writer.write(':');
        break;
      case 1001:
      case 1004:
        break;
    } 
  }
  
  private void endStructure() {
    JSONStreamContext jSONStreamContext = this.context.getParent();
    this.context = jSONStreamContext;
    if (jSONStreamContext == null)
      return; 
    int i = jSONStreamContext.getState();
    short s = 1002;
    if (i != 1001)
      if (i != 1002) {
        if (i != 1004) {
          s = -1;
        } else {
          s = 1005;
        } 
      } else {
        s = 1003;
      }  
    if (s != -1)
      this.context.setState(s); 
  }
  
  public void close() throws IOException {
    this.writer.close();
  }
  
  public void config(SerializerFeature paramSerializerFeature, boolean paramBoolean) {
    this.writer.config(paramSerializerFeature, paramBoolean);
  }
  
  public void endArray() {
    this.writer.write(']');
    endStructure();
  }
  
  public void endObject() {
    this.writer.write('}');
    endStructure();
  }
  
  public void flush() throws IOException {
    this.writer.flush();
  }
  
  public void startArray() {
    if (this.context != null)
      beginStructure(); 
    this.context = new JSONStreamContext(this.context, 1004);
    this.writer.write('[');
  }
  
  public void startObject() {
    if (this.context != null)
      beginStructure(); 
    this.context = new JSONStreamContext(this.context, 1001);
    this.writer.write('{');
  }
  
  public void writeKey(String paramString) {
    writeObject(paramString);
  }
  
  public void writeObject(Object paramObject) {
    beforeWrite();
    this.serializer.write(paramObject);
    afterWriter();
  }
  
  public void writeObject(String paramString) {
    beforeWrite();
    this.serializer.write(paramString);
    afterWriter();
  }
  
  public void writeValue(Object paramObject) {
    writeObject(paramObject);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\JSONWriter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */