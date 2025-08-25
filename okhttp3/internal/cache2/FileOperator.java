package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import okio.Buffer;

final class FileOperator {
  private final FileChannel fileChannel;
  
  FileOperator(FileChannel paramFileChannel) {
    this.fileChannel = paramFileChannel;
  }
  
  public void read(long paramLong1, Buffer paramBuffer, long paramLong2) throws IOException {
    if (paramLong2 >= 0L) {
      while (paramLong2 > 0L) {
        long l = this.fileChannel.transferTo(paramLong1, paramLong2, (WritableByteChannel)paramBuffer);
        paramLong1 += l;
        paramLong2 -= l;
      } 
      return;
    } 
    throw new IndexOutOfBoundsException();
  }
  
  public void write(long paramLong1, Buffer paramBuffer, long paramLong2) throws IOException {
    if (paramLong2 >= 0L && paramLong2 <= paramBuffer.size()) {
      while (paramLong2 > 0L) {
        long l = this.fileChannel.transferFrom((ReadableByteChannel)paramBuffer, paramLong1, paramLong2);
        paramLong1 += l;
        paramLong2 -= l;
      } 
      return;
    } 
    throw new IndexOutOfBoundsException();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\cache2\FileOperator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */