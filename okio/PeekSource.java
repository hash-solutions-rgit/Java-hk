package okio;

import java.io.IOException;

final class PeekSource implements Source {
  private final Buffer buffer;
  
  private boolean closed;
  
  private int expectedPos;
  
  private Segment expectedSegment;
  
  private long pos;
  
  private final BufferedSource upstream;
  
  PeekSource(BufferedSource paramBufferedSource) {
    byte b;
    this.upstream = paramBufferedSource;
    paramBufferedSource = paramBufferedSource.buffer();
    this.buffer = (Buffer)paramBufferedSource;
    Segment segment = ((Buffer)paramBufferedSource).head;
    this.expectedSegment = segment;
    if (segment != null) {
      b = segment.pos;
    } else {
      b = -1;
    } 
    this.expectedPos = b;
  }
  
  public void close() throws IOException {
    this.closed = true;
  }
  
  public long read(Buffer paramBuffer, long paramLong) throws IOException {
    if (!this.closed) {
      Segment segment = this.expectedSegment;
      if (segment == null || (segment == this.buffer.head && this.expectedPos == this.buffer.head.pos)) {
        this.upstream.request(this.pos + paramLong);
        if (this.expectedSegment == null && this.buffer.head != null) {
          this.expectedSegment = this.buffer.head;
          this.expectedPos = this.buffer.head.pos;
        } 
        paramLong = Math.min(paramLong, this.buffer.size - this.pos);
        if (paramLong <= 0L)
          return -1L; 
        this.buffer.copyTo(paramBuffer, this.pos, paramLong);
        this.pos += paramLong;
        return paramLong;
      } 
      throw new IllegalStateException("Peek source is invalid because upstream source was used");
    } 
    throw new IllegalStateException("closed");
  }
  
  public Timeout timeout() {
    return this.upstream.timeout();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okio\PeekSource.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */