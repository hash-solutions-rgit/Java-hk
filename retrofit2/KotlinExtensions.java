package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

@Metadata(bv = {1, 0, 3}, d1 = {"\000.\n\002\b\002\n\002\020\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\020\001\n\002\030\002\n\002\030\002\n\002\b\002\032%\020\000\032\002H\001\"\b\b\000\020\001*\0020\002*\b\022\004\022\002H\0010\003H@ø\001\000¢\006\002\020\004\032+\020\000\032\004\030\001H\001\"\b\b\000\020\001*\0020\002*\n\022\006\022\004\030\001H\0010\003H@ø\001\000¢\006\004\b\005\020\004\032'\020\006\032\b\022\004\022\002H\0010\007\"\004\b\000\020\001*\b\022\004\022\002H\0010\003H@ø\001\000¢\006\002\020\004\032\032\020\b\032\002H\001\"\006\b\000\020\001\030\001*\0020\tH\b¢\006\002\020\n\032\031\020\013\032\0020\f*\0060\rj\002`\016H@ø\001\000¢\006\002\020\017\002\004\n\002\b\031¨\006\020"}, d2 = {"await", "T", "", "Lretrofit2/Call;", "(Lretrofit2/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitNullable", "awaitResponse", "Lretrofit2/Response;", "create", "Lretrofit2/Retrofit;", "(Lretrofit2/Retrofit;)Ljava/lang/Object;", "suspendAndThrow", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrofit"}, k = 2, mv = {1, 1, 15})
public final class KotlinExtensions {
  public static final <T> Object await(Call<T> paramCall, Continuation<? super T> paramContinuation) {
    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(paramContinuation), 1);
    CancellableContinuation cancellableContinuation = (CancellableContinuation)cancellableContinuationImpl;
    cancellableContinuation.invokeOnCancellation(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(paramCall));
    paramCall.enqueue(new KotlinExtensions$await$2$2(cancellableContinuation));
    Object object = cancellableContinuationImpl.getResult();
    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      DebugProbesKt.probeCoroutineSuspended(paramContinuation); 
    return object;
  }
  
  public static final <T> Object awaitNullable(Call<T> paramCall, Continuation<? super T> paramContinuation) {
    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(paramContinuation), 1);
    CancellableContinuation cancellableContinuation = (CancellableContinuation)cancellableContinuationImpl;
    cancellableContinuation.invokeOnCancellation(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(paramCall));
    paramCall.enqueue(new KotlinExtensions$await$4$2(cancellableContinuation));
    Object object = cancellableContinuationImpl.getResult();
    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      DebugProbesKt.probeCoroutineSuspended(paramContinuation); 
    return object;
  }
  
  public static final <T> Object awaitResponse(Call<T> paramCall, Continuation<? super Response<T>> paramContinuation) {
    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(paramContinuation), 1);
    CancellableContinuation cancellableContinuation = (CancellableContinuation)cancellableContinuationImpl;
    cancellableContinuation.invokeOnCancellation(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(paramCall));
    paramCall.enqueue(new KotlinExtensions$awaitResponse$2$2(cancellableContinuation));
    Object object = cancellableContinuationImpl.getResult();
    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      DebugProbesKt.probeCoroutineSuspended(paramContinuation); 
    return object;
  }
  
  public static final Object suspendAndThrow(Exception paramException, Continuation<?> paramContinuation) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof retrofit2/KotlinExtensions$suspendAndThrow$1
    //   4: ifeq -> 38
    //   7: aload_1
    //   8: checkcast retrofit2/KotlinExtensions$suspendAndThrow$1
    //   11: astore_3
    //   12: aload_3
    //   13: getfield label : I
    //   16: ldc -2147483648
    //   18: iand
    //   19: ifeq -> 38
    //   22: aload_3
    //   23: aload_3
    //   24: getfield label : I
    //   27: ldc -2147483648
    //   29: iadd
    //   30: putfield label : I
    //   33: aload_3
    //   34: astore_1
    //   35: goto -> 47
    //   38: new retrofit2/KotlinExtensions$suspendAndThrow$1
    //   41: dup
    //   42: aload_1
    //   43: invokespecial <init> : (Lkotlin/coroutines/Continuation;)V
    //   46: astore_1
    //   47: aload_1
    //   48: getfield result : Ljava/lang/Object;
    //   51: astore #4
    //   53: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   56: astore_3
    //   57: aload_1
    //   58: getfield label : I
    //   61: istore_2
    //   62: iload_2
    //   63: ifeq -> 97
    //   66: iload_2
    //   67: iconst_1
    //   68: if_icmpne -> 87
    //   71: aload_1
    //   72: getfield L$0 : Ljava/lang/Object;
    //   75: checkcast java/lang/Exception
    //   78: astore_0
    //   79: aload #4
    //   81: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   84: goto -> 163
    //   87: new java/lang/IllegalStateException
    //   90: dup
    //   91: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   93: invokespecial <init> : (Ljava/lang/String;)V
    //   96: athrow
    //   97: aload #4
    //   99: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   102: aload_1
    //   103: aload_0
    //   104: putfield L$0 : Ljava/lang/Object;
    //   107: aload_1
    //   108: iconst_1
    //   109: putfield label : I
    //   112: aload_1
    //   113: checkcast kotlin/coroutines/Continuation
    //   116: astore_1
    //   117: invokestatic getDefault : ()Lkotlinx/coroutines/CoroutineDispatcher;
    //   120: aload_1
    //   121: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   126: new retrofit2/KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
    //   129: dup
    //   130: aload_1
    //   131: aload_0
    //   132: invokespecial <init> : (Lkotlin/coroutines/Continuation;Ljava/lang/Exception;)V
    //   135: checkcast java/lang/Runnable
    //   138: invokevirtual dispatch : (Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
    //   141: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   144: astore_0
    //   145: aload_0
    //   146: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   149: if_acmpne -> 156
    //   152: aload_1
    //   153: invokestatic probeCoroutineSuspended : (Lkotlin/coroutines/Continuation;)V
    //   156: aload_0
    //   157: aload_3
    //   158: if_acmpne -> 163
    //   161: aload_3
    //   162: areturn
    //   163: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   166: areturn
  }
  
  @Metadata(bv = {1, 0, 3}, d1 = {"\000\026\n\000\n\002\020\002\n\000\n\002\020\000\n\000\n\002\020\003\n\002\b\002\020\000\032\0020\001\"\b\b\000\020\002*\0020\0032\b\020\004\032\004\030\0010\005H\n¢\006\002\b\006¨\006\007"}, d2 = {"<anonymous>", "", "T", "", "it", "", "invoke", "retrofit2/KotlinExtensions$await$2$1"}, k = 3, mv = {1, 1, 15})
  static final class KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1 extends Lambda implements Function1<Throwable, Unit> {
    final Call $this_await$inlined;
    
    KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(Call param1Call) {
      super(1);
    }
    
    public final void invoke(Throwable param1Throwable) {
      this.$this_await$inlined.cancel();
    }
  }
  
  @Metadata(bv = {1, 0, 3}, d1 = {"\000\026\n\000\n\002\020\002\n\000\n\002\020\000\n\000\n\002\020\003\n\002\b\002\020\000\032\0020\001\"\b\b\000\020\002*\0020\0032\b\020\004\032\004\030\0010\005H\n¢\006\002\b\006¨\006\007"}, d2 = {"<anonymous>", "", "T", "", "it", "", "invoke", "retrofit2/KotlinExtensions$await$4$1"}, k = 3, mv = {1, 1, 15})
  static final class KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2 extends Lambda implements Function1<Throwable, Unit> {
    final Call $this_await$inlined;
    
    KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(Call param1Call) {
      super(1);
    }
    
    public final void invoke(Throwable param1Throwable) {
      this.$this_await$inlined.cancel();
    }
  }
  
  @Metadata(bv = {1, 0, 3}, d1 = {"\000%\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\020\003\n\002\b\002\n\002\030\002\n\000*\001\000\b\n\030\0002\b\022\004\022\0028\0000\001J\036\020\002\032\0020\0032\f\020\004\032\b\022\004\022\0028\0000\0052\006\020\006\032\0020\007H\026J$\020\b\032\0020\0032\f\020\004\032\b\022\004\022\0028\0000\0052\f\020\t\032\b\022\004\022\0028\0000\nH\026¨\006\013"}, d2 = {"retrofit2/KotlinExtensions$await$2$2", "Lretrofit2/Callback;", "onFailure", "", "call", "Lretrofit2/Call;", "t", "", "onResponse", "response", "Lretrofit2/Response;", "retrofit"}, k = 1, mv = {1, 1, 15})
  public static final class KotlinExtensions$await$2$2 implements Callback<T> {
    final CancellableContinuation $continuation;
    
    KotlinExtensions$await$2$2(CancellableContinuation param1CancellableContinuation) {}
    
    public void onFailure(Call<T> param1Call, Throwable param1Throwable) {
      Intrinsics.checkParameterIsNotNull(param1Call, "call");
      Intrinsics.checkParameterIsNotNull(param1Throwable, "t");
      Continuation continuation = (Continuation)this.$continuation;
      Result.Companion companion = Result.Companion;
      continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(param1Throwable)));
    }
    
    public void onResponse(Call<T> param1Call, Response<T> param1Response) {
      KotlinNullPointerException kotlinNullPointerException;
      Intrinsics.checkParameterIsNotNull(param1Call, "call");
      Intrinsics.checkParameterIsNotNull(param1Response, "response");
      if (param1Response.isSuccessful()) {
        param1Response = (Response<T>)param1Response.body();
        if (param1Response == null) {
          Object object = param1Call.request().tag(Invocation.class);
          if (object == null)
            Intrinsics.throwNpe(); 
          Intrinsics.checkExpressionValueIsNotNull(object, "call.request().tag(Invocation::class.java)!!");
          Method method = ((Invocation)object).method();
          object = new StringBuilder();
          object.append("Response from ");
          Intrinsics.checkExpressionValueIsNotNull(method, "method");
          Class<?> clazz = method.getDeclaringClass();
          Intrinsics.checkExpressionValueIsNotNull(clazz, "method.declaringClass");
          object.append(clazz.getName());
          object.append('.');
          object.append(method.getName());
          object.append(" was null but response body type was declared as non-null");
          kotlinNullPointerException = new KotlinNullPointerException(object.toString());
          object = this.$continuation;
          Result.Companion companion = Result.Companion;
          object.resumeWith(Result.constructor-impl(ResultKt.createFailure((Throwable)kotlinNullPointerException)));
        } else {
          Continuation continuation = (Continuation)this.$continuation;
          Result.Companion companion = Result.Companion;
          continuation.resumeWith(Result.constructor-impl(kotlinNullPointerException));
        } 
      } else {
        Continuation continuation = (Continuation)this.$continuation;
        Throwable throwable = new HttpException((Response<?>)kotlinNullPointerException);
        Result.Companion companion = Result.Companion;
        continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(throwable)));
      } 
    }
  }
  
  @Metadata(bv = {1, 0, 3}, d1 = {"\000%\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\020\003\n\002\b\002\n\002\030\002\n\000*\001\000\b\n\030\0002\n\022\006\022\004\030\0018\0000\001J \020\002\032\0020\0032\016\020\004\032\n\022\006\022\004\030\0018\0000\0052\006\020\006\032\0020\007H\026J(\020\b\032\0020\0032\016\020\004\032\n\022\006\022\004\030\0018\0000\0052\016\020\t\032\n\022\006\022\004\030\0018\0000\nH\026¨\006\013"}, d2 = {"retrofit2/KotlinExtensions$await$4$2", "Lretrofit2/Callback;", "onFailure", "", "call", "Lretrofit2/Call;", "t", "", "onResponse", "response", "Lretrofit2/Response;", "retrofit"}, k = 1, mv = {1, 1, 15})
  public static final class KotlinExtensions$await$4$2 implements Callback<T> {
    final CancellableContinuation $continuation;
    
    KotlinExtensions$await$4$2(CancellableContinuation param1CancellableContinuation) {}
    
    public void onFailure(Call<T> param1Call, Throwable param1Throwable) {
      Intrinsics.checkParameterIsNotNull(param1Call, "call");
      Intrinsics.checkParameterIsNotNull(param1Throwable, "t");
      Continuation continuation = (Continuation)this.$continuation;
      Result.Companion companion = Result.Companion;
      continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(param1Throwable)));
    }
    
    public void onResponse(Call<T> param1Call, Response<T> param1Response) {
      Result.Companion companion;
      Intrinsics.checkParameterIsNotNull(param1Call, "call");
      Intrinsics.checkParameterIsNotNull(param1Response, "response");
      if (param1Response.isSuccessful()) {
        Continuation continuation = (Continuation)this.$continuation;
        T t = param1Response.body();
        companion = Result.Companion;
        continuation.resumeWith(Result.constructor-impl(t));
      } else {
        Continuation continuation = (Continuation)this.$continuation;
        Throwable throwable = new HttpException((Response<?>)companion);
        Result.Companion companion1 = Result.Companion;
        continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(throwable)));
      } 
    }
  }
  
  @Metadata(bv = {1, 0, 3}, d1 = {"\000\026\n\000\n\002\020\002\n\002\b\002\n\002\b\002\n\002\020\003\n\002\b\002\020\000\032\0020\001\"\004\b\000\020\0022\b\020\003\032\004\030\0010\004H\n¢\006\002\b\005¨\006\006"}, d2 = {"<anonymous>", "", "T", "it", "", "invoke", "retrofit2/KotlinExtensions$awaitResponse$2$1"}, k = 3, mv = {1, 1, 15})
  static final class KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1 extends Lambda implements Function1<Throwable, Unit> {
    final Call $this_awaitResponse$inlined;
    
    KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(Call param1Call) {
      super(1);
    }
    
    public final void invoke(Throwable param1Throwable) {
      this.$this_awaitResponse$inlined.cancel();
    }
  }
  
  @Metadata(bv = {1, 0, 3}, d1 = {"\000%\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\020\003\n\002\b\002\n\002\030\002\n\000*\001\000\b\n\030\0002\b\022\004\022\0028\0000\001J\036\020\002\032\0020\0032\f\020\004\032\b\022\004\022\0028\0000\0052\006\020\006\032\0020\007H\026J$\020\b\032\0020\0032\f\020\004\032\b\022\004\022\0028\0000\0052\f\020\t\032\b\022\004\022\0028\0000\nH\026¨\006\013"}, d2 = {"retrofit2/KotlinExtensions$awaitResponse$2$2", "Lretrofit2/Callback;", "onFailure", "", "call", "Lretrofit2/Call;", "t", "", "onResponse", "response", "Lretrofit2/Response;", "retrofit"}, k = 1, mv = {1, 1, 15})
  public static final class KotlinExtensions$awaitResponse$2$2 implements Callback<T> {
    final CancellableContinuation $continuation;
    
    KotlinExtensions$awaitResponse$2$2(CancellableContinuation param1CancellableContinuation) {}
    
    public void onFailure(Call<T> param1Call, Throwable param1Throwable) {
      Intrinsics.checkParameterIsNotNull(param1Call, "call");
      Intrinsics.checkParameterIsNotNull(param1Throwable, "t");
      Continuation continuation = (Continuation)this.$continuation;
      Result.Companion companion = Result.Companion;
      continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(param1Throwable)));
    }
    
    public void onResponse(Call<T> param1Call, Response<T> param1Response) {
      Intrinsics.checkParameterIsNotNull(param1Call, "call");
      Intrinsics.checkParameterIsNotNull(param1Response, "response");
      Continuation continuation = (Continuation)this.$continuation;
      Result.Companion companion = Result.Companion;
      continuation.resumeWith(Result.constructor-impl(param1Response));
    }
  }
  
  @Metadata(bv = {1, 0, 3}, d1 = {"\000\n\n\000\n\002\020\002\n\002\b\002\020\000\032\0020\001H\n¢\006\002\b\002¨\006\003"}, d2 = {"<anonymous>", "", "run", "retrofit2/KotlinExtensions$suspendAndThrow$2$1"}, k = 3, mv = {1, 1, 15})
  static final class KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1 implements Runnable {
    final Continuation $continuation;
    
    final Exception $this_suspendAndThrow$inlined;
    
    KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1(Continuation param1Continuation, Exception param1Exception) {}
    
    public final void run() {
      Continuation continuation = IntrinsicsKt.intercepted(this.$continuation);
      Throwable throwable = this.$this_suspendAndThrow$inlined;
      Result.Companion companion = Result.Companion;
      continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(throwable)));
    }
  }
  
  @Metadata(bv = {1, 0, 3}, d1 = {"\000\030\n\000\n\002\020\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\020\001\020\000\032\004\030\0010\001*\0060\002j\002`\0032\f\020\004\032\b\022\004\022\0020\0060\005H@"}, d2 = {"suspendAndThrow", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "continuation", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {1, 1, 15})
  @DebugMetadata(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", i = {0}, l = {113}, m = "suspendAndThrow", n = {"$this$suspendAndThrow"}, s = {"L$0"})
  static final class KotlinExtensions$suspendAndThrow$1 extends ContinuationImpl {
    Object L$0;
    
    int label;
    
    Object result;
    
    KotlinExtensions$suspendAndThrow$1(Continuation param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return KotlinExtensions.suspendAndThrow(null, (Continuation<?>)this);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\retrofit2\KotlinExtensions.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */