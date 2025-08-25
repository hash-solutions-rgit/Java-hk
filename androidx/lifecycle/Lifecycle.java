package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

public abstract class Lifecycle {
  AtomicReference<Object> mInternalScopeRef = new AtomicReference();
  
  public abstract void addObserver(LifecycleObserver paramLifecycleObserver);
  
  public abstract State getCurrentState();
  
  public abstract void removeObserver(LifecycleObserver paramLifecycleObserver);
  
  public enum Event {
    ON_ANY, ON_CREATE, ON_DESTROY, ON_PAUSE, ON_RESUME, ON_START, ON_STOP;
    
    private static final Event[] $VALUES;
    
    static {
      Event event4 = new Event("ON_CREATE", 0);
      ON_CREATE = event4;
      Event event3 = new Event("ON_START", 1);
      ON_START = event3;
      Event event2 = new Event("ON_RESUME", 2);
      ON_RESUME = event2;
      Event event5 = new Event("ON_PAUSE", 3);
      ON_PAUSE = event5;
      Event event7 = new Event("ON_STOP", 4);
      ON_STOP = event7;
      Event event1 = new Event("ON_DESTROY", 5);
      ON_DESTROY = event1;
      Event event6 = new Event("ON_ANY", 6);
      ON_ANY = event6;
      $VALUES = new Event[] { event4, event3, event2, event5, event7, event1, event6 };
    }
  }
  
  public enum State {
    CREATED, DESTROYED, INITIALIZED, RESUMED, STARTED;
    
    private static final State[] $VALUES;
    
    static {
      State state3 = new State("DESTROYED", 0);
      DESTROYED = state3;
      State state4 = new State("INITIALIZED", 1);
      INITIALIZED = state4;
      State state2 = new State("CREATED", 2);
      CREATED = state2;
      State state1 = new State("STARTED", 3);
      STARTED = state1;
      State state5 = new State("RESUMED", 4);
      RESUMED = state5;
      $VALUES = new State[] { state3, state4, state2, state1, state5 };
    }
    
    public boolean isAtLeast(State param1State) {
      boolean bool;
      if (compareTo(param1State) >= 0) {
        bool = true;
      } else {
        bool = false;
      } 
      return bool;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\lifecycle\Lifecycle.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */