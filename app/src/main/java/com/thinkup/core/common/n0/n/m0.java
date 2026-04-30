package com.thinkup.core.common.n0.n;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.ooo.onm;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class m0 {
    private static final String o = "HttpReqLimitInterceptor";
    private final Object m = new Object();
    private final Context n;
    private final Map<String, Long> o0;
    private long om;
    private final o oo;

    private void m(com.thinkup.core.common.n0.m.o0 o0Var) {
        String strO = o(o0Var);
        String strO0 = o0(o0Var);
        this.o0.put(strO, 0L);
        com.thinkup.core.common.o0m.o oVarN = onm.n(this.n, "thinkup_app_pl_cl_retry");
        oVarN.o(strO, 0L);
        oVarN.o(strO0, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x0034, B:16:0x0043, B:33:0x0096, B:35:0x009c, B:37:0x00a2, B:38:0x00b0, B:40:0x00b6, B:42:0x00c0, B:46:0x00e4, B:48:0x00e8, B:50:0x00ec, B:52:0x00f2, B:54:0x00f8, B:55:0x00fa, B:57:0x0105, B:58:0x010c, B:59:0x0114, B:44:0x00cb, B:45:0x00da, B:60:0x011e, B:21:0x004b, B:23:0x006d, B:27:0x007d), top: B:71:0x0034, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f2 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x0034, B:16:0x0043, B:33:0x0096, B:35:0x009c, B:37:0x00a2, B:38:0x00b0, B:40:0x00b6, B:42:0x00c0, B:46:0x00e4, B:48:0x00e8, B:50:0x00ec, B:52:0x00f2, B:54:0x00f8, B:55:0x00fa, B:57:0x0105, B:58:0x010c, B:59:0x0114, B:44:0x00cb, B:45:0x00da, B:60:0x011e, B:21:0x004b, B:23:0x006d, B:27:0x007d), top: B:71:0x0034, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x0034, B:16:0x0043, B:33:0x0096, B:35:0x009c, B:37:0x00a2, B:38:0x00b0, B:40:0x00b6, B:42:0x00c0, B:46:0x00e4, B:48:0x00e8, B:50:0x00ec, B:52:0x00f2, B:54:0x00f8, B:55:0x00fa, B:57:0x0105, B:58:0x010c, B:59:0x0114, B:44:0x00cb, B:45:0x00da, B:60:0x011e, B:21:0x004b, B:23:0x006d, B:27:0x007d), top: B:71:0x0034, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.core.common.n0.m.om o(com.thinkup.core.common.n0.m.o0 r18, com.thinkup.core.common.n0.m.om r19) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n0.n.m0.o(com.thinkup.core.common.n0.m.o0, com.thinkup.core.common.n0.m.om):com.thinkup.core.common.n0.m.om");
    }

    public static class o {
        public long m;
        public boolean n = true;
        public int o = 5;

        public o(long j) {
            this.m = j;
        }
    }

    private static String n(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_req_frist_timestamp";
    }

    private static String o0(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_req_count";
    }

    private static String om(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_data_timestamp";
    }

    private static String oo(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_data";
    }

    public m0(Context context, Map<String, Long> map, o oVar) {
        this.n = context;
        this.o0 = map;
        this.oo = oVar;
    }

    private int m() {
        o oVar = this.oo;
        if (oVar != null) {
            return oVar.o;
        }
        return 5;
    }

    public final void o(com.thinkup.core.common.n0.m.om omVar, com.thinkup.core.common.n0.m.o0 o0Var) {
        Object objOn = omVar.on();
        try {
            synchronized (this.m) {
                try {
                    o oVar = this.oo;
                    if (oVar != null && oVar.n && objOn != null) {
                        onm.m(this.n, "thinkup_app_pl_cl_retry", oo(o0Var), objOn.toString());
                        onm.o(this.n, "thinkup_app_pl_cl_retry", om(o0Var), System.currentTimeMillis());
                    }
                    String strO = o(o0Var);
                    String strO0 = o0(o0Var);
                    this.o0.put(strO, 0L);
                    com.thinkup.core.common.o0m.o oVarN = onm.n(this.n, "thinkup_app_pl_cl_retry");
                    oVarN.o(strO, 0L);
                    oVarN.o(strO0, 0L);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public static String o(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_req_next_timestamp";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o(com.thinkup.core.common.n0.m.om omVar, com.thinkup.core.common.n0.m.o0 o0Var, com.thinkup.core.common.o0m.o oVar) {
        o oVar2 = this.oo;
        if (oVar2 == null || oVar2.n) {
            long jLongValue = ((Long) oVar.m(om(o0Var), 0L)).longValue();
            String jSONObject = (String) oVar.m(oo(o0Var), "");
            boolean z = jLongValue > 0 && System.currentTimeMillis() - jLongValue <= o();
            if (TextUtils.isEmpty(jSONObject) || !z) {
                return;
            }
            try {
                jSONObject = new JSONObject(jSONObject);
            } catch (Throwable unused) {
            }
            try {
                omVar.o(jSONObject);
                omVar.m(200);
                omVar.o(true);
            } catch (Throwable unused2) {
            }
        }
    }

    private long o(com.thinkup.core.common.o0m.o oVar, String str) {
        long j = this.om;
        return j <= 0 ? ((Long) oVar.m(str, 0L)).longValue() : j;
    }

    private long o() {
        o oVar = this.oo;
        return oVar != null ? oVar.m : com.thinkup.core.common.om.n.m;
    }
}
