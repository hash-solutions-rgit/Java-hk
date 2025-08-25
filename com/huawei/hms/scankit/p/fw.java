package com.huawei.hms.scankit.p;

public enum fw {
  a, b, c, d, e, f, g, h, i, j, k, l;
  
  private static final fw[] m;
  
  static {
    fw fw10 = new fw("ERROR_CORRECTION", 0);
    a = fw10;
    fw fw3 = new fw("CHARACTER_SET", 1);
    b = fw3;
    fw fw11 = new fw("DATA_MATRIX_SHAPE", 2);
    c = fw11;
    fw fw7 = new fw("MIN_SIZE", 3);
    d = fw7;
    fw fw1 = new fw("MAX_SIZE", 4);
    e = fw1;
    fw fw2 = new fw("MARGIN", 5);
    f = fw2;
    fw fw12 = new fw("PDF417_COMPACT", 6);
    g = fw12;
    fw fw5 = new fw("PDF417_COMPACTION", 7);
    h = fw5;
    fw fw8 = new fw("PDF417_DIMENSIONS", 8);
    i = fw8;
    fw fw9 = new fw("AZTEC_LAYERS", 9);
    j = fw9;
    fw fw4 = new fw("QR_VERSION", 10);
    k = fw4;
    fw fw6 = new fw("GS1_FORMAT", 11);
    l = fw6;
    m = new fw[] { 
        fw10, fw3, fw11, fw7, fw1, fw2, fw12, fw5, fw8, fw9, 
        fw4, fw6 };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fw.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */