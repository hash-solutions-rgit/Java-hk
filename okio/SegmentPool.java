package okio;

import javax.annotation.Nullable;

final class SegmentPool {
  static final long MAX_SIZE = 65536L;
  
  static long byteCount;
  
  @Nullable
  static Segment next;
  
  static void recycle(Segment paramSegment) {
    // Byte code:
    //   0: aload_0
    //   1: getfield next : Lokio/Segment;
    //   4: ifnonnull -> 84
    //   7: aload_0
    //   8: getfield prev : Lokio/Segment;
    //   11: ifnonnull -> 84
    //   14: aload_0
    //   15: getfield shared : Z
    //   18: ifeq -> 22
    //   21: return
    //   22: ldc okio/SegmentPool
    //   24: monitorenter
    //   25: getstatic okio/SegmentPool.byteCount : J
    //   28: lstore_1
    //   29: lload_1
    //   30: ldc2_w 8192
    //   33: ladd
    //   34: ldc2_w 65536
    //   37: lcmp
    //   38: ifle -> 45
    //   41: ldc okio/SegmentPool
    //   43: monitorexit
    //   44: return
    //   45: lload_1
    //   46: ldc2_w 8192
    //   49: ladd
    //   50: putstatic okio/SegmentPool.byteCount : J
    //   53: aload_0
    //   54: getstatic okio/SegmentPool.next : Lokio/Segment;
    //   57: putfield next : Lokio/Segment;
    //   60: aload_0
    //   61: iconst_0
    //   62: putfield limit : I
    //   65: aload_0
    //   66: iconst_0
    //   67: putfield pos : I
    //   70: aload_0
    //   71: putstatic okio/SegmentPool.next : Lokio/Segment;
    //   74: ldc okio/SegmentPool
    //   76: monitorexit
    //   77: return
    //   78: astore_0
    //   79: ldc okio/SegmentPool
    //   81: monitorexit
    //   82: aload_0
    //   83: athrow
    //   84: new java/lang/IllegalArgumentException
    //   87: dup
    //   88: invokespecial <init> : ()V
    //   91: athrow
    // Exception table:
    //   from	to	target	type
    //   25	29	78	finally
    //   41	44	78	finally
    //   45	77	78	finally
    //   79	82	78	finally
  }
  
  static Segment take() {
    // Byte code:
    //   0: ldc okio/SegmentPool
    //   2: monitorenter
    //   3: getstatic okio/SegmentPool.next : Lokio/Segment;
    //   6: astore_0
    //   7: aload_0
    //   8: ifnull -> 38
    //   11: aload_0
    //   12: getfield next : Lokio/Segment;
    //   15: putstatic okio/SegmentPool.next : Lokio/Segment;
    //   18: aload_0
    //   19: aconst_null
    //   20: putfield next : Lokio/Segment;
    //   23: getstatic okio/SegmentPool.byteCount : J
    //   26: ldc2_w 8192
    //   29: lsub
    //   30: putstatic okio/SegmentPool.byteCount : J
    //   33: ldc okio/SegmentPool
    //   35: monitorexit
    //   36: aload_0
    //   37: areturn
    //   38: ldc okio/SegmentPool
    //   40: monitorexit
    //   41: new okio/Segment
    //   44: dup
    //   45: invokespecial <init> : ()V
    //   48: areturn
    //   49: astore_0
    //   50: ldc okio/SegmentPool
    //   52: monitorexit
    //   53: aload_0
    //   54: athrow
    // Exception table:
    //   from	to	target	type
    //   3	7	49	finally
    //   11	36	49	finally
    //   38	41	49	finally
    //   50	53	49	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okio\SegmentPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */