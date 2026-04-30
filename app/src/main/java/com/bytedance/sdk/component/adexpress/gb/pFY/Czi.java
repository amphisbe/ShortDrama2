package com.bytedance.sdk.component.adexpress.gb.pFY;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Czi {
    private static volatile Czi gb;
    private AtomicBoolean pFY = new AtomicBoolean(false);

    public Set<String> pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return cHk.gb().pFY(str);
    }

    public static Czi gb() {
        if (gb == null) {
            synchronized (Czi.class) {
                try {
                    if (gb == null) {
                        gb = new Czi();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private Czi() {
    }

    private JSONObject ax(String str) {
        com.bytedance.sdk.component.adexpress.gb.gb.ax axVarAx = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax();
        if (axVarAx == null) {
            return null;
        }
        com.bytedance.sdk.component.Czi.pFY.pFY pfyCzi = axVarAx.Czi();
        pfyCzi.pFY(str);
        com.bytedance.sdk.component.Czi.pFY pfyGb = pfyCzi.gb();
        if (pfyGb != null) {
            try {
                if (pfyGb.cHk() && pfyGb.gq() != null) {
                    return PangleNetworkBridge.jsonObjectInit(pfyGb.gq());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private void pFY() {
        if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax() == null) {
            return;
        }
        int iGb = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().gb();
        if (iGb <= 0) {
            iGb = 100;
        }
        List<com.bytedance.sdk.component.adexpress.gb.ax.pFY> listPFY = cHk.gb().pFY();
        if (listPFY == null || listPFY.isEmpty() || iGb >= listPFY.size()) {
            if (listPFY == null) {
                return;
            }
            listPFY.size();
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.component.adexpress.gb.ax.pFY pfy : listPFY) {
            treeMap.put(pfy.Czi(), pfy);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (listPFY.size() - (iGb * 0.75f));
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                ((Long) entry.getKey()).getClass();
                com.bytedance.sdk.component.adexpress.gb.ax.pFY pfy2 = (com.bytedance.sdk.component.adexpress.gb.ax.pFY) entry.getValue();
                if (pfy2 != null) {
                    hashSet.add(pfy2.pFY());
                }
            }
        }
        gb(hashSet);
        this.pFY.set(false);
    }

    public com.bytedance.sdk.component.adexpress.gb.ax.pFY gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return cHk.gb().gb(str);
    }

    public void gb(com.bytedance.sdk.component.adexpress.gb.ax.gq gqVar, String str) {
        String strOfk;
        if (gqVar == null) {
            return;
        }
        final String str2 = gqVar.gb;
        final String str3 = gqVar.ax;
        final String str4 = gqVar.pFY;
        final String str5 = gqVar.gq;
        final String str6 = gqVar.jK;
        if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax() != null) {
            strOfk = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().Ofk();
        } else {
            strOfk = "";
        }
        final String str7 = TextUtils.isEmpty(str) ? strOfk : str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.gq.gq.gb(new com.bytedance.sdk.component.Ofk.Ofk("saveTemplate") { // from class: com.bytedance.sdk.component.adexpress.gb.pFY.Czi.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                Czi.this.gb(str2, str3, str4, str5, str6, str7);
            }
        }, 10);
    }

    private void pFY(String str, String str2, String str3, String str4, String str5, String str6) {
        cHk.gb().gb(new com.bytedance.sdk.component.adexpress.gb.ax.pFY().gb(str).pFY(str2).ax(str3).gq(str4).jK(str5).cHk(str6).gb(Long.valueOf(System.currentTimeMillis())), false);
        pFY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void gb(String str, String str2, String str3, String str4, String str5, String str6) throws Throwable {
        String str7;
        try {
            try {
                if (gb(str) != null) {
                    if (!TextUtils.isEmpty(str4)) {
                        if (!TextUtils.isEmpty(str3)) {
                            str7 = str5;
                            pFY(str6, str, str3, str2, str4, str7);
                        }
                    }
                    return;
                }
                str7 = str5;
                if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                    gb(str2, str6, str);
                } else {
                    pFY(str6, str, str3, str2, str4, str7);
                }
                boolean zGb = Ofk.gb(str7);
                if (!pFY.jK() || zGb) {
                    jK.pFY().gb(true);
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    private void gb(String str, String str2, String str3) {
        JSONObject jSONObjectAx;
        if (TextUtils.isEmpty(str) || (jSONObjectAx = ax(str)) == null) {
            return;
        }
        String strOptString = jSONObjectAx.optString("md5");
        String strOptString2 = jSONObjectAx.optString("version");
        String strOptString3 = jSONObjectAx.optString("data");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.gb.ax.pFY pfyGb = new com.bytedance.sdk.component.adexpress.gb.ax.pFY().gb(str2).pFY(str3).ax(strOptString).gq(str).jK(strOptString3).cHk(strOptString2).gb(Long.valueOf(System.currentTimeMillis()));
        cHk.gb().gb(pfyGb, false);
        pFY();
        if (Ofk.gb(strOptString2)) {
            pfyGb.cHk(strOptString2);
            jK.pFY().gb(true);
        }
    }

    public void gb(Set<String> set) {
        try {
            cHk.gb().gb(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
