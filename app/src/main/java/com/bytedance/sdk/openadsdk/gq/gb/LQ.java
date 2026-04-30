package com.bytedance.sdk.openadsdk.gq.gb;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.kf.ax.ax;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.lw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LQ implements com.bytedance.sdk.component.cHk.gb.pFY.ax {
    public ED<com.bytedance.sdk.openadsdk.gq.gb> gb;
    private final ax pFY = ax.gb();

    private boolean ax(List<com.bytedance.sdk.openadsdk.gq.gb> list) {
        JSONObject jSONObjectAx;
        if (list == null || list.size() == 0 || (jSONObjectAx = list.get(0).ax()) == null) {
            return true;
        }
        return TextUtils.isEmpty(jSONObjectAx.optString("app_log_url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.cHk.gb.gq.gb>> gq(List<com.bytedance.sdk.component.cHk.gb.gq.gb> list) {
        HashMap<String, List<com.bytedance.sdk.component.cHk.gb.gq.gb>> map = new HashMap<>();
        new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.sdk.component.cHk.gb.gq.gb gbVar = list.get(i);
            JSONObject jSONObjectCzi = gbVar.Czi();
            if (jSONObjectCzi != null) {
                String strOptString = jSONObjectCzi.optString("app_log_url");
                List<com.bytedance.sdk.component.cHk.gb.gq.gb> arrayList = map.get(strOptString);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(strOptString, arrayList);
                }
                arrayList.add(gbVar);
            }
        }
        return map;
    }

    public com.bytedance.sdk.openadsdk.gq.jK pFY(List<ax.gb> list) {
        if (this.gb == null) {
            this.gb = ZMn.ax();
        }
        if (list != null && list.size() != 0 && com.bytedance.sdk.openadsdk.core.settings.id.gb()) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<ax.gb> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().pFY);
                }
                jSONObject.put("stats_list", jSONArray);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis / 1000;
                jSONObject.put("ts", j);
                jSONObject.put("ts_ms", jCurrentTimeMillis);
                String strGq = com.bytedance.sdk.openadsdk.core.id.pFY().gq();
                if (strGq == null) {
                    strGq = "";
                }
                StringBuilder sb = new StringBuilder(lw.gb());
                sb.append("-");
                sb.append(jCurrentTimeMillis);
                jSONObject.put("req_sign", com.bytedance.sdk.component.utils.jK.gb(strGq + j + BuildConfig.VERSION_NAME));
                jSONObject.put("req_uniq", com.bytedance.sdk.component.utils.jK.gb(sb.toString()));
                return this.gb.pFY(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.pFY.ax
    public void gb(final List<com.bytedance.sdk.component.cHk.gb.gq.gb> list, @Nullable final com.bytedance.sdk.component.cHk.gb.pFY.pFY pfy) {
        com.bytedance.sdk.component.cHk.gb.gq.gb gbVar;
        if (list == null || list.isEmpty() || !ZMn.gq().Irz() || (gbVar = list.get(0)) == null) {
            return;
        }
        byte bGq = gbVar.gq();
        final ArrayList arrayList = new ArrayList();
        if (bGq == 0) {
            com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.1
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar2.pFY("applog");
                    return gbVar2;
                }
            });
            UF.gb(new com.bytedance.sdk.component.Ofk.ax.pFY(7, "upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it;
                    try {
                        it = LQ.this.gq(list).entrySet().iterator();
                    } catch (Throwable th) {
                        CJb.ax("OverSeaEventUploadImp", th.getMessage());
                        it = null;
                    }
                    Iterator it2 = it;
                    if (it2 == null) {
                        com.bytedance.sdk.component.cHk.gb.pFY.pFY pfy2 = pfy;
                        if (pfy2 != null) {
                            pfy2.gb(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it2.hasNext()) {
                        try {
                            gb.gb(gb.gq);
                            List<com.bytedance.sdk.component.cHk.gb.gq.gb> list2 = (List) ((Map.Entry) it2.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (com.bytedance.sdk.component.cHk.gb.gq.gb gbVar2 : list2) {
                                arrayList2.add(new com.bytedance.sdk.openadsdk.gq.gb(gbVar2.ax(), gbVar2.Czi()));
                            }
                            com.bytedance.sdk.openadsdk.gq.jK jKVarGb = LQ.this.gb(arrayList2);
                            if (pfy != null && jKVarGb != null) {
                                boolean z = LQ.this.gb(arrayList2, jKVarGb) ? true : jKVarGb.gq;
                                arrayList.add(new com.bytedance.sdk.component.cHk.gb.pFY.ax.gb(new com.bytedance.sdk.component.cHk.gb.pFY.ax.pFY(jKVarGb.gb, jKVarGb.pFY, jKVarGb.ax, z, ""), list2));
                                if (jKVarGb.pFY == 200) {
                                    gb.gb(gb.gq, true);
                                    com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.2.1
                                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                            gbVar3.pFY("applog");
                                            return gbVar3;
                                        }
                                    });
                                } else if (z) {
                                    gb.gb(gb.gq, false);
                                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.2.2
                                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                            gbVar3.pFY("applog");
                                            return gbVar3;
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.2.3
                                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                            gbVar3.pFY("applog");
                                            return gbVar3;
                                        }
                                    });
                                }
                            }
                            if (pfy != null && jKVarGb == null) {
                                com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.2.4
                                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                        gbVar3.pFY("applog");
                                        return gbVar3;
                                    }
                                });
                            }
                        } catch (Throwable th2) {
                            CJb.ax("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                    com.bytedance.sdk.component.cHk.gb.pFY.pFY pfy3 = pfy;
                    if (pfy3 != null) {
                        pfy3.gb(arrayList);
                    }
                }
            });
            return;
        }
        if (bGq == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (com.bytedance.sdk.component.cHk.gb.gq.gb gbVar2 : list) {
                arrayList2.add(new ax.gb(gbVar2.ax(), gbVar2.Czi()));
            }
            gb.gb(gb.jK);
            if (arrayList2.size() > 0) {
                com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.3
                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                        gbVar3.pFY("stats");
                        return gbVar3;
                    }
                });
                UF.gb(new com.bytedance.sdk.component.Ofk.ax.pFY(6, "upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.4
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.gq.jK jKVarPFY = LQ.this.pFY(arrayList2);
                        if (pfy != null && jKVarPFY != null) {
                            arrayList.add(new com.bytedance.sdk.component.cHk.gb.pFY.ax.gb(new com.bytedance.sdk.component.cHk.gb.pFY.ax.pFY(jKVarPFY.gb, jKVarPFY.pFY, jKVarPFY.ax, jKVarPFY.gq, ""), list));
                            pfy.gb(arrayList);
                            if (jKVarPFY.pFY == 200) {
                                gb.gb(gb.jK, true);
                                com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.4.1
                                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                        gbVar3.pFY("stats");
                                        return gbVar3;
                                    }
                                });
                            } else if (jKVarPFY.gq) {
                                gb.gb(gb.jK, false);
                                com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.4.2
                                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                        gbVar3.pFY("stats");
                                        return gbVar3;
                                    }
                                });
                            } else {
                                com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.4.3
                                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                        gbVar3.pFY("stats");
                                        return gbVar3;
                                    }
                                });
                            }
                        }
                        if (pfy == null || jKVarPFY != null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.gq.gb.LQ.4.4
                            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                gbVar3.pFY("stats");
                                return gbVar3;
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(List<com.bytedance.sdk.openadsdk.gq.gb> list, com.bytedance.sdk.openadsdk.gq.jK jKVar) {
        int i;
        return !ax(list) && (i = jKVar.pFY) >= 400 && i < 500;
    }

    public com.bytedance.sdk.openadsdk.gq.jK gb(List<com.bytedance.sdk.openadsdk.gq.gb> list) {
        if (this.gb == null) {
            this.gb = ZMn.ax();
        }
        if (this.gb == null) {
            return null;
        }
        int iTR = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().tR();
        if (3 == iTR) {
            return this.gb.gb(this.pFY.gb(this.pFY.gb(list, false), System.currentTimeMillis(), this.pFY.pFY(), true), this.pFY.gb(list), true);
        }
        if (2 == iTR) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObjectPFY = this.pFY.pFY();
            this.gb.gb(this.pFY.gb(this.pFY.gb(list, true), jCurrentTimeMillis, jSONObjectPFY, true), this.pFY.gb(list), true);
            return this.gb.gb(this.pFY.gb(this.pFY.pFY(list), jCurrentTimeMillis, jSONObjectPFY, false), this.pFY.gb(list), false);
        }
        return this.gb.gb(this.pFY.gb(list, System.currentTimeMillis(), this.pFY.pFY(), false), this.pFY.gb(list), false);
    }
}
