package okhttp3;

import java.io.IOException;
import javax.annotation.Nullable;

public interface Authenticator {
  public static final Authenticator NONE = (Authenticator)_$$Lambda$Authenticator$esJoevooYalsFzydukZpZJT5arU.INSTANCE;
  
  @Nullable
  Request authenticate(@Nullable Route paramRoute, Response paramResponse) throws IOException;
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\Authenticator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */