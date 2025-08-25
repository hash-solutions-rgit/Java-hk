package okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.ByteString;
import okio.Okio;
import okio.Source;

public abstract class RequestBody {
  public static RequestBody create(@Nullable final MediaType contentType, final File file) {
    Objects.requireNonNull(file, "file == null");
    return new RequestBody() {
        final MediaType val$contentType;
        
        final File val$file;
        
        public long contentLength() {
          return file.length();
        }
        
        @Nullable
        public MediaType contentType() {
          return contentType;
        }
        
        public void writeTo(BufferedSink param1BufferedSink) throws IOException {
          Source source = Okio.source(file);
          try {
            param1BufferedSink.writeAll(source);
            return;
          } finally {
            param1BufferedSink = null;
          } 
        }
      };
  }
  
  public static RequestBody create(@Nullable MediaType paramMediaType, String paramString) {
    Charset charset = StandardCharsets.UTF_8;
    MediaType mediaType = paramMediaType;
    if (paramMediaType != null) {
      Charset charset1 = paramMediaType.charset();
      charset = charset1;
      mediaType = paramMediaType;
      if (charset1 == null) {
        charset = StandardCharsets.UTF_8;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(paramMediaType);
        stringBuilder.append("; charset=utf-8");
        mediaType = MediaType.parse(stringBuilder.toString());
      } 
    } 
    return create(mediaType, paramString.getBytes(charset));
  }
  
  public static RequestBody create(@Nullable final MediaType contentType, final ByteString content) {
    return new RequestBody() {
        final ByteString val$content;
        
        final MediaType val$contentType;
        
        public long contentLength() throws IOException {
          return content.size();
        }
        
        @Nullable
        public MediaType contentType() {
          return contentType;
        }
        
        public void writeTo(BufferedSink param1BufferedSink) throws IOException {
          param1BufferedSink.write(content);
        }
      };
  }
  
  public static RequestBody create(@Nullable MediaType paramMediaType, byte[] paramArrayOfbyte) {
    return create(paramMediaType, paramArrayOfbyte, 0, paramArrayOfbyte.length);
  }
  
  public static RequestBody create(@Nullable final MediaType contentType, final byte[] content, final int offset, final int byteCount) {
    Objects.requireNonNull(content, "content == null");
    Util.checkOffsetAndCount(content.length, offset, byteCount);
    return new RequestBody() {
        final int val$byteCount;
        
        final byte[] val$content;
        
        final MediaType val$contentType;
        
        final int val$offset;
        
        public long contentLength() {
          return byteCount;
        }
        
        @Nullable
        public MediaType contentType() {
          return contentType;
        }
        
        public void writeTo(BufferedSink param1BufferedSink) throws IOException {
          param1BufferedSink.write(content, offset, byteCount);
        }
      };
  }
  
  public long contentLength() throws IOException {
    return -1L;
  }
  
  @Nullable
  public abstract MediaType contentType();
  
  public boolean isDuplex() {
    return false;
  }
  
  public boolean isOneShot() {
    return false;
  }
  
  public abstract void writeTo(BufferedSink paramBufferedSink) throws IOException;
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\RequestBody.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */