package com.bytedance.sdk.openadsdk.core.Is.gb;

import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.google.android.gms.common.internal.ImagesContract;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY {
    private static volatile pFY gb;

    public interface gb {
        void gb(int i, String str, String str2);

        void gb(JSONObject jSONObject, String str);
    }

    private void pFY(String str, String str2, String str3, String str4, String str5) {
        com.bytedance.sdk.openadsdk.core.Is.gb.gb gbVar = new com.bytedance.sdk.openadsdk.core.Is.gb.gb();
        gbVar.ax(str).jK(str3).gq(str4).pFY(str2).gb(str5).gb(Long.valueOf(System.currentTimeMillis()));
        ax.gb().gb(gbVar);
        pFY();
    }

    public static pFY gb() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Is.Ofk.gb gbVar, String str) {
        if (gbVar == null || TextUtils.isEmpty(gbVar.gb())) {
            return;
        }
        final String str2 = str + "_" + gbVar.gb();
        final String strAx = gbVar.ax();
        final String strPFY = gbVar.pFY();
        final String strGq = gbVar.gq();
        String strJK = gbVar.jK();
        if (TextUtils.isEmpty(strJK)) {
            if (str.equals("ad")) {
                strJK = id.pFY().gq();
            } else if (str.equals("adv3")) {
                strJK = id.pFY().gq() + "_v3";
            }
        }
        final String str3 = strJK;
        UF.gb(new Ofk("saveUGenTemplate") { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.pFY.1
            @Override // java.lang.Runnable
            public void run() {
                pFY.this.gb(str2, strAx, strPFY, strGq, str3);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY() {
        int iGq = ZMn.gq().gq();
        if (iGq <= 0) {
            iGq = 100;
        }
        List<com.bytedance.sdk.openadsdk.core.Is.gb.gb> listPFY = ax.gb().pFY();
        if (listPFY == null || listPFY.isEmpty() || iGq >= listPFY.size()) {
            if (listPFY == null) {
                return;
            }
            listPFY.size();
            return;
        }
        int size = (int) (listPFY.size() - (iGq * 0.75f));
        if (size <= 0) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.openadsdk.core.Is.gb.gb gbVar : listPFY) {
            treeMap.put(gbVar.gq(), gbVar);
        }
        HashSet hashSet = new HashSet();
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                com.bytedance.sdk.openadsdk.core.Is.gb.gb gbVar2 = (com.bytedance.sdk.openadsdk.core.Is.gb.gb) entry.getValue();
                if (gbVar2 != null) {
                    hashSet.add(gbVar2.gb());
                }
            }
        }
        gb(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, String str2, String str3, String str4, String str5) {
        if (gb(str, str3) != null) {
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                return;
            }
            pFY(str2, str3, str5, str4, str);
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            gb(str2, str, str3, str5, (gb) null);
        } else {
            pFY(str2, str3, str5, str4, str);
        }
    }

    public void gb(String str, String str2, String str3, String str4, String str5, final gb gbVar) {
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (gbVar != null) {
                gbVar.gb(1, "id  or md5 is empty", "net");
                return;
            }
            return;
        }
        String str6 = str + "_" + str3;
        com.bytedance.sdk.openadsdk.core.Is.gb.gb gbVarGb = gb(str6, str4);
        if (gbVarGb != null && !TextUtils.isEmpty(gbVarGb.jK())) {
            gb(gbVarGb);
            if (gbVar != null) {
                try {
                    gbVar.gb(PangleNetworkBridge.jsonObjectInit(gbVarGb.jK()), ImagesContract.LOCAL);
                    return;
                } catch (JSONException unused) {
                    gbVar.gb(2, "parse json exception data is " + gbVarGb.jK(), ImagesContract.LOCAL);
                    return;
                }
            }
            return;
        }
        gb(str2, str6, str4, str5, new gb() { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.pFY.2
            @Override // com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb
            public void gb(JSONObject jSONObject, String str7) {
                gb gbVar2 = gbVar;
                if (gbVar2 != null) {
                    gbVar2.gb(jSONObject, str7);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb
            public void gb(int i, String str7, String str8) {
                gb gbVar2 = gbVar;
                if (gbVar2 != null) {
                    gbVar2.gb(i, str7, str8);
                }
            }
        });
    }

    private void gb(final String str, final String str2, final String str3, final String str4, final gb gbVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            if (gbVar != null) {
                gbVar.gb(1, "template url or id  or md5 is empty", "net");
            }
        } else {
            com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
            pfyAx.pFY(str);
            pfyAx.gb(7);
            pfyAx.gb("load_ug_t");
            pfyAx.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.pFY.3
                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                    if (pfy == null) {
                        return;
                    }
                    if (!pfy.cHk()) {
                        gb gbVar2 = gbVar;
                        if (gbVar2 != null) {
                            gbVar2.gb(3, "net code error code is " + pfy.gb() + " message is " + pfy.pFY(), "net");
                            return;
                        }
                        return;
                    }
                    String strGq = pfy.gq();
                    if (TextUtils.isEmpty(strGq)) {
                        gb gbVar3 = gbVar;
                        if (gbVar3 != null) {
                            gbVar3.gb(3, "net data is null", "net");
                            return;
                        }
                        return;
                    }
                    ax.gb().gb(new com.bytedance.sdk.openadsdk.core.Is.gb.gb().gb(str2).pFY(str3).ax(str).jK(str4).gq(strGq).gb(Long.valueOf(System.currentTimeMillis())));
                    pFY.this.pFY();
                    if (gbVar != null) {
                        try {
                            gbVar.gb(PangleNetworkBridge.jsonObjectInit(strGq), "net");
                        } catch (JSONException unused) {
                            gbVar.gb(2, "parse json exception data is".concat(String.valueOf(strGq)), "net");
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                    gb gbVar2 = gbVar;
                    if (gbVar2 != null) {
                        gbVar2.gb(3, "net error " + iOException.getMessage(), "net");
                    }
                }
            });
        }
    }

    public Set<com.bytedance.sdk.openadsdk.core.Is.gb.gb> gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return ax.gb().gb(str);
    }

    public String gb(String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.core.Is.gb.gb gbVarGb = gb(str + "_" + str2, str3);
        if (gbVarGb == null) {
            return null;
        }
        gb(gbVarGb);
        return gbVarGb.jK();
    }

    private com.bytedance.sdk.openadsdk.core.Is.gb.gb gb(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return ax.gb().gb(str, str2);
    }

    private void gb(final com.bytedance.sdk.openadsdk.core.Is.gb.gb gbVar) {
        gbVar.gb(Long.valueOf(System.currentTimeMillis()));
        UF.gb(new Ofk("updateTmplTime") { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.pFY.4
            @Override // java.lang.Runnable
            public void run() {
                ax.gb().gb(gbVar);
            }
        }, 10);
    }

    public void gb(Set<String> set) {
        try {
            ax.gb().gb(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
