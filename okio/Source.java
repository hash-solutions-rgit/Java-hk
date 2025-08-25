package okio;

import java.io.Closeable;
import java.io.IOException;

public interface Source extends Closeable {
  void close() throws IOException;
  
  long read(Buffer paramBuffer, long paramLong) throws IOException;
  
  Timeout timeout();
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okio\Source.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */