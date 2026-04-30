package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConstants;
import java.io.StringReader;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class v1 {
    public static final v1 c = new v1();
    public final h0 a = new h0();
    public Context b;

    public final synchronized void a() {
        try {
            Context context = TapjoyConnectCore.getInstance().getContext();
            this.b = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
            String string = this.b.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).getString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, null);
            if (string != null) {
                try {
                    if (s.a == null) {
                        s.a = v.n;
                    }
                    v vVar = new v(new StringReader(string));
                    try {
                        LinkedHashMap linkedHashMapA = vVar.a();
                        vVar.close();
                        this.a.a(linkedHashMapA);
                    } catch (Throwable th) {
                        vVar.close();
                        throw th;
                    }
                } catch (Exception unused) {
                    sharedPreferences.edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).apply();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.Long r11) {
        /*
            r10 = this;
            r0 = 0
            java.lang.Class<java.lang.RuntimeException> r1 = java.lang.RuntimeException.class
            java.lang.Class<java.lang.Error> r2 = java.lang.Error.class
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Exception -> Lc5
            r3.<init>()     // Catch: java.lang.Exception -> Lc5
            java.lang.String r4 = "placement_request_content_retry_timeout"
            r3.put(r4, r11)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r4 = "placement_request_content_retry_backoff"
            r5 = 0
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Exception -> Lc5
            r6 = 500(0x1f4, double:2.47E-321)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> Lc5
            r7 = 10000(0x2710, double:4.9407E-320)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> Lc5
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            java.lang.Double r8 = java.lang.Double.valueOf(r8)     // Catch: java.lang.Exception -> Lc5
            r9 = 4
            java.lang.Number[] r9 = new java.lang.Number[r9]     // Catch: java.lang.Exception -> Lc5
            r9[r0] = r5     // Catch: java.lang.Exception -> Lc5
            r5 = 1
            r9[r5] = r6     // Catch: java.lang.Exception -> Lc5
            r5 = 2
            r9[r5] = r7     // Catch: java.lang.Exception -> Lc5
            r5 = 3
            r9[r5] = r8     // Catch: java.lang.Exception -> Lc5
            java.util.List r5 = java.util.Arrays.asList(r9)     // Catch: java.lang.Exception -> Lc5
            r3.put(r4, r5)     // Catch: java.lang.Exception -> Lc5
            com.tapjoy.internal.h0 r4 = r10.a     // Catch: java.lang.Exception -> Lc5
            r4.a(r3)     // Catch: java.lang.Exception -> Lc5
            java.io.StringWriter r3 = new java.io.StringWriter     // Catch: java.lang.Exception -> Lc5
            r3.<init>()     // Catch: java.lang.Exception -> Lc5
            com.tapjoy.internal.z r4 = new com.tapjoy.internal.z     // Catch: java.lang.Exception -> Lc5
            r4.<init>(r3)     // Catch: java.lang.Exception -> Lc5
            r4.a(r11)     // Catch: java.io.IOException -> L9a java.lang.Exception -> Lc5
            java.io.StringWriter r11 = r4.a     // Catch: java.io.IOException -> L6f java.lang.Exception -> Lc5
            r11.flush()     // Catch: java.io.IOException -> L6f java.lang.Exception -> Lc5
            java.lang.String r11 = r3.toString()     // Catch: java.io.IOException -> L6f java.lang.Exception -> Lc5
            android.content.Context r1 = r10.b     // Catch: java.lang.Exception -> Lc5
            java.lang.String r2 = "tjcPrefrences"
            android.content.SharedPreferences r0 = r1.getSharedPreferences(r2, r0)     // Catch: java.lang.Exception -> Lc5
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Exception -> Lc5
            java.lang.String r1 = "configurations"
            android.content.SharedPreferences$Editor r11 = r0.putString(r1, r11)     // Catch: java.lang.Exception -> Lc5
            r11.apply()     // Catch: java.lang.Exception -> Lc5
            return
        L6f:
            r11 = move-exception
            boolean r0 = r2.isInstance(r11)     // Catch: java.lang.Exception -> Lc5
            if (r0 != 0) goto L77
            goto L82
        L77:
            java.lang.Object r0 = r2.cast(r11)     // Catch: java.lang.Throwable -> L7e
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> L7e
            throw r0     // Catch: java.lang.Throwable -> L7e
        L7e:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> Lc5
        L82:
            boolean r0 = r1.isInstance(r11)     // Catch: java.lang.Exception -> Lc5
            if (r0 != 0) goto L89
            goto L94
        L89:
            java.lang.Object r0 = r1.cast(r11)     // Catch: java.lang.Throwable -> L90
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> L90
            throw r0     // Catch: java.lang.Throwable -> L90
        L90:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> Lc5
        L94:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> Lc5
            r0.<init>(r11)     // Catch: java.lang.Exception -> Lc5
            throw r0     // Catch: java.lang.Exception -> Lc5
        L9a:
            r11 = move-exception
            boolean r0 = r2.isInstance(r11)     // Catch: java.lang.Exception -> Lc5
            if (r0 != 0) goto La2
            goto Lad
        La2:
            java.lang.Object r0 = r2.cast(r11)     // Catch: java.lang.Throwable -> La9
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> La9
            throw r0     // Catch: java.lang.Throwable -> La9
        La9:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> Lc5
        Lad:
            boolean r0 = r1.isInstance(r11)     // Catch: java.lang.Exception -> Lc5
            if (r0 != 0) goto Lb4
            goto Lbf
        Lb4:
            java.lang.Object r0 = r1.cast(r11)     // Catch: java.lang.Throwable -> Lbb
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> Lbb
            throw r0     // Catch: java.lang.Throwable -> Lbb
        Lbb:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> Lc5
        Lbf:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> Lc5
            r0.<init>(r11)     // Catch: java.lang.Exception -> Lc5
            throw r0     // Catch: java.lang.Exception -> Lc5
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.v1.a(java.lang.Long):void");
    }
}
