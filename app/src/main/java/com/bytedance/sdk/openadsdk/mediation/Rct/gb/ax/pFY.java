package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY extends gb {
    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        if (gbVar == null || com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().gb(this.ax)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().ax(this.ax);
            Pair<ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>, ArrayList<Is>> pairGb = com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().gb(this.ax, this.gq);
            gb((ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) pairGb.first, (ArrayList<Is>) pairGb.second);
        } else {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax, gbVar, SystemClock.elapsedRealtime() - this.ax.ZMn());
            this.jK.gb(gbVar);
        }
        cHk chk = this.pFY;
        if (chk != null) {
            chk.ax();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb
    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax gq() {
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.ax);
        ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> arrayListPFY = com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().pFY(this.ax, this.gq);
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar : arrayListPFY) {
            if (axVar.CJb()) {
                axVar.ax(true);
                return axVar;
            }
            arrayList.add(axVar);
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(arrayList, this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
        return null;
    }

    public pFY(com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is is) {
        super(chk, is);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb
    public boolean ax() {
        Iterator<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> it = com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().pFY(this.ax, this.gq).iterator();
        while (it.hasNext()) {
            if (it.next().CJb()) {
                return true;
            }
        }
        return false;
    }

    public void gb(final ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> arrayList, final ArrayList<Is> arrayList2) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar = null;
        final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = (arrayList == null || arrayList.isEmpty()) ? null : arrayList.get(0);
        if (arrayList != null && arrayList.size() > 1) {
            axVar = arrayList.get(1);
        }
        final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3 = axVar;
        if (axVar2 != null) {
            if (axVar2.ax() && !axVar2.gb()) {
                this.gb.gb(axVar2, new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.pFY.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().gb(axVar2);
                        pFY.this.gq.pFY(axVar2);
                        arrayList.remove(axVar2);
                        pFY.this.gb(arrayList, arrayList2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void pFY(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar4) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().pFY(axVar2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar4) {
                        pFY.this.gb(axVar2, axVar3, arrayList2, arrayList);
                    }
                });
                return;
            } else {
                gb(axVar2, axVar3, arrayList2, arrayList);
                return;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005));
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax, gbVar, SystemClock.elapsedRealtime() - this.ax.ZMn());
        this.jK.gb(gbVar);
    }

    public void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2, List<Is> list, final ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> arrayList) {
        axVar.cHk(true);
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVar, axVar2, list, this.ax, new com.bytedance.sdk.openadsdk.mediation.Rct.Czi.ax() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.pFY.2
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.ax
            public JSONObject gb() {
                if (!pFY.this.ax.BPf().we()) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                try {
                    ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> arrayList2 = arrayList;
                    if (arrayList2 != null) {
                        for (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3 : arrayList2) {
                            JSONObject jSONObject2 = new JSONObject();
                            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gb gbVarPFY = axVar3.pFY();
                            if (gbVarPFY != null) {
                                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyJK = axVar3.jK();
                                jSONObject2.put("adn_name", pfyJK.gb());
                                jSONObject2.put("ad_placement", pfyJK.pFY());
                                jSONObject2.put("source_link_id", gbVarPFY.gq());
                                jSONObject2.put("price", gbVarPFY.Rct());
                            }
                            jSONArray.put(jSONObject2);
                        }
                    }
                    jSONObject.put("bidders", jSONArray.toString());
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax, axVar, SystemClock.elapsedRealtime() - this.ax.ZMn(), new com.bytedance.sdk.openadsdk.mediation.Rct.Czi.ax() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.pFY.3
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.ax
            public JSONObject gb() {
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3;
                JSONObject jSONObject = new JSONObject();
                try {
                    axVar3 = axVar;
                } catch (JSONException unused) {
                }
                if (axVar3 == null) {
                    jSONObject.put("mediation_fill_type", 0);
                    return jSONObject;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gb gbVarPFY = axVar3.pFY();
                if (gbVarPFY == null || !pFY.this.ax.cHk().equals(gbVarPFY.gq())) {
                    jSONObject.put("mediation_fill_type", 1);
                    return jSONObject;
                }
                jSONObject.put("mediation_fill_type", 0);
                return jSONObject;
            }
        });
        this.jK.gb();
    }
}
