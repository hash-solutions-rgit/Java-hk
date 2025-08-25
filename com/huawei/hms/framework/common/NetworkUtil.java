package com.huawei.hms.framework.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

public class NetworkUtil {
  private static final String TAG = "NetworkUtil";
  
  private static final int TYPE_WIFI_P2P = 13;
  
  public static String getDnsServerIps(Context paramContext) {
    return Arrays.toString((Object[])getDnsServerIpsFromConnectionManager(paramContext));
  }
  
  private static String[] getDnsServerIpsFromConnectionManager(Context paramContext) {
    String[] arrayOfString;
    String str;
    LinkedList<String> linkedList2 = new LinkedList();
    LinkedList<String> linkedList1 = linkedList2;
    if (Build.VERSION.SDK_INT >= 21) {
      linkedList1 = linkedList2;
      if (paramContext != null) {
        ConnectivityManager connectivityManager = (ConnectivityManager)paramContext.getSystemService("connectivity");
        linkedList1 = linkedList2;
        if (connectivityManager != null)
          try {
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
            linkedList1 = linkedList2;
            if (networkInfo != null)
              linkedList1 = getDnsServerIpsFromLinkProperties(connectivityManager, networkInfo); 
          } catch (SecurityException securityException) {
            String str1 = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getActiveNetworkInfo failed, exception:");
            stringBuilder.append(securityException.getClass().getSimpleName());
            Logger.i(str1, stringBuilder.toString());
            LinkedList<String> linkedList = linkedList2;
          } catch (RuntimeException runtimeException) {
            str = TAG;
            StringBuilder stringBuilder = new StringBuilder();
          }  
      } 
    } 
    if (str.isEmpty()) {
      arrayOfString = new String[0];
    } else {
      arrayOfString = (String[])str.toArray((Object[])new String[str.size()]);
    } 
    return arrayOfString;
  }
  
  private static LinkedList<String> getDnsServerIpsFromLinkProperties(ConnectivityManager paramConnectivityManager, NetworkInfo paramNetworkInfo) {
    LinkedList<String> linkedList = new LinkedList();
    Network[] arrayOfNetwork = paramConnectivityManager.getAllNetworks();
    if (arrayOfNetwork != null && arrayOfNetwork.length != 0) {
      int i = arrayOfNetwork.length;
      for (byte b = 0; b < i; b++) {
        Network network = arrayOfNetwork[b];
        if (network != null) {
          NetworkInfo networkInfo = paramConnectivityManager.getNetworkInfo(network);
          if (networkInfo != null && networkInfo.getType() == paramNetworkInfo.getType()) {
            LinkProperties linkProperties = paramConnectivityManager.getLinkProperties(network);
            if (linkProperties != null) {
              Iterator<InetAddress> iterator = linkProperties.getDnsServers().iterator();
              while (iterator.hasNext())
                linkedList.add(((InetAddress)iterator.next()).getHostAddress()); 
            } 
          } 
        } 
      } 
    } 
    return linkedList;
  }
  
  public static NetworkInfo getNetworkInfo(Context paramContext) {
    if (paramContext != null) {
      ConnectivityManager connectivityManager = (ConnectivityManager)paramContext.getSystemService("connectivity");
      if (connectivityManager != null)
        try {
          return connectivityManager.getActiveNetworkInfo();
        } catch (SecurityException securityException) {} 
    } 
    return null;
  }
  
  public static int getNetworkType(Context paramContext) {
    boolean bool;
    if (paramContext != null) {
      bool = getNetworkType(getNetworkInfo(paramContext));
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public static int getNetworkType(NetworkInfo paramNetworkInfo) {
    byte b;
    byte b1 = 1;
    if (paramNetworkInfo != null && paramNetworkInfo.isConnected()) {
      int i = paramNetworkInfo.getType();
      b = b1;
      if (1 != i)
        if (13 == i) {
          b = b1;
        } else {
          if (i == 0) {
            i = paramNetworkInfo.getSubtype();
            b1 = 3;
            switch (i) {
              default:
                b = 0;
                break;
              case 13:
                b = 4;
                break;
              case 3:
              case 5:
              case 6:
              case 8:
              case 9:
              case 10:
              case 12:
              case 14:
              case 15:
                b = 3;
                break;
              case 1:
              case 2:
              case 4:
              case 7:
              case 11:
                b = 2;
                break;
            } 
            if (b == 0 && Build.VERSION.SDK_INT >= 25)
              if (i != 16) {
                b = b1;
                if (i != 17)
                  b = 0; 
              } else {
                b = 2;
              }  
            return b;
          } 
          b = 0;
        }  
    } else {
      b = -1;
    } 
    return b;
  }
  
  public static String getSSIDByNetWorkId(Context paramContext) {
    return "";
  }
  
  public static final class NetType {
    public static final int TYPE_2G = 2;
    
    public static final int TYPE_3G = 3;
    
    public static final int TYPE_4G = 4;
    
    public static final int TYPE_NO_NETWORK = -1;
    
    public static final int TYPE_UNKNOWN = 0;
    
    public static final int TYPE_WIFI = 1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\common\NetworkUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */