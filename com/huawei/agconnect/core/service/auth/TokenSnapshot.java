package com.huawei.agconnect.core.service.auth;

public interface TokenSnapshot {
  State getState();
  
  String getToken();
  
  public enum State {
    SIGNED_IN, SIGNED_OUT, TOKEN_INVALID, TOKEN_UPDATED;
    
    private static final State[] $VALUES;
    
    static {
      State state1 = new State("SIGNED_IN", 0);
      SIGNED_IN = state1;
      State state4 = new State("TOKEN_UPDATED", 1);
      TOKEN_UPDATED = state4;
      State state3 = new State("TOKEN_INVALID", 2);
      TOKEN_INVALID = state3;
      State state2 = new State("SIGNED_OUT", 3);
      SIGNED_OUT = state2;
      $VALUES = new State[] { state1, state4, state3, state2 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\service\auth\TokenSnapshot.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */