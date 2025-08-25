package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Request;
import okio.Timeout;

final class DefaultCallAdapterFactory extends CallAdapter.Factory {
  @Nullable
  private final Executor callbackExecutor;
  
  DefaultCallAdapterFactory(@Nullable Executor paramExecutor) {
    this.callbackExecutor = paramExecutor;
  }
  
  @Nullable
  public CallAdapter<?, ?> get(Type paramType, Annotation[] paramArrayOfAnnotation, Retrofit paramRetrofit) {
    Class<?> clazz = getRawType(paramType);
    paramRetrofit = null;
    if (clazz != Call.class)
      return null; 
    if (paramType instanceof ParameterizedType) {
      final Executor executor;
      final Type responseType = Utils.getParameterUpperBound(0, (ParameterizedType)paramType);
      if (Utils.isAnnotationPresent(paramArrayOfAnnotation, (Class)SkipCallbackExecutor.class)) {
        Retrofit retrofit = paramRetrofit;
      } else {
        executor = this.callbackExecutor;
      } 
      return new CallAdapter<Object, Call<?>>() {
          final DefaultCallAdapterFactory this$0;
          
          final Executor val$executor;
          
          final Type val$responseType;
          
          public Call<Object> adapt(Call<Object> param1Call) {
            Executor executor = executor;
            if (executor != null)
              param1Call = new DefaultCallAdapterFactory.ExecutorCallbackCall(executor, param1Call); 
            return param1Call;
          }
          
          public Type responseType() {
            return responseType;
          }
        };
    } 
    throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
  }
  
  static final class ExecutorCallbackCall<T> implements Call<T> {
    final Executor callbackExecutor;
    
    final Call<T> delegate;
    
    ExecutorCallbackCall(Executor param1Executor, Call<T> param1Call) {
      this.callbackExecutor = param1Executor;
      this.delegate = param1Call;
    }
    
    public void cancel() {
      this.delegate.cancel();
    }
    
    public Call<T> clone() {
      return new ExecutorCallbackCall(this.callbackExecutor, this.delegate.clone());
    }
    
    public void enqueue(final Callback<T> callback) {
      Objects.requireNonNull(callback, "callback == null");
      this.delegate.enqueue(new Callback<T>() {
            final DefaultCallAdapterFactory.ExecutorCallbackCall this$0;
            
            final Callback val$callback;
            
            public void onFailure(Call<T> param2Call, Throwable param2Throwable) {
              DefaultCallAdapterFactory.ExecutorCallbackCall.this.callbackExecutor.execute(new _$$Lambda$DefaultCallAdapterFactory$ExecutorCallbackCall$1$G9BY9eQQk64nBfFjfIpx_YzJzUo(this, callback, param2Throwable));
            }
            
            public void onResponse(Call<T> param2Call, Response<T> param2Response) {
              DefaultCallAdapterFactory.ExecutorCallbackCall.this.callbackExecutor.execute(new _$$Lambda$DefaultCallAdapterFactory$ExecutorCallbackCall$1$hVGjmafRi6VitDIrPNdoFizVAdk(this, callback, param2Response));
            }
          });
    }
    
    public Response<T> execute() throws IOException {
      return this.delegate.execute();
    }
    
    public boolean isCanceled() {
      return this.delegate.isCanceled();
    }
    
    public boolean isExecuted() {
      return this.delegate.isExecuted();
    }
    
    public Request request() {
      return this.delegate.request();
    }
    
    public Timeout timeout() {
      return this.delegate.timeout();
    }
  }
  
  class null implements Callback<T> {
    final DefaultCallAdapterFactory.ExecutorCallbackCall this$0;
    
    final Callback val$callback;
    
    public void onFailure(Call<T> param1Call, Throwable param1Throwable) {
      this.this$0.callbackExecutor.execute(new _$$Lambda$DefaultCallAdapterFactory$ExecutorCallbackCall$1$G9BY9eQQk64nBfFjfIpx_YzJzUo(this, callback, param1Throwable));
    }
    
    public void onResponse(Call<T> param1Call, Response<T> param1Response) {
      this.this$0.callbackExecutor.execute(new _$$Lambda$DefaultCallAdapterFactory$ExecutorCallbackCall$1$hVGjmafRi6VitDIrPNdoFizVAdk(this, callback, param1Response));
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\retrofit2\DefaultCallAdapterFactory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */