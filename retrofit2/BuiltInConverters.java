package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Streaming;

final class BuiltInConverters extends Converter.Factory {
  private boolean checkForKotlinUnit = true;
  
  @Nullable
  public Converter<?, RequestBody> requestBodyConverter(Type paramType, Annotation[] paramArrayOfAnnotation1, Annotation[] paramArrayOfAnnotation2, Retrofit paramRetrofit) {
    return RequestBody.class.isAssignableFrom(Utils.getRawType(paramType)) ? RequestBodyConverter.INSTANCE : null;
  }
  
  @Nullable
  public Converter<ResponseBody, ?> responseBodyConverter(Type paramType, Annotation[] paramArrayOfAnnotation, Retrofit paramRetrofit) {
    BufferingResponseBodyConverter bufferingResponseBodyConverter;
    if (paramType == ResponseBody.class) {
      if (Utils.isAnnotationPresent(paramArrayOfAnnotation, (Class)Streaming.class)) {
        StreamingResponseBodyConverter streamingResponseBodyConverter = StreamingResponseBodyConverter.INSTANCE;
      } else {
        bufferingResponseBodyConverter = BufferingResponseBodyConverter.INSTANCE;
      } 
      return bufferingResponseBodyConverter;
    } 
    if (bufferingResponseBodyConverter == Void.class)
      return VoidResponseBodyConverter.INSTANCE; 
    if (this.checkForKotlinUnit && bufferingResponseBodyConverter == Unit.class)
      try {
        return UnitResponseBodyConverter.INSTANCE;
      } catch (NoClassDefFoundError noClassDefFoundError) {
        this.checkForKotlinUnit = false;
      }  
    return null;
  }
  
  static final class BufferingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
    static final BufferingResponseBodyConverter INSTANCE = new BufferingResponseBodyConverter();
    
    public ResponseBody convert(ResponseBody param1ResponseBody) throws IOException {
      try {
        return Utils.buffer(param1ResponseBody);
      } finally {
        param1ResponseBody.close();
      } 
    }
  }
  
  static final class RequestBodyConverter implements Converter<RequestBody, RequestBody> {
    static final RequestBodyConverter INSTANCE = new RequestBodyConverter();
    
    public RequestBody convert(RequestBody param1RequestBody) {
      return param1RequestBody;
    }
  }
  
  static final class StreamingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
    static final StreamingResponseBodyConverter INSTANCE = new StreamingResponseBodyConverter();
    
    public ResponseBody convert(ResponseBody param1ResponseBody) {
      return param1ResponseBody;
    }
  }
  
  static final class ToStringConverter implements Converter<Object, String> {
    static final ToStringConverter INSTANCE = new ToStringConverter();
    
    public String convert(Object param1Object) {
      return param1Object.toString();
    }
  }
  
  static final class UnitResponseBodyConverter implements Converter<ResponseBody, Unit> {
    static final UnitResponseBodyConverter INSTANCE = new UnitResponseBodyConverter();
    
    public Unit convert(ResponseBody param1ResponseBody) {
      param1ResponseBody.close();
      return Unit.INSTANCE;
    }
  }
  
  static final class VoidResponseBodyConverter implements Converter<ResponseBody, Void> {
    static final VoidResponseBodyConverter INSTANCE = new VoidResponseBodyConverter();
    
    public Void convert(ResponseBody param1ResponseBody) {
      param1ResponseBody.close();
      return null;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\retrofit2\BuiltInConverters.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */