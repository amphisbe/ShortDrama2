package com.thinkup.core.oo;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.ooo.onm;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class o00 {
    private static final String o = "PlaceStrategySaver";
    private final Context m;
    private final ConcurrentHashMap<String, n0> n = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, n0> o0 = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, n0> oo = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Integer> om = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Integer> on = new ConcurrentHashMap<>();

    private boolean om(String str, String str2) {
        return o(str, str2, 0) != null;
    }

    public final boolean m(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return this.om.get(sb.toString()) == null;
    }

    public final n0 n(String str, String str2) {
        n0 n0VarO;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        Integer num = this.on.get(str2);
        int iIntValue = num == null ? 0 : num.intValue();
        return (iIntValue != 1 || (n0VarO = o(str, str2, 0)) == null) ? o(str, str2, iIntValue) : n0VarO;
    }

    public final void o0(String str, String str2) {
        String str3 = str + str2;
        Integer num = this.om.get(str3);
        if (num == null) {
            this.om.put(str3, 1);
        } else {
            this.om.put(str3, Integer.valueOf(num.intValue() + 1));
        }
    }

    public final int oo(String str, String str2) {
        String str3 = str + str2;
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.om;
        Integer num = concurrentHashMap != null ? concurrentHashMap.get(str3) : null;
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public o00(Context context) {
        this.m = context;
    }

    public final void m(String str, String str2, int i) {
        String str3 = str + str2;
        if (i == 1) {
            this.oo.remove(str3);
            return;
        }
        if (i == 2) {
            this.n.remove(str3);
        }
        if (i == 0) {
            this.o0.remove(str3);
        }
        onm.o(this.m, oo0.m.o, m(str3, i == 2));
    }

    public final void o(String str, String str2, n0 n0Var, final JSONObject jSONObject, int i) {
        final boolean z;
        if (this.m == null || n0Var == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        final String str3 = str + str2;
        if (i == 1) {
            this.oo.put(str3, n0Var);
            return;
        }
        if (i == 2) {
            this.n.put(str3, n0Var);
            z = true;
        } else {
            this.o0.put(str3, n0Var);
            z = false;
        }
        if (n0Var.onm() != 1 && !n0Var.onom()) {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.oo.o00.1
                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject2 = jSONObject;
                    onm.m(o00.this.m, oo0.m.o, o00.m(str3, z), jSONObject2 == null ? "" : jSONObject2.toString());
                }
            });
        } else {
            com.thinkup.core.common.n.o0n.m().mmn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m(String str, boolean z) {
        return str + "_" + (z ? "PL_SY_COLD_START" : "PL_SY");
    }

    public final void o(String str, int i) {
        this.on.put(str, Integer.valueOf(i));
    }

    public final n0 o(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        int i = this.om.get(sb.toString()) == null ? 2 : 0;
        n0 n0VarO = o(str, str2, i);
        if (n0VarO == null && i == 2) {
            return o(str, str2, 0);
        }
        return n0VarO == null ? o(str, str2, 2) : n0VarO;
    }

    public final n0 o(String str, String str2, int i) {
        ConcurrentHashMap<String, n0> concurrentHashMap;
        while (true) {
            String str3 = str + str2;
            if (i == 1) {
                concurrentHashMap = this.oo;
            } else if (i == 2) {
                concurrentHashMap = this.n;
            } else {
                concurrentHashMap = this.o0;
            }
            n0 n0Var = concurrentHashMap.get(str3);
            if (n0Var == null) {
                if (i != 1) {
                    boolean z = i == 2;
                    String strN = onm.n(this.m, oo0.m.o, m(str3, z), "");
                    if (!TextUtils.isEmpty(strN)) {
                        try {
                            n0 n0VarO = n0.o(str2, new JSONObject(strN));
                            if (n0VarO != null) {
                                n0VarO.o(i);
                                concurrentHashMap.put(str3, n0VarO);
                                return n0VarO;
                            }
                        } catch (Throwable unused) {
                        }
                    } else {
                        if (!z) {
                            break;
                        }
                        i = 0;
                    }
                } else {
                    return null;
                }
            } else {
                return n0Var;
            }
        }
        return null;
    }
}
