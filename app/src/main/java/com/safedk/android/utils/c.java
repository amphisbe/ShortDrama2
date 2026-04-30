package com.safedk.android.utils;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class c {
    private static final String a = "GzipUtil";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be A[Catch: IOException -> 0x00ba, TryCatch #1 {IOException -> 0x00ba, blocks: (B:47:0x00b6, B:51:0x00be, B:53:0x00c3, B:55:0x00c8), top: B:63:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3 A[Catch: IOException -> 0x00ba, TryCatch #1 {IOException -> 0x00ba, blocks: (B:47:0x00b6, B:51:0x00be, B:53:0x00c3, B:55:0x00c8), top: B:63:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c8 A[Catch: IOException -> 0x00ba, TRY_LEAVE, TryCatch #1 {IOException -> 0x00ba, blocks: (B:47:0x00b6, B:51:0x00be, B:53:0x00c3, B:55:0x00c8), top: B:63:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(byte[] r12) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.c.a(byte[]):java.lang.String");
    }

    public static int a(byte[] bArr, byte[] bArr2) {
        int[] iArrD = d(bArr2);
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            while (i > 0 && bArr2[i] != bArr[i2]) {
                i = iArrD[i - 1];
            }
            if (bArr2[i] == bArr[i2]) {
                i++;
            }
            if (i == bArr2.length) {
                return (i2 - bArr2.length) + 1;
            }
        }
        return -1;
    }

    private static int[] d(byte[] bArr) {
        int[] iArr = new int[bArr.length];
        int i = 0;
        for (int i2 = 1; i2 < bArr.length; i2++) {
            while (i > 0 && bArr[i] != bArr[i2]) {
                i = iArr[i - 1];
            }
            if (bArr[i] == bArr[i2]) {
                i++;
            }
            iArr[i2] = i;
        }
        return iArr;
    }

    public static byte[] b(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPInputStream gZIPInputStream;
        byte[] bArr2;
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("Cannot unzip null or empty bytes");
        }
        if (!c(bArr)) {
            return bArr;
        }
        GZIPInputStream gZIPInputStream2 = null;
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(Math.max(1024, bArr.length * 2));
            } catch (IOException e) {
                e = e;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
            gZIPInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            try {
                bArr2 = new byte[8192];
            } catch (Throwable th3) {
                th = th3;
            }
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, i);
                th = th3;
                gZIPInputStream2 = gZIPInputStream;
                if (gZIPInputStream2 != null) {
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException e3) {
                    }
                }
                if (byteArrayOutputStream == null) {
                    throw th;
                }
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } catch (IOException e4) {
                    throw th;
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                gZIPInputStream.close();
            } catch (IOException e5) {
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e6) {
            }
            return byteArray;
        } catch (IOException e7) {
            e = e7;
            Logger.d(a, "Exception in unzipToBytes: ", e.getMessage());
            if (gZIPInputStream != null) {
                try {
                    gZIPInputStream.close();
                } catch (IOException e8) {
                }
            }
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e9) {
                }
            }
            return null;
        }
    }

    public static boolean c(byte[] bArr) {
        return bArr[0] == 31 && bArr[1] == -117;
    }

    public static String a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPInputStream gZIPInputStream;
        byte[] bArr;
        if (str == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        GZIPInputStream gZIPInputStream2 = null;
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArrDecode));
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(Math.max(1024, bArrDecode.length * 2));
            } catch (IOException e) {
                e = e;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
            gZIPInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            try {
                bArr = new byte[8192];
            } catch (Throwable th3) {
                th = th3;
            }
            while (true) {
                int i = gZIPInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
                th = th3;
                gZIPInputStream2 = gZIPInputStream;
                if (gZIPInputStream2 != null) {
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException e3) {
                    }
                }
                if (byteArrayOutputStream == null) {
                    throw th;
                }
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } catch (IOException e4) {
                    throw th;
                }
            }
            String str2 = new String(byteArrayOutputStream.toByteArray(), Charset.forName("UTF-8"));
            try {
                gZIPInputStream.close();
            } catch (IOException e5) {
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e6) {
            }
            return str2;
        } catch (IOException e7) {
            e = e7;
            Logger.d(a, "First attempt failed, trying double decode: ", e.getMessage());
            if (gZIPInputStream != null) {
                try {
                    gZIPInputStream.close();
                } catch (IOException e8) {
                }
            }
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e9) {
                }
            }
            byte[] bArrDecode2 = Base64.decode(new String(bArrDecode, Charset.forName("UTF-8")), 0);
            try {
                gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArrDecode2));
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream(Math.max(1024, bArrDecode2.length * 2));
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream = null;
            }
            try {
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int i2 = gZIPInputStream.read(bArr2);
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i2);
                }
                String str3 = new String(byteArrayOutputStream.toByteArray(), Charset.forName("UTF-8"));
                try {
                    gZIPInputStream.close();
                } catch (IOException e10) {
                }
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e11) {
                }
                try {
                    gZIPInputStream.close();
                } catch (IOException e12) {
                }
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e13) {
                }
                return str3;
            } catch (Throwable th6) {
                th = th6;
                gZIPInputStream2 = gZIPInputStream;
                if (gZIPInputStream2 != null) {
                    try {
                        try {
                            gZIPInputStream2.close();
                        } catch (IOException e14) {
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
                if (byteArrayOutputStream == null) {
                    throw th;
                }
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } catch (IOException e15) {
                    throw th;
                }
            }
        }
    }
}
