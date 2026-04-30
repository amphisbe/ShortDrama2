package com.smartdigimkt.y7;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.n8.p;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class d implements h {
    public static final String d = "sdm_app_pl_cl_retry";
    protected final Context a;
    protected final Object c = new Object();
    protected final Map<String, Long> b = new ConcurrentHashMap(1);

    public boolean c(com.smartdigimkt.x7.c cVar) {
        return false;
    }

    public String b(com.smartdigimkt.x7.c cVar) {
        return cVar != null ? cVar.b() : "";
    }

    public d(Context context) {
        this.a = context;
    }

    @Override // com.smartdigimkt.y7.h
    public com.smartdigimkt.x7.e a(com.smartdigimkt.x7.c cVar) {
        String strB = b(cVar);
        if (this.b != null && !TextUtils.isEmpty(strB)) {
            com.smartdigimkt.x7.e eVarA = com.smartdigimkt.x7.e.a();
            synchronized (this.c) {
                try {
                    Long lValueOf = this.b.get(strB);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(p.a(this.a, "sdm_app_pl_cl_retry", strB, 0L));
                        this.b.put(strB, lValueOf);
                    }
                    boolean z = false;
                    if (lValueOf.longValue() == 0) {
                        eVarA.a(false);
                    } else if (lValueOf.longValue() == -1) {
                        eVarA.a(true);
                        eVarA.b(700);
                    } else {
                        if (System.currentTimeMillis() - lValueOf.longValue() < 0) {
                            z = true;
                        }
                        if (z) {
                            eVarA.b(700);
                        }
                        eVarA.a(z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVarA;
        }
        return null;
    }
}
