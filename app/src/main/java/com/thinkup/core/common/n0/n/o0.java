package com.thinkup.core.common.n0.n;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.ooo.onm;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class o0 implements mo {
    public static final String o = "thinkup_app_pl_cl_retry";
    protected final Context m;
    protected final Object o0 = new Object();
    protected final Map<String, Long> n = new ConcurrentHashMap(1);

    public boolean m(com.thinkup.core.common.n0.m.o0 o0Var) {
        return false;
    }

    public String n(com.thinkup.core.common.n0.m.o0 o0Var) {
        return o0Var != null ? o0Var.o() : "";
    }

    public o0(Context context) {
        this.m = context;
    }

    @Override // com.thinkup.core.common.n0.n.mo
    public com.thinkup.core.common.n0.m.om o(com.thinkup.core.common.n0.m.o0 o0Var) {
        String strN = n(o0Var);
        if (this.n != null && !TextUtils.isEmpty(strN)) {
            com.thinkup.core.common.n0.m.om omVarO = com.thinkup.core.common.n0.m.om.o();
            synchronized (this.o0) {
                try {
                    Long lValueOf = this.n.get(strN);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(onm.m(this.m, "thinkup_app_pl_cl_retry", strN, 0L));
                        this.n.put(strN, lValueOf);
                    }
                    boolean z = false;
                    if (lValueOf.longValue() == 0) {
                        omVarO.o(false);
                    } else if (lValueOf.longValue() == -1) {
                        omVarO.o(true);
                        omVarO.m(700);
                    } else {
                        if (System.currentTimeMillis() - lValueOf.longValue() < 0) {
                            z = true;
                        }
                        if (z) {
                            omVarO.m(700);
                        }
                        omVarO.o(z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return omVarO;
        }
        return null;
    }
}
