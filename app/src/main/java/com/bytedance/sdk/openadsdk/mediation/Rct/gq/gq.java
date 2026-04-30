package com.bytedance.sdk.openadsdk.mediation.Rct.gq;

import android.util.Pair;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.jK;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq {
    private static volatile gq gb;
    private final HashMap<String, jK> pFY = new HashMap<>();

    public static gq gb() {
        if (gb == null) {
            synchronized (gq.class) {
                try {
                    if (gb == null) {
                        gb = new gq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> pFY(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax axVar) {
        jK jKVarJK = jK(is);
        return jKVarJK == null ? new ArrayList<>() : jKVarJK.gb(axVar);
    }

    private jK jK(Is is) {
        jK jKVar;
        String strJK = is.jK();
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVarBPf = is.BPf();
        if (gqVarBPf != null && gqVarBPf.QLD()) {
            jK jKVar2 = this.pFY.get(strJK);
            if (jKVar2 == null) {
                synchronized (this.pFY) {
                    try {
                        jKVar = this.pFY.get(strJK);
                        if (jKVar == null) {
                            jKVar = new jK();
                            this.pFY.put(strJK, jKVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return jKVar;
            }
            return jKVar2;
        }
        return null;
    }

    public void ax(Is is) {
        jK jKVarJK = jK(is);
        if (jKVarJK == null) {
            return;
        }
        jKVarJK.pFY();
    }

    public void gq(Is is) {
        jK jKVarJK = jK(is);
        if (jKVarJK == null) {
            return;
        }
        jKVarJK.ax();
    }

    public boolean pFY(Is is) {
        jK jKVarJK = jK(is);
        if (jKVarJK == null) {
            return false;
        }
        return jKVarJK.gb(is);
    }

    public void pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        jK jKVarJK = jK(axVar.gq());
        if (jKVarJK == null) {
            return;
        }
        jKVarJK.pFY(axVar);
    }

    public boolean gb(Is is) {
        jK jKVarJK = jK(is);
        if (jKVarJK == null) {
            return false;
        }
        return jKVarJK.gb();
    }

    public Pair<ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>, ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is>> gb(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax axVar) {
        jK jKVarJK = jK(is);
        if (jKVarJK == null) {
            return new Pair<>(null, null);
        }
        return jKVarJK.gb(is, axVar);
    }

    public boolean gb(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar) {
        jK jKVarJK = jK(is);
        if (jKVarJK == null) {
            return false;
        }
        return jKVarJK.gb(is, gbVar);
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        jK jKVarJK = jK(axVar.gq());
        if (jKVarJK == null) {
            return;
        }
        jKVarJK.gb(axVar);
    }
}
