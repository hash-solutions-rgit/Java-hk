/*    */ package com.huawei.hms.scankit.p;public class p { private static final int[] a = $d2j$hex$c1b339d6$decode_I("000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001000000010000000100000001000000010000000200000002000000020000000200000002000000030000000300000003000000030000000400000004000000040000000400000005000000050000000500000006000000060000000600000007000000070000000700000008000000080000000900000009000000090000000a0000000a0000000b0000000b0000000b0000000c0000000c0000000d0000000d0000000e0000000e0000000f0000000f00000010000000100000001100000011000000120000001200000013000000140000001400000015000000150000001600000016000000170000001800000018000000190000001a0000001a0000001b0000001c0000001c0000001d0000001e0000001e0000001f000000200000002000000021000000220000002300000023000000240000002500000026000000260000002700000028000000290000002a0000002a0000002b0000002c0000002d0000002e0000002f00000030000000300000003100000032000000330000003400000035000000360000003700000038000000390000003a0000003b0000003c0000003d0000003e0000003f000000400000004100000042000000430000004400000045000000460000004700000048000000490000004a0000004b0000004c0000004d0000004e0000004f00000051000000520000005300000054000000550000005600000057000000590000005a0000005b0000005c0000005d0000005f00000060000000610000006200000064000000650000006600000067000000690000006a0000006b0000006d0000006e0000006f000000710000007200000073000000750000007600000077000000790000007a0000007b0000007d0000007e000000800000008100000083000000840000008500000087000000880000008a0000008b0000008d0000008e000000900000009100000093000000940000009600000097000000990000009a0000009c0000009e0000009f000000a1000000a2000000a4000000a6000000a7000000a9000000aa000000ac000000ae000000af000000b1000000b3000000b4000000b6000000b8000000b9000000bb000000bd000000bf000000c0000000c2000000c4000000c6000000c7000000c9000000cb000000cd000000cf000000d0000000d2000000d4000000d6000000d8000000d9000000db000000dd000000df000000e1000000e3000000e5000000e7000000e9000000ea000000ec000000ee000000f0000000f2000000f4000000f6000000f8000000fa000000fc000000fe000000"); private ah b; private ah c; private ah d; private ah e; private ah f; private ah g; private ah h; private ah i; private ah j; private ah k; private ah l; private ah m; private ah n; private ah o; public static ah g(ah paramah) throws e { byte[] arrayOfByte = paramah.d().a().a(); if (arrayOfByte != null && arrayOfByte.length > 0) { int i = arrayOfByte.length; float[] arrayOfFloat = new float[i]; boolean bool = false; float f3 = 0.0F; byte b = 0; float f1; for (f1 = 255.0F; b < arrayOfByte.length; f1 = f5) { arrayOfFloat[b] = (arrayOfByte[b] & 0xFF) / 255.0F; if (arrayOfFloat[b] < 0.5D) { arrayOfFloat[b] = arrayOfFloat[b] * 2.0F * arrayOfFloat[b]; }
/*    */         else if (arrayOfFloat[b] > 0.5D) { arrayOfFloat[b] = (arrayOfFloat[b] - 1.0F) * -2.0F * (arrayOfFloat[b] - 1.0F) + 1.0F; }
/*    */          float f4 = f3; if (arrayOfFloat[b] > f3)
/*    */           f4 = arrayOfFloat[b];  float f5 = f1; if (arrayOfFloat[b] < f1)
/*    */           f5 = arrayOfFloat[b];  b++; f3 = f4; }
/*    */        float f2 = f3 - f1; if (Math.abs(f2) >= 0.001D) { arrayOfByte = new byte[arrayOfByte.length]; for (b = bool; b < i; b++)
/*    */           arrayOfByte[b] = (byte)((int)((arrayOfFloat[b] - f1) / f2 * 255.0F) & 0xFF);  paramah = new ah(new am(new u(arrayOfByte, paramah.a(), paramah.b(), 0, 0, paramah.a(), paramah.b(), false))); }
/*    */       else
/*    */       { throw e.a(); }
/*    */        }
/*    */      return paramah; }
/* 12 */   private static long[] $d2j$hex$c1b339d6$decode_J(String src) { byte[] d = $d2j$hex$c1b339d6$decode_B(src);
/* 13 */     ByteBuffer b = ByteBuffer.wrap(d);
/* 14 */     b.order(ByteOrder.LITTLE_ENDIAN);
/* 15 */     LongBuffer s = b.asLongBuffer();
/* 16 */     long[] data = new long[d.length / 8];
/* 17 */     s.get(data);
/* 18 */     return data; }
/*    */   public static ah h(ah paramah) throws e { byte[] arrayOfByte = paramah.d().a().a(); ah ah1 = paramah; if (arrayOfByte != null) { ah1 = paramah; if (arrayOfByte.length > 0) { byte[] arrayOfByte1 = new byte[arrayOfByte.length]; for (byte b = 0; b < arrayOfByte.length; b++) arrayOfByte1[b] = (byte)(a[arrayOfByte[b] & 0xFF] & 0xFF);  ah1 = new ah(new am(new u(arrayOfByte1, paramah.a(), paramah.b(), 0, 0, paramah.a(), paramah.b(), false))); }  }  return ah1; }
/*    */   public ah a(ah paramah) throws e { if (this.f == null) this.f = g(paramah);  return this.f; }
/*    */   public ah a(ah paramah, float paramFloat) { if (this.b == null) if (cz.a) { this.b = o.a(cz.b, paramah, paramFloat); } else { this.b = o.a(paramah, paramFloat); }   return this.b; }
/* 22 */   public void a() { this.h = null; this.j = null; this.k = null; this.l = null; this.m = null; this.n = null; this.o = null; } public ah b(ah paramah) throws e { if (this.d == null) this.d = h(paramah);  return this.d; } public ah b(ah paramah, float paramFloat) { if (this.c == null) if (cz.a) { this.c = o.a(cz.b, paramah, paramFloat); } else { this.c = o.a(paramah, paramFloat); }   return this.c; } public ah c(ah paramah) throws e { if (this.e == null) this.e = h(paramah);  return this.e; } public ah c(ah paramah, float paramFloat) { if (this.g == null) if (cz.a) { this.g = o.a(cz.b, paramah, paramFloat); } else { this.g = o.a(paramah, paramFloat); }   return this.g; } private static int[] $d2j$hex$c1b339d6$decode_I(String src) { byte[] d = $d2j$hex$c1b339d6$decode_B(src);
/* 23 */     ByteBuffer b = ByteBuffer.wrap(d);
/* 24 */     b.order(ByteOrder.LITTLE_ENDIAN);
/* 25 */     IntBuffer s = b.asIntBuffer();
/* 26 */     int[] data = new int[d.length / 4];
/* 27 */     s.get(data);
/* 28 */     return data; }
/*    */   public ah d(ah paramah) throws e { if (this.l == null) this.l = g(paramah);  return this.l; }
/*    */   public ah d(ah paramah, float paramFloat) { if (this.h == null) if (cz.a) { this.h = o.a(cz.b, paramah, paramFloat); } else { this.h = o.a(paramah, paramFloat); }   return this.h; }
/*    */   public ah e(ah paramah) throws e { if (this.n == null) this.n = h(paramah);  return this.n; }
/* 32 */   public ah e(ah paramah, float paramFloat) { if (this.i == null) if (cz.a) { this.i = o.a(cz.b, paramah, paramFloat); } else { this.i = o.a(paramah, paramFloat); }   return this.i; } public ah f(ah paramah) throws e { if (this.o == null) this.o = g(paramah);  return this.o; } public ah f(ah paramah, float paramFloat) { if (this.k == null) if (cz.a) { this.k = o.a(cz.b, paramah, paramFloat); } else { this.k = o.a(paramah, paramFloat); }   return this.k; } public ah g(ah paramah, float paramFloat) { if (this.j == null) if (cz.a) { this.j = o.a(cz.b, paramah, paramFloat); } else { this.j = o.a(paramah, paramFloat); }   return this.j; } public ah h(ah paramah, float paramFloat) { if (this.m == null) if (cz.a) { this.m = o.a(cz.b, paramah, paramFloat); } else { this.m = o.a(paramah, paramFloat); }   return this.m; } private static short[] $d2j$hex$c1b339d6$decode_S(String src) { byte[] d = $d2j$hex$c1b339d6$decode_B(src);
/* 33 */     ByteBuffer b = ByteBuffer.wrap(d);
/* 34 */     b.order(ByteOrder.LITTLE_ENDIAN);
/* 35 */     ShortBuffer s = b.asShortBuffer();
/* 36 */     short[] data = new short[d.length / 2];
/* 37 */     s.get(data);
/* 38 */     return data; }
/*    */ 
/*    */   
/*    */   private static byte[] $d2j$hex$c1b339d6$decode_B(String src) {
/* 42 */     char[] d = src.toCharArray();
/* 43 */     byte[] ret = new byte[src.length() / 2];
/* 44 */     for (int i = 0; i < ret.length; i++) {
/* 45 */       int hh, ll; char h = d[2 * i];
/* 46 */       char l = d[2 * i + 1];
/*    */       
/* 48 */       if (h >= '0' && h <= '9') {
/* 49 */         hh = h - 48;
/* 50 */       } else if (h >= 'a' && h <= 'f') {
/* 51 */         hh = h - 97 + 10;
/* 52 */       } else if (h >= 'A' && h <= 'F') {
/* 53 */         hh = h - 65 + 10;
/*    */       } else {
/* 55 */         throw new RuntimeException();
/*    */       } 
/*    */       
/* 58 */       if (l >= '0' && l <= '9') {
/* 59 */         ll = l - 48;
/* 60 */       } else if (l >= 'a' && l <= 'f') {
/* 61 */         ll = l - 97 + 10;
/* 62 */       } else if (l >= 'A' && l <= 'F') {
/* 63 */         ll = l - 65 + 10;
/*    */       } else {
/* 65 */         throw new RuntimeException();
/*    */       } 
/* 67 */       ret[i] = (byte)(hh << 4 | ll);
/*    */     } 
/* 69 */     return ret;
/*    */   } }


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\p.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */