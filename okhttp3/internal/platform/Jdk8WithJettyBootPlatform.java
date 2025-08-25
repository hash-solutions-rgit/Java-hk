package okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import okhttp3.internal.Util;

class Jdk8WithJettyBootPlatform extends Platform {
  private final Class<?> clientProviderClass;
  
  private final Method getMethod;
  
  private final Method putMethod;
  
  private final Method removeMethod;
  
  private final Class<?> serverProviderClass;
  
  Jdk8WithJettyBootPlatform(Method paramMethod1, Method paramMethod2, Method paramMethod3, Class<?> paramClass1, Class<?> paramClass2) {
    this.putMethod = paramMethod1;
    this.getMethod = paramMethod2;
    this.removeMethod = paramMethod3;
    this.clientProviderClass = paramClass1;
    this.serverProviderClass = paramClass2;
  }
  
  public static Platform buildIfSupported() {
    try {
      Class<?> clazz1 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, (ClassLoader)null);
      StringBuilder stringBuilder1 = new StringBuilder();
      this();
      stringBuilder1.append("org.eclipse.jetty.alpn.ALPN");
      stringBuilder1.append("$Provider");
      Class<?> clazz2 = Class.forName(stringBuilder1.toString(), true, (ClassLoader)null);
      StringBuilder stringBuilder2 = new StringBuilder();
      this();
      stringBuilder2.append("org.eclipse.jetty.alpn.ALPN");
      stringBuilder2.append("$ClientProvider");
      Class<?> clazz3 = Class.forName(stringBuilder2.toString(), true, (ClassLoader)null);
      StringBuilder stringBuilder3 = new StringBuilder();
      this();
      stringBuilder3.append("org.eclipse.jetty.alpn.ALPN");
      stringBuilder3.append("$ServerProvider");
      Class<?> clazz4 = Class.forName(stringBuilder3.toString(), true, (ClassLoader)null);
      return new Jdk8WithJettyBootPlatform(clazz1.getMethod("put", new Class[] { SSLSocket.class, clazz2 }), clazz1.getMethod("get", new Class[] { SSLSocket.class }), clazz1.getMethod("remove", new Class[] { SSLSocket.class }), clazz3, clazz4);
    } catch (ClassNotFoundException|NoSuchMethodException classNotFoundException) {
      return null;
    } 
  }
  
  public void afterHandshake(SSLSocket paramSSLSocket) {
    try {
      this.removeMethod.invoke(null, new Object[] { paramSSLSocket });
      return;
    } catch (IllegalAccessException illegalAccessException) {
    
    } catch (InvocationTargetException invocationTargetException) {}
    throw new AssertionError("failed to remove ALPN", invocationTargetException);
  }
  
  public void configureTlsExtensions(SSLSocket paramSSLSocket, String paramString, List<Protocol> paramList) {
    paramList = (List)alpnProtocolNames(paramList);
    try {
      ClassLoader classLoader = Platform.class.getClassLoader();
      Class<?> clazz2 = this.clientProviderClass;
      Class<?> clazz1 = this.serverProviderClass;
      AlpnProvider alpnProvider = new AlpnProvider();
      this((List)paramList);
      Object object = Proxy.newProxyInstance(classLoader, new Class[] { clazz2, clazz1 }, alpnProvider);
      this.putMethod.invoke(null, new Object[] { paramSSLSocket, object });
      return;
    } catch (InvocationTargetException invocationTargetException) {
    
    } catch (IllegalAccessException illegalAccessException) {}
    throw new AssertionError("failed to set ALPN", illegalAccessException);
  }
  
  @Nullable
  public String getSelectedProtocol(SSLSocket paramSSLSocket) {
    try {
      String str;
      Method method = this.getMethod;
      AlpnProvider alpnProvider2 = null;
      AlpnProvider alpnProvider1 = (AlpnProvider)Proxy.getInvocationHandler(method.invoke(null, new Object[] { paramSSLSocket }));
      if (!alpnProvider1.unsupported && alpnProvider1.selected == null) {
        Platform.get().log(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
        return null;
      } 
      if (alpnProvider1.unsupported) {
        alpnProvider1 = alpnProvider2;
      } else {
        str = alpnProvider1.selected;
      } 
      return str;
    } catch (InvocationTargetException invocationTargetException) {
    
    } catch (IllegalAccessException illegalAccessException) {}
    throw new AssertionError("failed to get ALPN selected protocol", illegalAccessException);
  }
  
  private static class AlpnProvider implements InvocationHandler {
    private final List<String> protocols;
    
    String selected;
    
    boolean unsupported;
    
    AlpnProvider(List<String> param1List) {
      this.protocols = param1List;
    }
    
    public Object invoke(Object param1Object, Method param1Method, Object[] param1ArrayOfObject) throws Throwable {
      String str1;
      String str2 = param1Method.getName();
      Class<?> clazz = param1Method.getReturnType();
      param1Object = param1ArrayOfObject;
      if (param1ArrayOfObject == null)
        param1Object = Util.EMPTY_STRING_ARRAY; 
      if (str2.equals("supports") && boolean.class == clazz)
        return Boolean.valueOf(true); 
      if (str2.equals("unsupported") && void.class == clazz) {
        this.unsupported = true;
        return null;
      } 
      if (str2.equals("protocols") && param1Object.length == 0)
        return this.protocols; 
      if ((str2.equals("selectProtocol") || str2.equals("select")) && String.class == clazz && param1Object.length == 1 && param1Object[0] instanceof List) {
        param1Object = param1Object[0];
        int i = param1Object.size();
        for (byte b = 0; b < i; b++) {
          str1 = param1Object.get(b);
          if (this.protocols.contains(str1)) {
            this.selected = str1;
            return str1;
          } 
        } 
        param1Object = this.protocols.get(0);
        this.selected = (String)param1Object;
        return param1Object;
      } 
      if ((str2.equals("protocolSelected") || str2.equals("selected")) && param1Object.length == 1) {
        this.selected = (String)param1Object[0];
        return null;
      } 
      return str1.invoke(this, (Object[])param1Object);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\platform\Jdk8WithJettyBootPlatform.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */