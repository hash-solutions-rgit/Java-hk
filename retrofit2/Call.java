package retrofit2;

import java.io.IOException;
import okhttp3.Request;
import okio.Timeout;

public interface Call<T> extends Cloneable {
  void cancel();
  
  Call<T> clone();
  
  void enqueue(Callback<T> paramCallback);
  
  Response<T> execute() throws IOException;
  
  boolean isCanceled();
  
  boolean isExecuted();
  
  Request request();
  
  Timeout timeout();
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\retrofit2\Call.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */