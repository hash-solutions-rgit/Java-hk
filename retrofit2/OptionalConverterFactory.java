package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;

final class OptionalConverterFactory extends Converter.Factory {
  static final Converter.Factory INSTANCE = new OptionalConverterFactory();
  
  @Nullable
  public Converter<ResponseBody, ?> responseBodyConverter(Type paramType, Annotation[] paramArrayOfAnnotation, Retrofit paramRetrofit) {
    return (getRawType(paramType) != Optional.class) ? null : new OptionalConverter(paramRetrofit.responseBodyConverter(getParameterUpperBound(0, (ParameterizedType)paramType), paramArrayOfAnnotation));
  }
  
  static final class OptionalConverter<T> implements Converter<ResponseBody, Optional<T>> {
    final Converter<ResponseBody, T> delegate;
    
    OptionalConverter(Converter<ResponseBody, T> param1Converter) {
      this.delegate = param1Converter;
    }
    
    public Optional<T> convert(ResponseBody param1ResponseBody) throws IOException {
      return Optional.ofNullable(this.delegate.convert(param1ResponseBody));
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\retrofit2\OptionalConverterFactory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */