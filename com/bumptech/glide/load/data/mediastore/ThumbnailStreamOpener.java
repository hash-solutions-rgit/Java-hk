package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

class ThumbnailStreamOpener {
  private static final FileService DEFAULT_SERVICE = new FileService();
  
  private static final String TAG = "ThumbStreamOpener";
  
  private final ArrayPool byteArrayPool;
  
  private final ContentResolver contentResolver;
  
  private final List<ImageHeaderParser> parsers;
  
  private final ThumbnailQuery query;
  
  private final FileService service;
  
  ThumbnailStreamOpener(List<ImageHeaderParser> paramList, FileService paramFileService, ThumbnailQuery paramThumbnailQuery, ArrayPool paramArrayPool, ContentResolver paramContentResolver) {
    this.service = paramFileService;
    this.query = paramThumbnailQuery;
    this.byteArrayPool = paramArrayPool;
    this.contentResolver = paramContentResolver;
    this.parsers = paramList;
  }
  
  ThumbnailStreamOpener(List<ImageHeaderParser> paramList, ThumbnailQuery paramThumbnailQuery, ArrayPool paramArrayPool, ContentResolver paramContentResolver) {
    this(paramList, DEFAULT_SERVICE, paramThumbnailQuery, paramArrayPool, paramContentResolver);
  }
  
  private String getPath(Uri paramUri) {
    Cursor cursor = this.query.query(paramUri);
    if (cursor != null)
      try {
        if (cursor.moveToFirst())
          return cursor.getString(0); 
      } finally {
        if (cursor != null)
          cursor.close(); 
      }  
    if (cursor != null)
      cursor.close(); 
    return null;
  }
  
  private boolean isValid(File paramFile) {
    boolean bool;
    if (this.service.exists(paramFile) && 0L < this.service.length(paramFile)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  int getOrientation(Uri paramUri) {
    InputStream inputStream2 = null;
    InputStream inputStream3 = null;
    InputStream inputStream1 = null;
    try {
      InputStream inputStream = this.contentResolver.openInputStream(paramUri);
      inputStream1 = inputStream;
      inputStream2 = inputStream;
      inputStream3 = inputStream;
      int i = ImageHeaderParserUtils.getOrientation(this.parsers, inputStream, this.byteArrayPool);
      if (inputStream != null)
        try {
          inputStream.close();
        } catch (IOException iOException) {} 
      return i;
    } catch (IOException iOException) {
      inputStream2 = inputStream3;
    } catch (NullPointerException nullPointerException) {
    
    } finally {}
    inputStream1 = inputStream2;
    if (Log.isLoggable("ThumbStreamOpener", 3)) {
      inputStream1 = inputStream2;
      StringBuilder stringBuilder = new StringBuilder();
      inputStream1 = inputStream2;
      this();
      inputStream1 = inputStream2;
      stringBuilder.append("Failed to open uri: ");
      inputStream1 = inputStream2;
      stringBuilder.append(paramUri);
      inputStream1 = inputStream2;
      Log.d("ThumbStreamOpener", stringBuilder.toString(), nullPointerException);
    } 
    if (inputStream2 != null)
      try {
        inputStream2.close();
      } catch (IOException iOException) {} 
    return -1;
  }
  
  public InputStream open(Uri paramUri) throws FileNotFoundException {
    String str = getPath(paramUri);
    if (TextUtils.isEmpty(str))
      return null; 
    File file = this.service.get(str);
    if (!isValid(file))
      return null; 
    Uri uri = Uri.fromFile(file);
    try {
      return this.contentResolver.openInputStream(uri);
    } catch (NullPointerException nullPointerException) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("NPE opening uri: ");
      stringBuilder.append(paramUri);
      stringBuilder.append(" -> ");
      stringBuilder.append(uri);
      throw (FileNotFoundException)(new FileNotFoundException(stringBuilder.toString())).initCause(nullPointerException);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\data\mediastore\ThumbnailStreamOpener.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */