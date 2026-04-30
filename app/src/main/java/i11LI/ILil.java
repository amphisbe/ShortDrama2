package i11LI;

import java.io.BufferedInputStream;
import org.greenrobot.osgi.framework.ServicePermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILil {

    /* JADX INFO: renamed from: i11LI.ILil$ILil, reason: collision with other inner class name */
    public static class C1032ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ILil f29830IL1Iii = new ILil();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.BufferedInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String IL1Iii(java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5c
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5c
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L79
            r2.write(r6)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L79
            r6 = 10
            r2.write(r6)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L79
            r2.flush()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L79
            r2.close()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L79
            r1.waitFor()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L79
            java.lang.String r6 = m9974IL(r3)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L79
            r2.close()     // Catch: java.io.IOException -> L3a
            goto L3e
        L3a:
            r0 = move-exception
            r0.printStackTrace()
        L3e:
            r3.close()     // Catch: java.io.IOException -> L42
            goto L46
        L42:
            r0 = move-exception
            r0.printStackTrace()
        L46:
            r1.destroy()
            return r6
        L4a:
            r6 = move-exception
        L4b:
            r0 = r2
            goto L5f
        L4d:
            r6 = move-exception
            r3 = r0
            goto L4b
        L50:
            r3 = r0
            goto L79
        L52:
            r6 = move-exception
            r3 = r0
            goto L5f
        L55:
            r2 = r0
        L56:
            r3 = r2
            goto L79
        L58:
            r6 = move-exception
            r1 = r0
            r3 = r1
            goto L5f
        L5c:
            r1 = r0
            r2 = r1
            goto L56
        L5f:
            if (r0 == 0) goto L69
            r0.close()     // Catch: java.io.IOException -> L65
            goto L69
        L65:
            r0 = move-exception
            r0.printStackTrace()
        L69:
            if (r3 == 0) goto L73
            r3.close()     // Catch: java.io.IOException -> L6f
            goto L73
        L6f:
            r0 = move-exception
            r0.printStackTrace()
        L73:
            if (r1 == 0) goto L78
            r1.destroy()
        L78:
            throw r6
        L79:
            if (r2 == 0) goto L83
            r2.close()     // Catch: java.io.IOException -> L7f
            goto L83
        L7f:
            r6 = move-exception
            r6.printStackTrace()
        L83:
            if (r3 == 0) goto L8d
            r3.close()     // Catch: java.io.IOException -> L89
            goto L8d
        L89:
            r6 = move-exception
            r6.printStackTrace()
        L8d:
            if (r1 == 0) goto L92
            r1.destroy()
        L92:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i11LI.ILil.IL1Iii(java.lang.String):java.lang.String");
    }

    public String ILil(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod(ServicePermission.GET, String.class).invoke(null, str);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public ILil() {
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m9974IL(BufferedInputStream bufferedInputStream) {
        int i;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } while (i >= 512);
        return sb.toString();
    }

    public static final ILil I1I() {
        return C1032ILil.f29830IL1Iii;
    }
}
