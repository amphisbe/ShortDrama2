package com.bytedance.adsdk.ugeno.gq;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.gq.cHk;
import com.bytedance.adsdk.ugeno.gq.gq.ax;
import com.bytedance.adsdk.ugeno.gq.pFY.gb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class id implements Is {
    private com.bytedance.adsdk.ugeno.pFY.ax ax;
    private boolean cHk;
    private gb gb;
    private com.bytedance.adsdk.ugeno.core.jK gq;
    private boolean jK;
    private Map<String, List<com.bytedance.adsdk.ugeno.gq.gq.ax>> pFY;

    public void gb(com.bytedance.adsdk.ugeno.core.jK jKVar) {
        this.gq = jKVar;
    }

    public void pFY() {
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listGb = gb("twist");
        if (listGb == null || listGb.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar : listGb) {
            if (axVar != null) {
                axVar.gb(this);
                axVar.gb(new Object[0]);
            }
        }
    }

    public static class gb {
        public Map<String, List<com.bytedance.adsdk.ugeno.gq.gq.ax>> gb;
        public Map<String, com.bytedance.adsdk.ugeno.gq.gq.ax> pFY;

        public gb(Map<String, List<com.bytedance.adsdk.ugeno.gq.gq.ax>> map, Map<String, com.bytedance.adsdk.ugeno.gq.gq.ax> map2) {
            this.gb = map;
            this.pFY = map2;
        }
    }

    public void ax() {
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> value;
        gb gbVar = this.gb;
        if (gbVar == null) {
            return;
        }
        for (Map.Entry<String, List<com.bytedance.adsdk.ugeno.gq.gq.ax>> entry : gbVar.gb.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar : value) {
                    if (axVar instanceof com.bytedance.adsdk.ugeno.gq.gq.gq) {
                        axVar.gb(this);
                        axVar.gb(new Object[0]);
                    }
                }
            }
        }
    }

    public void gb() {
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listGb = gb("shake");
        if (listGb == null || listGb.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar : listGb) {
            if (axVar != null) {
                axVar.gb(this);
                axVar.gb(new Object[0]);
            }
        }
    }

    public void gq() {
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listGb = gb("animateState");
        if (listGb == null || listGb.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar : listGb) {
            if (axVar != null) {
                axVar.gb(this);
                axVar.gb(new Object[0]);
            }
        }
    }

    public void jK() {
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listGb = gb("timer");
        if (listGb == null || listGb.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar : listGb) {
            if (axVar != null) {
                axVar.gb(this);
                axVar.gb(new Object[0]);
            }
        }
    }

    public id(com.bytedance.adsdk.ugeno.pFY.ax axVar, gb gbVar) {
        this.ax = axVar;
        this.gb = gbVar;
        if (gbVar != null) {
            this.pFY = gbVar.gb;
        }
    }

    public com.bytedance.adsdk.ugeno.gq.gq.ax pFY(String str) {
        Map<String, com.bytedance.adsdk.ugeno.gq.gq.ax> map;
        if (this.gb == null || TextUtils.isEmpty(str) || (map = this.gb.pFY) == null) {
            return null;
        }
        return map.get(str);
    }

    public boolean gb(MotionEvent motionEvent) {
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listGb = gb("touchStart");
        if (listGb != null && !listGb.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar : listGb) {
                if (axVar instanceof com.bytedance.adsdk.ugeno.gq.gq.Rct) {
                    axVar.gb(this);
                    axVar.gb(motionEvent);
                }
            }
        }
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listGb2 = gb("touchEnd");
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listGb3 = gb("tap");
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listGb4 = gb("slide");
        if (listGb != null && !listGb.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar2 : listGb2) {
                if (axVar2 instanceof com.bytedance.adsdk.ugeno.gq.gq.Is) {
                    axVar2.gb(this);
                    this.cHk = axVar2.gb(motionEvent);
                }
            }
        }
        if ((listGb3 != null && !listGb3.isEmpty()) || (listGb4 != null && !listGb4.isEmpty())) {
            if (this.cHk && motionEvent.getAction() == 1) {
                return true;
            }
            if (listGb3 != null && !listGb3.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar3 : listGb3) {
                    if (axVar3 instanceof com.bytedance.adsdk.ugeno.gq.gq.id) {
                        axVar3.gb(this);
                        this.jK = axVar3.gb(motionEvent);
                    }
                }
            }
            if (this.jK) {
                return true;
            }
            if (listGb4 != null && !listGb4.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar4 : listGb4) {
                    if (axVar4 instanceof com.bytedance.adsdk.ugeno.gq.gq.jK) {
                        axVar4.gb(this);
                        return axVar4.gb(motionEvent);
                    }
                }
            }
            return this.jK;
        }
        return this.cHk;
    }

    private void gb(String str, List<cHk.gb> list) {
        com.bytedance.adsdk.ugeno.gq.pFY.gb gbVarGb;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (cHk.gb gbVar : list) {
            if (gbVar != null && (gbVarGb = gb.C0200gb.gb(this.ax, str, gbVar)) != null) {
                gbVarGb.gb();
                gbVarGb.pFY();
            }
        }
    }

    public List<com.bytedance.adsdk.ugeno.gq.gq.ax> gb(String str) {
        Map<String, List<com.bytedance.adsdk.ugeno.gq.gq.ax>> map = this.pFY;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.pFY.get(str);
    }

    public void gb(String str, Object... objArr) {
        com.bytedance.adsdk.ugeno.gq.gq.ax axVarPFY = pFY(str);
        if (axVarPFY != null) {
            axVarPFY.gb(this);
            axVarPFY.gb(objArr);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gq.Is
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, List<cHk.gb> list) {
        com.bytedance.adsdk.ugeno.core.jK jKVar = this.gq;
        if (jKVar != null) {
            jKVar.gb(axVar, str, list);
        }
        gb(str, list);
    }

    public static id gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str) {
        com.bytedance.adsdk.ugeno.gq.gq.ax axVarGb;
        if (axVar != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                gb gbVar = new gb(new HashMap(), new HashMap());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (axVarGb = ax.gb.gb(axVar.Is().getContext(), axVar, jSONObjectOptJSONObject, axVar.Rct())) != null) {
                        if (gbVar.gb.containsKey(axVarGb.gq())) {
                            List<com.bytedance.adsdk.ugeno.gq.gq.ax> list = gbVar.gb.get(axVarGb.gq());
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(axVarGb);
                                gbVar.gb.put(axVarGb.gq(), arrayList);
                            } else {
                                list.add(axVarGb);
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(axVarGb);
                            gbVar.gb.put(axVarGb.gq(), arrayList2);
                        }
                        gbVar.pFY.put(axVarGb.jK(), axVarGb);
                    }
                }
                return new id(axVar, gbVar);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
