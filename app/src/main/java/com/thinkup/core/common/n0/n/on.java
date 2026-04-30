package com.thinkup.core.common.n0.n;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class on implements mo {
    private static final String o = "HttpLoaderInterceptor";
    private final Context m;
    private final Map<String, mo> n;
    private final o o0;

    @Override // com.thinkup.core.common.n0.n.mo
    public final com.thinkup.core.common.n0.m.om o(com.thinkup.core.common.n0.m.o0 o0Var) {
        mo moVarO;
        if (this.m != null && o0Var != null) {
            try {
                o oVar = this.o0;
                omVarO = oVar != null ? oVar.o(o0Var) : null;
                return ((omVarO == null || !omVarO.oo()) && (moVarO = o(this.m, o0Var)) != null) ? moVarO.o(o0Var) : omVarO;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return omVarO;
    }

    public on(Context context) {
        context = context instanceof Activity ? context.getApplicationContext() : context;
        this.m = context;
        this.n = new ConcurrentHashMap();
        this.o0 = new o(context);
    }

    @Override // com.thinkup.core.common.n0.n.mo
    public final void o(com.thinkup.core.common.n0.m.om omVar, com.thinkup.core.common.n0.m.o0 o0Var) {
        if (this.m == null || omVar == null || o0Var == null) {
            return;
        }
        try {
            o oVar = this.o0;
            if (oVar != null) {
                oVar.o(omVar, o0Var);
            }
            mo moVarO = o(this.m, o0Var);
            if (moVarO != null) {
                moVarO.o(omVar, o0Var);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.thinkup.core.common.n0.n.mo o(android.content.Context r6, com.thinkup.core.common.n0.m.o0 r7) {
        /*
            r5 = this;
            r0 = 0
            if (r7 == 0) goto L82
            java.util.Map<java.lang.String, com.thinkup.core.common.n0.n.mo> r1 = r5.n
            if (r1 != 0) goto L9
            goto L82
        L9:
            java.lang.String r7 = r7.m()
            java.util.Map<java.lang.String, com.thinkup.core.common.n0.n.mo> r1 = r5.n
            java.lang.Object r1 = r1.get(r7)
            com.thinkup.core.common.n0.n.mo r1 = (com.thinkup.core.common.n0.n.mo) r1
            if (r1 != 0) goto L81
            monitor-enter(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L20
            goto L7d
        L20:
            int r1 = r7.hashCode()     // Catch: java.lang.Throwable -> L35
            r2 = 3
            r3 = 1
            r4 = 2
            switch(r1) {
                case 261237151: goto L4b;
                case 1584672721: goto L41;
                case 1899111790: goto L37;
                case 1976115158: goto L2b;
                default: goto L2a;
            }     // Catch: java.lang.Throwable -> L35
        L2a:
            goto L55
        L2b:
            java.lang.String r1 = "get_area"
            boolean r1 = r7.equals(r1)     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L55
            r1 = r4
            goto L56
        L35:
            r6 = move-exception
            goto L7f
        L37:
            java.lang.String r1 = "eu_traffic"
            boolean r1 = r7.equals(r1)     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L55
            r1 = r3
            goto L56
        L41:
            java.lang.String r1 = "app_strategy"
            boolean r1 = r7.equals(r1)     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L55
            r1 = 0
            goto L56
        L4b:
            java.lang.String r1 = "get_cdn_domain"
            boolean r1 = r7.equals(r1)     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L55
            r1 = r2
            goto L56
        L55:
            r1 = -1
        L56:
            if (r1 == 0) goto L71
            if (r1 == r3) goto L6b
            if (r1 == r4) goto L65
            if (r1 == r2) goto L5f
            goto L76
        L5f:
            com.thinkup.core.common.n0.n.oo r0 = new com.thinkup.core.common.n0.n.oo     // Catch: java.lang.Throwable -> L35
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L35
            goto L76
        L65:
            com.thinkup.core.common.n0.n.n r0 = new com.thinkup.core.common.n0.n.n     // Catch: java.lang.Throwable -> L35
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L35
            goto L76
        L6b:
            com.thinkup.core.common.n0.n.om r0 = new com.thinkup.core.common.n0.n.om     // Catch: java.lang.Throwable -> L35
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L35
            goto L76
        L71:
            com.thinkup.core.common.n0.n.m r0 = new com.thinkup.core.common.n0.n.m     // Catch: java.lang.Throwable -> L35
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L35
        L76:
            if (r0 == 0) goto L7d
            java.util.Map<java.lang.String, com.thinkup.core.common.n0.n.mo> r6 = r5.n     // Catch: java.lang.Throwable -> L35
            r6.put(r7, r0)     // Catch: java.lang.Throwable -> L35
        L7d:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L35
            return r0
        L7f:
            monitor-exit(r5)
            throw r6
        L81:
            return r1
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n0.n.on.o(android.content.Context, com.thinkup.core.common.n0.m.o0):com.thinkup.core.common.n0.n.mo");
    }

    private mo o(Context context, String str) {
        mo ooVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "get_cdn_domain":
                ooVar = new oo(context);
                break;
            case "app_strategy":
                ooVar = new m(context);
                break;
            case "eu_traffic":
                ooVar = new om(context);
                break;
            case "get_area":
                ooVar = new n(context);
                break;
        }
        if (ooVar != null) {
            this.n.put(str, ooVar);
        }
        return ooVar;
    }
}
