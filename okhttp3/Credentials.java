package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okio.ByteString;

public final class Credentials {
  public static String basic(String paramString1, String paramString2) {
    return basic(paramString1, paramString2, StandardCharsets.ISO_8859_1);
  }
  
  public static String basic(String paramString1, String paramString2, Charset paramCharset) {
    StringBuilder stringBuilder2 = new StringBuilder();
    stringBuilder2.append(paramString1);
    stringBuilder2.append(":");
    stringBuilder2.append(paramString2);
    paramString2 = ByteString.encodeString(stringBuilder2.toString(), paramCharset).base64();
    StringBuilder stringBuilder1 = new StringBuilder();
    stringBuilder1.append("Basic ");
    stringBuilder1.append(paramString2);
    return stringBuilder1.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\Credentials.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */