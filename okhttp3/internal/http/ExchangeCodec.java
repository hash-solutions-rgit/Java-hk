package okhttp3.internal.http;

import java.io.IOException;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealConnection;
import okio.Sink;
import okio.Source;

public interface ExchangeCodec {
  public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;
  
  void cancel();
  
  RealConnection connection();
  
  Sink createRequestBody(Request paramRequest, long paramLong) throws IOException;
  
  void finishRequest() throws IOException;
  
  void flushRequest() throws IOException;
  
  Source openResponseBodySource(Response paramResponse) throws IOException;
  
  @Nullable
  Response.Builder readResponseHeaders(boolean paramBoolean) throws IOException;
  
  long reportedContentLength(Response paramResponse) throws IOException;
  
  Headers trailers() throws IOException;
  
  void writeRequestHeaders(Request paramRequest) throws IOException;
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\http\ExchangeCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */