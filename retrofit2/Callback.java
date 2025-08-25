package retrofit2;

public interface Callback<T> {
  void onFailure(Call<T> paramCall, Throwable paramThrowable);
  
  void onResponse(Call<T> paramCall, Response<T> paramResponse);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\retrofit2\Callback.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */