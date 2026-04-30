package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ofk {
    private static final String gb = "PAGMediationSDK_" + Ofk.class.getSimpleName();
    private com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pFY<Czi> ax;
    private Map<String, Czi> pFY;

    public static class gb {
        private static Ofk gb = new Ofk();
    }

    public static Ofk gb() {
        return gb.gb;
    }

    public Czi pFY(String str) {
        if (this.ax != null) {
            Map<String, Czi> map = this.pFY;
            Czi czi = map != null ? map.get(str) : null;
            if (czi != null) {
                return czi;
            }
            Czi cziAx = this.ax.ax(str);
            if (cziAx != null) {
                Map<String, Czi> map2 = this.pFY;
                if (map2 != null) {
                    map2.put(cziAx.gq(), cziAx);
                }
                return cziAx;
            }
        }
        return null;
    }

    private Ofk() {
        this.ax = new com.bytedance.sdk.openadsdk.mediation.Ofk.gb.ax(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        this.pFY = new ConcurrentHashMap();
    }

    public void gb(String str) {
        if (this.ax != null) {
            Map<String, Czi> map = this.pFY;
            if (map != null) {
                map.remove(str);
            }
            this.ax.pFY(str);
        }
    }

    public void gb(String str, String str2) {
        if (this.ax != null) {
            Map<String, Czi> map = this.pFY;
            if (map != null) {
                map.remove(str + "_" + str2);
            }
            this.ax.pFY(str, str2);
        }
    }

    public Czi pFY(String str, String str2) {
        Czi czi;
        if (this.ax != null) {
            Map<String, Czi> map = this.pFY;
            if (map != null) {
                czi = map.get(str + "_" + str2);
            } else {
                czi = null;
            }
            if (czi != null) {
                return czi;
            }
            Czi cziAx = this.ax.ax(str, str2);
            if (cziAx != null) {
                Map<String, Czi> map2 = this.pFY;
                if (map2 != null) {
                    map2.put(cziAx.gq(), cziAx);
                }
                return cziAx;
            }
        }
        return null;
    }

    public void gb(Czi czi) {
        Czi cziPFY;
        jK jKVar;
        if (czi.gb()) {
            cziPFY = pFY(czi.pFY(), czi.ax());
        } else {
            cziPFY = pFY(czi.pFY());
        }
        if (cziPFY == null) {
            if (this.ax != null) {
                Map<String, Czi> map = this.pFY;
                if (map != null) {
                    map.put(czi.gq(), czi);
                }
                this.ax.pFY(czi);
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        for (jK jKVar2 : cziPFY.Db()) {
            map2.put(jKVar2.ax(), jKVar2);
        }
        for (jK jKVar3 : czi.Db()) {
            if (map2.containsKey(jKVar3.ax()) && (jKVar = (jK) map2.get(jKVar3.ax())) != null) {
                jKVar3.gb(jKVar);
            }
        }
        Map<String, Czi> map3 = this.pFY;
        if (map3 != null) {
            map3.put(czi.gq(), czi);
        }
        pFY(czi);
    }

    public void pFY(Czi czi) {
        if (this.ax != null) {
            Map<String, Czi> map = this.pFY;
            if (map != null) {
                map.put(czi.gq(), czi);
            }
            this.ax.gb(czi);
        }
    }

    public void gb(Czi czi, String str, int i) {
        if (this.ax != null) {
            czi.gb(str, i);
            Map<String, Czi> map = this.pFY;
            if (map != null) {
                map.put(czi.gq(), czi);
            }
            this.ax.gb(czi);
        }
    }

    public void gb(Czi czi, String str, long j) {
        if (this.ax != null) {
            czi.gb(str, j);
            Map<String, Czi> map = this.pFY;
            if (map != null) {
                map.put(czi.gq(), czi);
            }
            this.ax.gb(czi);
        }
    }
}
