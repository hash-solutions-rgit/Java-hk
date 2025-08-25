package okio;

import java.io.IOException;
import javax.annotation.Nullable;

public final class Pipe {
  final Buffer buffer = new Buffer();
  
  @Nullable
  private Sink foldedSink;
  
  final long maxBufferSize;
  
  private final Sink sink = new PipeSink();
  
  boolean sinkClosed;
  
  private final Source source = new PipeSource();
  
  boolean sourceClosed;
  
  public Pipe(long paramLong) {
    if (paramLong >= 1L) {
      this.maxBufferSize = paramLong;
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("maxBufferSize < 1: ");
    stringBuilder.append(paramLong);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public void fold(Sink paramSink) throws IOException {
    while (true) {
      synchronized (this.buffer) {
        if (this.foldedSink == null) {
          if (this.buffer.exhausted()) {
            this.sourceClosed = true;
            this.foldedSink = paramSink;
            return;
          } 
          Buffer buffer1 = new Buffer();
          this();
          Buffer buffer2 = this.buffer;
          buffer1.write(buffer2, buffer2.size);
          this.buffer.notifyAll();
          try {
            paramSink.write(buffer1, buffer1.size);
            paramSink.flush();
          } finally {
            null = null;
          } 
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this("sink already folded");
        throw illegalStateException;
      } 
    } 
  }
  
  public final Sink sink() {
    return this.sink;
  }
  
  public final Source source() {
    return this.source;
  }
  
  final class PipeSink implements Sink {
    final Pipe this$0;
    
    final PushableTimeout timeout = new PushableTimeout();
    
    public void close() throws IOException {
      synchronized (Pipe.this.buffer) {
        IOException iOException;
        if (Pipe.this.sinkClosed)
          return; 
        if (Pipe.this.foldedSink != null) {
          Sink sink = Pipe.this.foldedSink;
        } else if (!Pipe.this.sourceClosed || Pipe.this.buffer.size() <= 0L) {
          Pipe.this.sinkClosed = true;
          Pipe.this.buffer.notifyAll();
          iOException = null;
        } else {
          iOException = new IOException();
          this("source is closed");
          throw iOException;
        } 
        if (iOException != null) {
          this.timeout.push(iOException.timeout());
          try {
            iOException.close();
          } finally {
            this.timeout.pop();
          } 
        } 
        return;
      } 
    }
    
    public void flush() throws IOException {
      synchronized (Pipe.this.buffer) {
        if (!Pipe.this.sinkClosed) {
          IOException iOException;
          if (Pipe.this.foldedSink != null) {
            Sink sink = Pipe.this.foldedSink;
          } else if (!Pipe.this.sourceClosed || Pipe.this.buffer.size() <= 0L) {
            iOException = null;
          } else {
            iOException = new IOException();
            this("source is closed");
            throw iOException;
          } 
          if (iOException != null) {
            this.timeout.push(iOException.timeout());
            try {
              iOException.flush();
            } finally {
              this.timeout.pop();
            } 
          } 
          return;
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this("closed");
        throw illegalStateException;
      } 
    }
    
    public Timeout timeout() {
      return this.timeout;
    }
    
    public void write(Buffer param1Buffer, long param1Long) throws IOException {
      synchronized (Pipe.this.buffer) {
        if (!Pipe.this.sinkClosed) {
          IOException iOException;
          Sink sink;
          while (true) {
            if (param1Long > 0L) {
              if (Pipe.this.foldedSink != null) {
                Sink sink1 = Pipe.this.foldedSink;
                break;
              } 
              if (!Pipe.this.sourceClosed) {
                long l = Pipe.this.maxBufferSize - Pipe.this.buffer.size();
                if (l == 0L) {
                  this.timeout.waitUntilNotified(Pipe.this.buffer);
                  continue;
                } 
                l = Math.min(l, param1Long);
                Pipe.this.buffer.write(param1Buffer, l);
                param1Long -= l;
                Pipe.this.buffer.notifyAll();
                continue;
              } 
              iOException = new IOException();
              this("source is closed");
              throw iOException;
            } 
            sink = null;
            break;
          } 
          if (sink != null) {
            this.timeout.push(sink.timeout());
            try {
              sink.write((Buffer)iOException, param1Long);
            } finally {
              this.timeout.pop();
            } 
          } 
          return;
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this("closed");
        throw illegalStateException;
      } 
    }
  }
  
  final class PipeSource implements Source {
    final Pipe this$0;
    
    final Timeout timeout = new Timeout();
    
    public void close() throws IOException {
      synchronized (Pipe.this.buffer) {
        Pipe.this.sourceClosed = true;
        Pipe.this.buffer.notifyAll();
        return;
      } 
    }
    
    public long read(Buffer param1Buffer, long param1Long) throws IOException {
      synchronized (Pipe.this.buffer) {
        if (!Pipe.this.sourceClosed) {
          while (Pipe.this.buffer.size() == 0L) {
            if (Pipe.this.sinkClosed)
              return -1L; 
            this.timeout.waitUntilNotified(Pipe.this.buffer);
          } 
          param1Long = Pipe.this.buffer.read(param1Buffer, param1Long);
          Pipe.this.buffer.notifyAll();
          return param1Long;
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this("closed");
        throw illegalStateException;
      } 
    }
    
    public Timeout timeout() {
      return this.timeout;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okio\Pipe.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */