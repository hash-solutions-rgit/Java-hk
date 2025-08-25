package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetAddressCodec implements ObjectSerializer, ObjectDeserializer {
  public static InetAddressCodec instance = new InetAddressCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    String str = (String)paramDefaultJSONParser.parse();
    if (str == null)
      return null; 
    if (str.length() == 0)
      return null; 
    try {
      return (T)InetAddress.getByName(str);
    } catch (UnknownHostException unknownHostException) {
      throw new JSONException("deserialize error", unknownHostException);
    } 
  }
  
  public int getFastMatchToken() {
    return 4;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    if (paramObject1 == null) {
      paramJSONSerializer.writeNull();
      return;
    } 
    paramJSONSerializer.write(((InetAddress)paramObject1).getHostAddress());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\InetAddressCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */