package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LQ {
    private static final String gb = "PAGMediationSDK_" + LQ.class.getSimpleName();
    private com.bytedance.sdk.openadsdk.mediation.Ofk.gb.gq<id> ax;
    private Map<String, id> pFY;

    public static class gb {
        private static LQ gb = new LQ();
    }

    public static LQ gb() {
        return gb.gb;
    }

    public id pFY(String str) {
        if (this.ax == null) {
            return null;
        }
        Map<String, id> map = this.pFY;
        id idVar = map != null ? map.get(str) : null;
        if (idVar != null) {
            return idVar;
        }
        id idVarAx = this.ax.ax(str);
        if (idVarAx != null) {
            this.pFY.put(idVarAx.pFY(), idVarAx);
        }
        return idVarAx;
    }

    private LQ() {
        this.ax = new com.bytedance.sdk.openadsdk.mediation.Ofk.gb.jK(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        this.pFY = new ConcurrentHashMap();
    }

    public void gb(String str, long j) {
        if (this.ax != null) {
            Map<String, id> map = this.pFY;
            id idVar = map != null ? map.get(str) : null;
            if (idVar != null) {
                idVar.gb(j);
            }
            this.ax.gb(str, j);
        }
    }

    public id pFY(String str, String str2) {
        id idVar = null;
        if (this.ax == null) {
            return null;
        }
        Map<String, id> map = this.pFY;
        if (map != null) {
            idVar = map.get(str + "_" + str2);
        }
        if (idVar != null) {
            return idVar;
        }
        id idVarAx = this.ax.ax(str, str2);
        if (idVarAx != null) {
            this.pFY.put(idVarAx.gq(), idVarAx);
        }
        return idVarAx;
    }

    public void gb(String str, String str2, long j) {
        id idVar;
        if (this.ax != null) {
            Map<String, id> map = this.pFY;
            if (map != null) {
                idVar = map.get(str + "_" + str2);
            } else {
                idVar = null;
            }
            if (idVar != null) {
                idVar.gb(j);
            }
            this.ax.gb(str, str2, j);
        }
    }

    public void gb(String str) {
        if (this.ax != null) {
            Map<String, id> map = this.pFY;
            if (map != null) {
                map.remove(str);
            }
            this.ax.pFY(str);
        }
    }

    public void gb(String str, String str2) {
        if (this.ax != null) {
            Map<String, id> map = this.pFY;
            if (map != null) {
                map.remove(str + "_" + str2);
            }
            this.ax.pFY(str, str2);
        }
    }

    public void gb(id idVar) {
        if (this.ax == null || TextUtils.isEmpty(idVar.Rct())) {
            return;
        }
        Map<String, id> map = this.pFY;
        if (map != null) {
            map.put(idVar.gq(), idVar);
        }
        this.ax.pFY(idVar);
    }
}
