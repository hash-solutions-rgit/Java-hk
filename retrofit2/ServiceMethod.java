package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

abstract class ServiceMethod<T> {
  static <T> ServiceMethod<T> parseAnnotations(Retrofit paramRetrofit, Method paramMethod) {
    RequestFactory requestFactory = RequestFactory.parseAnnotations(paramRetrofit, paramMethod);
    Type type = paramMethod.getGenericReturnType();
    if (!Utils.hasUnresolvableType(type)) {
      if (type != void.class)
        return HttpServiceMethod.parseAnnotations(paramRetrofit, paramMethod, requestFactory); 
      throw Utils.methodError(paramMethod, "Service methods cannot return void.", new Object[0]);
    } 
    throw Utils.methodError(paramMethod, "Method return type must not include a type variable or wildcard: %s", new Object[] { type });
  }
  
  @Nullable
  abstract T invoke(Object[] paramArrayOfObject);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\retrofit2\ServiceMethod.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */