package com.bytedance.sdk.openadsdk.mediation.gq.Is;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.rpe;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Czi;
import com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK;
import com.smartdigimkt.f3.b;
import com.smartdigimkt.y4.g;
import com.thinkup.core.common.n.mo;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    private static final int[] gb = {1, 5, 3, 9, 2, 7, 8, 2, 10};
    private static volatile pFY gq;
    private final Map<String, double[]> pFY = new ConcurrentHashMap();
    private final Map<String, double[]> ax = new ConcurrentHashMap();
    private final Map<String, String> jK = new HashMap();

    public static pFY gb() {
        if (gq == null) {
            synchronized (pFY.class) {
                try {
                    if (gq == null) {
                        gq = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gq;
    }

    public Map<String, JSONObject> pFY(int i) {
        if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP()) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = null;
        for (Map.Entry<String, double[]> entry : (i == 2 ? this.ax : this.pFY).entrySet()) {
            String key = entry.getKey();
            double[] value = entry.getValue();
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("LabelValueManager", "buildJsonRootMap-requestType:" + i + ",key：" + key + ",values[0]：" + value[0] + ",values[1]" + value[1]);
            try {
                if (!TextUtils.isEmpty(key)) {
                    Map<String, JSONObject> mapGb = gb(key, value);
                    JSONObject jSONObject3 = mapGb.get("config_req_label_value");
                    JSONObject jSONObject4 = mapGb.get("event_label_value");
                    if (jSONObject4 != null) {
                        jSONObject.putOpt(key, jSONObject4);
                    }
                    if (jSONObject3 != null) {
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        jSONObject2.putOpt(key, jSONObject3);
                    }
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("LabelValueManager", "buildJsonRootMap,，adType:" + key + ",values[0]:" + value[0] + ",values[1]:" + value[1]);
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax("LabelValueManager", "buildJsonRootMap,，eventJSONRoot.toString:" + jSONObject.toString());
        map.put("event_label_value_root", jSONObject);
        if (jSONObject2 != null) {
            map.put("config_req_label_value_root", jSONObject2);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax("LabelValueManager", "buildJsonRootMap,，configReqJSONObj.toString:" + jSONObject2.toString());
        }
        gb(i);
        return map;
    }

    private pFY() {
        pFY();
    }

    public void gb(int i, double d) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP()) {
            String strValueOf = String.valueOf(i);
            double[] dArr = this.pFY.get(strValueOf);
            if (dArr == null) {
                dArr = new double[2];
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("LabelValueManager", "updateLabelValue,before update：adType:" + strValueOf + ",values[0]:" + dArr[0] + ",values[1]:" + dArr[1]);
            dArr[0] = dArr[0] + 1.0d;
            dArr[1] = dArr[1] + d;
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("LabelValueManager", "updateLabelValue, update：adType:" + strValueOf + ",values[0]:" + dArr[0] + ",values[1]:" + dArr[1]);
            this.pFY.put(strValueOf, dArr);
        }
    }

    public void gb(int i) {
        if (i == 2) {
            this.ax.clear();
        } else {
            this.pFY.clear();
        }
    }

    private Map<String, JSONObject> gb(String str, double[] dArr) {
        HashMap map = new HashMap();
        String strGb = gb(dArr);
        JSONObject jSONObject = null;
        try {
            if (!strGb.equals("-1")) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("input", gb(strGb));
                    jSONObject2.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
                } catch (JSONException unused) {
                }
                jSONObject = jSONObject2;
            }
        } catch (JSONException unused2) {
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.putOpt("ecpm", strGb);
            jSONObject4.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject3.putOpt("ecpm_info", jSONObject4);
        } catch (JSONException unused3) {
        }
        map.put("config_req_label_value", jSONObject);
        map.put("event_label_value", jSONObject3);
        return map;
    }

    private void pFY(JSONObject jSONObject) {
        Map<String, Czi> mapTd = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().td();
        if (mapTd.size() > 0 && jSONObject == null) {
            jSONObject = new JSONObject();
        }
        for (Map.Entry<String, Czi> entry : mapTd.entrySet()) {
            String key = entry.getKey();
            Czi value = entry.getValue();
            if (value != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(String.valueOf(key));
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                        jSONObject.put(String.valueOf(key), jSONObjectOptJSONObject);
                        jSONObjectOptJSONObject.put("ecpm_info", new JSONObject());
                    }
                    jSONObjectOptJSONObject.putOpt("label_info", gb(value));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public void gb(JSONObject jSONObject, JSONObject jSONObject2) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP() && jSONObject2 != null) {
            try {
                jSONObject.putOpt("label_inputs", jSONObject2);
            } catch (JSONException unused) {
            }
        }
    }

    public void gb(JSONObject jSONObject) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Czi> entry : com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().td().entrySet()) {
                String key = entry.getKey();
                Czi value = entry.getValue();
                if (value != null) {
                    try {
                        jSONObject2.putOpt(key, gb(value));
                    } catch (JSONException unused) {
                    }
                }
            }
            if (jSONObject != null) {
                jSONObject2.length();
            }
            try {
                jSONObject.putOpt("last_label_outputs", jSONObject2);
            } catch (JSONException unused2) {
            }
        }
    }

    public void pFY(JSONObject jSONObject, JSONObject jSONObject2) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP() && jSONObject2 != null) {
            pFY(jSONObject);
            if (jSONObject != null) {
                try {
                    jSONObject2.put("label", jSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    private void pFY() {
        this.jK.put("0", "a");
        this.jK.put("1", "b");
        this.jK.put("2", "c");
        this.jK.put("3", "d");
        this.jK.put("4", "e");
        this.jK.put("5", "f");
        this.jK.put("6", g.p);
        this.jK.put("7", "h");
        this.jK.put("8", "i");
        this.jK.put(b.j, "j");
        this.jK.put(mo.ono, "k");
    }

    public void gb(JSONObject jSONObject, Map<String, Object> map) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP() && map != null) {
            pFY(jSONObject);
            if (jSONObject != null) {
                map.put("label", jSONObject);
            }
        }
    }

    private JSONObject gb(Czi czi) {
        if (czi != null) {
            try {
                new JSONObject();
                throw null;
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private String gb(double[] dArr) {
        double d = dArr[0];
        if (d != 0.0d) {
            return new BigDecimal(dArr[1] / d).setScale(2, RoundingMode.HALF_UP).toString();
        }
        return "-1.0";
    }

    public void pFY(int i, double d) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP()) {
            String strValueOf = String.valueOf(i);
            double[] dArr = this.ax.get(strValueOf);
            if (dArr == null) {
                dArr = new double[2];
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("LabelValueManager", "recordPreloadLabelValue,update the previous value：adType:" + strValueOf + ",values[0]:" + dArr[0] + ",values[1]:" + dArr[1]);
            dArr[0] = dArr[0] + 1.0d;
            dArr[1] = dArr[1] + d;
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("LabelValueManager", "recordPreloadLabelValue,update：adType:" + strValueOf + ",values[0]:" + dArr[0] + ",values[1]:" + dArr[1]);
            this.ax.put(strValueOf, dArr);
        }
    }

    private String gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append(this.jK.get(String.valueOf(c)));
        }
        return sb.toString();
    }

    public void gb(Map<String, Map<String, List<jK>>> map) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP() && map != null && map.size() > 0) {
            Iterator<Map.Entry<String, Map<String, List<jK>>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map<String, List<jK>> value = it.next().getValue();
                if (value != null) {
                    Iterator<Map.Entry<String, List<jK>>> it2 = value.entrySet().iterator();
                    while (it2.hasNext()) {
                        List<jK> value2 = it2.next().getValue();
                        if (value2 != null && value2.size() > 0 && value2.get(0) != null && value2.get(0).gb != null) {
                            rpe.gb(value2);
                            gb(value2);
                            jK jKVar = value2.get(0);
                            int iCP = jKVar.gb.cP();
                            double dIxo = jKVar.gb.ixo();
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("LabelValueManager", "uploadPreloadEm-,adType:" + iCP + ",cpm:" + dIxo);
                            pFY(iCP, dIxo);
                        }
                    }
                }
            }
            ax.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax()).gb(2);
        }
    }

    private void gb(List<jK> list) {
        if (list == null || !com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("LabelValueManager", "printTTBaseAdCache-,adType:" + list.get(i).gb.cP() + ",cpm:" + list.get(i).gb.ixo());
        }
    }
}
