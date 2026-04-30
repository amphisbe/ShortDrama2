package com.safedk.android.a;

import com.mbridge.msdk.foundation.download.Command;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.net.MalformedURLException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class b implements Runnable {
    private static final String a = "ConfigDownload";
    private static final int b = 2;
    private static final int[] c = {60000, 300000};
    private e d;
    private final String e;
    private final String f;

    public b(e eVar, String str, String str2) {
        this.d = new e();
        this.d = eVar;
        this.e = str;
        this.f = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[PHI: r8
  0x0077: PHI (r8v4 com.safedk.android.a.f) = (r8v2 com.safedk.android.a.f), (r8v6 com.safedk.android.a.f) binds: [B:22:0x0075, B:38:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.a.b.run():void");
    }

    private String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            char[] cArr = new char[65536];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i == -1) {
                    break;
                }
                sb.append(cArr, 0, i);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            Logger.e(a, "Failed to read configuration from input stream", e);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x003a, code lost:
    
        if (r2 != null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int a(com.safedk.android.a.f r10) throws java.io.IOException {
        /*
            r9 = this;
            int r0 = r10.b()
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "response code = "
            r4 = 0
            r2[r4] = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r5 = 1
            r2[r5] = r3
            java.lang.String r3 = "ConfigDownload"
            com.safedk.android.utils.Logger.d(r3, r2)
            r2 = 0
            r6 = 300(0x12c, float:4.2E-43)
            if (r0 >= r6) goto L74
            java.io.InputStream r2 = r10.e()     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            java.lang.String r6 = r9.a(r2)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            java.lang.String r8 = "response = "
            r7[r4] = r8     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            r7[r5] = r6     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            com.safedk.android.utils.Logger.d(r3, r7)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            com.safedk.android.a.e r7 = r9.d     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            java.lang.String r10 = r9.b(r10)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            r7.a(r6, r10)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L54
            if (r2 == 0) goto L6c
            goto L69
        L3d:
            r10 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L6d
            java.lang.String r6 = "Caught exception"
            r1[r4] = r6     // Catch: java.lang.Throwable -> L6d
            r1[r5] = r10     // Catch: java.lang.Throwable -> L6d
            com.safedk.android.utils.Logger.e(r3, r1)     // Catch: java.lang.Throwable -> L6d
            com.safedk.android.analytics.reporters.CrashReporter r1 = new com.safedk.android.analytics.reporters.CrashReporter     // Catch: java.lang.Throwable -> L6d
            r1.<init>()     // Catch: java.lang.Throwable -> L6d
            r1.caughtException(r10)     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L6c
            goto L69
        L54:
            r10 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L6d
            java.lang.String r6 = "Failed to get response from server"
            r1[r4] = r6     // Catch: java.lang.Throwable -> L6d
            r1[r5] = r10     // Catch: java.lang.Throwable -> L6d
            com.safedk.android.utils.Logger.e(r3, r1)     // Catch: java.lang.Throwable -> L6d
            com.safedk.android.a.e r10 = r9.d     // Catch: java.lang.Throwable -> L6d
            java.lang.String r1 = "Failed to read data from connection"
            r10.a(r1)     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L6c
        L69:
            r2.close()
        L6c:
            goto L81
        L6d:
            r10 = move-exception
            if (r2 == 0) goto L73
            r2.close()
        L73:
            throw r10
        L74:
            r1 = 304(0x130, float:4.26E-43)
            if (r0 != r1) goto L82
            com.safedk.android.a.e r1 = r9.d
            java.lang.String r10 = r9.b(r10)
            r1.a(r2, r10)
        L81:
            return r0
        L82:
            java.io.InputStream r10 = r10.g()
            java.lang.String r1 = r9.a(r10)
            com.safedk.android.a.e r2 = r9.d
            r2.a(r1)
            if (r10 == 0) goto L94
            r10.close()
        L94:
            java.net.HttpRetryException r10 = new java.net.HttpRetryException
            r10.<init>(r1, r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.a.b.a(com.safedk.android.a.f):int");
    }

    private int a(int i) {
        return c[i];
    }

    private boolean a(Exception exc) {
        if (exc.getClass().isInstance(InterruptedIOException.class) || exc.getClass().isInstance(UnknownHostException.class) || exc.getClass().isInstance(MalformedURLException.class)) {
            return false;
        }
        return true;
    }

    private String b(f fVar) {
        return fVar.b(Command.HTTP_HEADER_ETAG);
    }
}
