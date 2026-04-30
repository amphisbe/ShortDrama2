package com.thinkup.core.common;

import android.content.Context;
import android.content.Intent;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.ooo.omm;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class o0o {
    private static volatile o0o m = null;
    public static final String o = "MsgManager";
    private Context n;
    private boolean o0;

    public static o0o o(Context context) {
        if (m == null) {
            synchronized (o0o.class) {
                try {
                    if (m == null) {
                        m = new o0o(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private o0o(Context context) {
        if (context != null) {
            this.n = context.getApplicationContext();
        }
        this.o0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039 A[FALL_THROUGH, PHI: r3
  0x0039: PHI (r3v7 boolean) = (r3v1 boolean), (r3v8 boolean), (r3v0 boolean), (r3v10 boolean) binds: [B:30:0x007e, B:24:0x0064, B:12:0x0036, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r6, com.thinkup.core.common.on.no r7, com.thinkup.core.oo.m r8) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0o.o(int, com.thinkup.core.common.on.no, com.thinkup.core.oo.m):void");
    }

    public final void o(final com.thinkup.core.oo.m mVar) {
        com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.o0o.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (o0o.this.n == null) {
                        return;
                    }
                    String packageName = o0o.this.n.getPackageName();
                    String str = "";
                    for (int i = 0; i < 2; i++) {
                        str = str + packageName;
                    }
                    String strN = com.thinkup.core.common.ooo.nm.n(str);
                    Intent intent = new Intent(strN);
                    intent.putExtra(strN, mVar.mon());
                    intent.putExtra("data", omm.o().toString());
                    intent.putExtra("denied", com.thinkup.core.common.n.o0n.m().om());
                    intent.putExtra("tksw", mVar.n0());
                    intent.setPackage(packageName);
                    com.thinkup.core.common.n.no.o(o0o.this.n).o(intent);
                    com.thinkup.core.common.oo0.oo.o(mVar.n0());
                } catch (Throwable unused) {
                }
            }
        }, 1000L);
    }

    private void o(int i, String str, String str2, String str3, String str4, com.thinkup.core.common.on.n0 n0Var) {
        if (this.n == null) {
            return;
        }
        try {
            Intent intent = new Intent(str);
            intent.putExtra("common", str2);
            intent.putExtra("data", str3);
            intent.putExtra("adsourceId", str4);
            intent.putExtra("networkType", String.valueOf(n0Var.n0n()));
            intent.putExtra("format", n0Var.oono());
            intent.putExtra("showid", n0Var.omm());
            intent.putExtra("tktype", i);
            intent.putExtra("extra_info", com.thinkup.core.common.n.mn.o(n0Var, (TUBaseAdAdapter) null).toString());
            intent.setPackage(this.n.getPackageName());
            com.thinkup.core.common.n.no.o(this.n).o(intent);
        } catch (Throwable unused) {
        }
    }

    public final void o(boolean z) {
        this.o0 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(final java.util.Map<java.lang.String, java.lang.Object> r8, final com.thinkup.core.common.on.n0 r9, final int r10) {
        /*
            r7 = this;
            boolean r0 = r7.o0
            if (r0 != 0) goto L6
            goto L73
        L6:
            com.thinkup.core.common.n.o0n r0 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r0 = r0.on()
            com.thinkup.core.oo.o0 r0 = com.thinkup.core.oo.o0.o(r0)
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            java.lang.String r1 = r1.o00()
            com.thinkup.core.oo.m r0 = r0.m(r1)
            r1 = 4
            if (r10 == r1) goto L47
            r1 = 6
            if (r10 == r1) goto L38
            switch(r10) {
                case 18: goto L28;
                case 19: goto L28;
                case 20: goto L28;
                default: goto L27;
            }
        L27:
            goto L57
        L28:
            java.util.Map r0 = r0.mn0()
            if (r0 == 0) goto L57
            java.lang.String r1 = "dl"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
        L36:
            r3 = r0
            goto L59
        L38:
            java.util.Map r0 = r0.mn0()
            if (r0 == 0) goto L57
            java.lang.String r1 = "click"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            goto L36
        L47:
            java.util.Map r0 = r0.mn0()
            if (r0 == 0) goto L57
            java.lang.String r1 = "show"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            goto L36
        L57:
            r0 = 0
            goto L36
        L59:
            android.content.Context r0 = r7.n
            if (r0 != 0) goto L5e
            goto L73
        L5e:
            if (r3 != 0) goto L74
            com.thinkup.core.common.n.o0n r8 = com.thinkup.core.common.n.o0n.m()
            boolean r8 = r8.m0o()
            if (r8 == 0) goto L73
            java.lang.String r8 = "sendAdxTraminiInfo: fail with empty action,businessType is "
            java.lang.String r9 = java.lang.String.valueOf(r10)
            r8.concat(r9)
        L73:
            return
        L74:
            com.thinkup.core.common.ooo.m.m r0 = com.thinkup.core.common.ooo.m.m.o()
            com.thinkup.core.common.o0o$2 r1 = new com.thinkup.core.common.o0o$2
            r2 = r7
            r6 = r8
            r5 = r9
            r4 = r10
            r1.<init>()
            r8 = 2
            r0.m(r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0o.o(java.util.Map, com.thinkup.core.common.on.n0, int):void");
    }
}
