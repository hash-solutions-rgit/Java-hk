package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

public interface Dns {
  public static final Dns SYSTEM = (Dns)_$$Lambda$Dns$9evC3uO_H_z08sS9O_4_hLhZ8es.INSTANCE;
  
  List<InetAddress> lookup(String paramString) throws UnknownHostException;
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\Dns.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */