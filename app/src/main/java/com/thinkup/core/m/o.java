package com.thinkup.core.m;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.o00o;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.oo.o0o;
import com.thinkup.core.common.ooo;
import com.thinkup.core.oo.n0;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class o {
    private static volatile o on;
    o0o o;
    Context o0;
    private final String om = getClass().getSimpleName();
    ConcurrentHashMap<String, o00o> oo = new ConcurrentHashMap<>(3);
    SimpleDateFormat m = new SimpleDateFormat("yyyyMMdd");
    SimpleDateFormat n = new SimpleDateFormat("yyyyMMddHH");

    public static o o(Context context) {
        if (on == null) {
            synchronized (o.class) {
                try {
                    if (on == null) {
                        on = new o(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return on;
    }

    private o(Context context) {
        this.o = o0o.o(com.thinkup.core.common.oo.oo.o(context));
        this.o0 = context;
    }

    public final void o() {
        com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.m.o.1
            @Override // java.lang.Runnable
            public final void run() {
                o oVar = o.this;
                oVar.o.o(oVar.m.format(new Date(System.currentTimeMillis())));
            }
        }, 2);
    }

    public final int o(n0 n0Var, String str) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (n0Var == null) {
            return m.nm;
        }
        int iO = m.o(o0n.m().on()).o(str, String.valueOf(n0Var.o00n()), n0Var.o0m0(), n0Var.o0mo());
        if (iO != m.nm) {
            return iO;
        }
        if (!o0n.m().oon()) {
            if (n0Var.o0m0() == -1 && n0Var.o0mo() == -1) {
                return m.nm;
            }
            o00o o00oVarO = o(str, n0Var.o00n());
            int iIntValue = o00oVarO != null ? o00oVarO.n : 0;
            int iIntValue2 = o00oVarO != null ? o00oVarO.o0 : 0;
            Date date = new Date();
            int i = Integer.parseInt(m.m(date));
            int i2 = Integer.parseInt(m.n(date));
            ConcurrentHashMap<String, Long> concurrentHashMap = m.o(o0n.m().on()).mm;
            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                Long l = concurrentHashMap.get("day_" + i + "_" + str);
                if (l != null) {
                    iIntValue += l.intValue();
                }
                Long l2 = concurrentHashMap.get("hour_" + i2 + "_" + str);
                if (l2 != null) {
                    iIntValue2 += l2.intValue();
                }
            }
            if (n0Var.o0m0() != -1 && iIntValue >= n0Var.o0m0()) {
                return 2;
            }
            if (n0Var.o0mo() != -1 && iIntValue2 >= n0Var.o0mo()) {
                return 2;
            }
        }
        return m.nm;
    }

    public final int o(String str, o0mm o0mmVar, int i) {
        String strM0o;
        int iO;
        try {
            int iNm = o0mmVar.nm();
            strM0o = o0mmVar.m0o();
            m mVarO = m.o(o0n.m().on());
            String strValueOf = String.valueOf(iNm);
            String strValueOf2 = String.valueOf(i);
            long jO00 = o0mmVar.o00();
            long jO0o = o0mmVar.o0o();
            o0mmVar.m00();
            iO = mVarO.o(strValueOf, strM0o, strValueOf2, jO00, jO0o);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (iO != m.nm) {
            return iO;
        }
        if (!o0n.m().oon()) {
            if (o0mmVar.o0o() == -1 && o0mmVar.o00() == -1) {
                return m.nm;
            }
            o00o.o oVarO = o(str, o0mmVar.m0o(), i);
            if (oVarO == null) {
                return m.nm;
            }
            int iIntValue = oVarO.o0;
            int iIntValue2 = oVarO.oo;
            Date date = new Date();
            int i2 = Integer.parseInt(m.m(date));
            int i3 = Integer.parseInt(m.n(date));
            ConcurrentHashMap<String, Long> concurrentHashMap = m.o(o0n.m().on()).no;
            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                Long l = concurrentHashMap.get("day_" + i2 + "_" + strM0o);
                if (l != null) {
                    iIntValue += l.intValue();
                }
                Long l2 = concurrentHashMap.get("hour_" + i3 + "_" + strM0o);
                if (l2 != null) {
                    iIntValue2 += l2.intValue();
                }
            }
            if (o0mmVar.o0o() != -1 && iIntValue2 >= o0mmVar.o0o()) {
                return 2;
            }
            if (o0mmVar.o00() != -1 && iIntValue >= o0mmVar.o00()) {
                return 2;
            }
        }
        return m.nm;
    }

    public final o00o o(String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = this.m.format(new Date(jCurrentTimeMillis));
        String str3 = this.n.format(new Date(jCurrentTimeMillis));
        o00o o00oVarO = this.oo.get(str);
        if (o00oVarO != null) {
            if (!TextUtils.equals(o00oVarO.on, str2)) {
                o00oVarO.n = 0;
                o00oVarO.on = str2;
                o00oVarO.o0 = 0;
                o00oVarO.om = str3;
            } else if (!TextUtils.equals(o00oVarO.om, str3)) {
                o00oVarO.o0 = 0;
                o00oVarO.om = str3;
            }
        }
        synchronized (ooo.o().o(str)) {
            if (o00oVarO == null) {
                try {
                    o00oVarO = this.o.o(str, str2, str3);
                    if (o00oVarO == null) {
                        o00oVarO = new o00o();
                        o00oVarO.m = str;
                        o00oVarO.o = i;
                    }
                    o00oVarO.on = str2;
                    o00oVarO.om = str3;
                    this.oo.put(str, o00oVarO);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o00oVarO;
    }

    public final o00o.o o(String str, String str2, int i) {
        o00o.o oVarO;
        o00o o00oVarO = o(str, i);
        if (o00oVarO == null || (oVarO = o00oVarO.o(str2)) == null) {
            return null;
        }
        if (!TextUtils.equals(oVarO.n, o00oVarO.on)) {
            oVarO.n = o00oVarO.on;
            oVarO.o0 = 0;
            oVarO.m = o00oVarO.om;
            oVarO.oo = 0;
            return oVarO;
        }
        if (!TextUtils.equals(oVarO.m, o00oVarO.om)) {
            oVarO.m = o00oVarO.om;
            oVarO.oo = 0;
        }
        return oVarO;
    }

    public final int[] o(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int[] iArrO = this.o.o(i, this.m.format(new Date(jCurrentTimeMillis)), this.n.format(new Date(jCurrentTimeMillis)));
        int i2 = iArrO[0];
        int i3 = iArrO[1];
        return iArrO;
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, String str2, String str3) {
        m.o(o0n.m().on()).o(n0Var.n0n(), str, str2, str3);
    }
}
