package com.bytedance.sdk.openadsdk.core.Rct.pFY;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.lK;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.gb;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.pFY;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax {
    private static final Map<String, pFY> gb = new ConcurrentHashMap();
    private static final AtomicBoolean pFY = new AtomicBoolean(false);
    private final String ax;
    private boolean cHk;
    private final boolean gq;
    private EnumC0264ax jK;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Rct.pFY.ax$ax, reason: collision with other inner class name */
    public enum EnumC0264ax {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    public static class gb {
        private final String gb;
        private EnumC0264ax pFY = EnumC0264ax.TRACKING_URL;
        private boolean ax = false;

        public gb gb(boolean z) {
            this.ax = z;
            return this;
        }

        public ax gb() {
            return new ax(this.gb, this.pFY, Boolean.valueOf(this.ax));
        }

        public gb(String str) {
            this.gb = str;
        }
    }

    public static class pFY {
        float ax;
        final bwT gb;
        String pFY;

        public pFY(String str, bwT bwt) {
            this(str, bwt, -1.0f);
        }

        public pFY(String str, bwT bwt, float f) {
            this.pFY = str;
            this.gb = bwt;
            this.ax = f;
        }

        public String toString() {
            return super.toString();
        }
    }

    public static List<com.bytedance.sdk.openadsdk.core.Rct.pFY.gb> ax(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new gb.C0265gb(jSONObjectOptJSONObject.optString("content"), jSONObjectOptJSONObject.optLong("trackingMilliseconds", 0L)).gb());
                }
            }
        }
        return arrayList;
    }

    public static void pFY(bwT bwt, @NonNull List<ax> list, @Nullable com.bytedance.sdk.openadsdk.core.Rct.gb.gb gbVar, @Nullable long j, @Nullable String str, String str2) {
        gb(bwt, list, gbVar, j, str, null, str2);
    }

    public void m_() {
        this.cHk = true;
    }

    static {
        lK.gb(new lK.gb() { // from class: com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.1
            @Override // com.bytedance.sdk.component.utils.lK.gb
            public void gb(Context context, Intent intent, boolean z, int i) {
                if (i == 0 || ax.gb.size() <= 0) {
                    return;
                }
                ax.pFY();
            }
        }, ZMn.gb());
    }

    public static List<String> gb(bwT bwt, @NonNull List<ax> list, @Nullable com.bytedance.sdk.openadsdk.core.Rct.gb.gb gbVar, @Nullable long j, @Nullable String str, String str2) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (ax axVar : list) {
            if (axVar != null && (!axVar.jK() || axVar.gq())) {
                arrayList.add(axVar.ax());
                axVar.m_();
            }
        }
        return arrayList.isEmpty() ? arrayList : new com.bytedance.sdk.openadsdk.core.Rct.ax.ax(arrayList, bwt).gb(gbVar).gb(j).pFY(str).gb(str2).gb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY() {
        if (pFY.compareAndSet(false, true)) {
            Map<String, pFY> map = gb;
            HashSet<Map.Entry> hashSet = new HashSet(map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry != null) {
                    gb((String) entry.getKey(), (pFY) entry.getValue(), true);
                }
            }
            pFY.set(false);
        }
    }

    public boolean gq() {
        return this.gq;
    }

    public boolean jK() {
        return this.cHk;
    }

    public ax(String str, EnumC0264ax enumC0264ax, Boolean bool) {
        this.ax = str;
        this.jK = enumC0264ax;
        this.gq = bool.booleanValue();
    }

    public String ax() {
        return this.ax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(final boolean z, final String str, final String str2, final pFY pfy, final String str3, final boolean z2) {
        bwT bwt;
        if (pfy == null || (bwt = pfy.gb) == null) {
            return;
        }
        final boolean zQU = bwt.QU();
        final String str4 = zQU ? "dsp_track_link_result" : "track_link_result";
        com.bytedance.sdk.openadsdk.gq.ax.gb(new Ofk(str4) { // from class: com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", pfy.pFY);
                    jSONObject.put("success", z);
                    jSONObject.put("url", str3);
                    if (z2) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("retry", true);
                        jSONObject.put("pag_json_data", jSONObject2.toString());
                    }
                    if (zQU) {
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.put("description", str);
                        }
                        float f = pfy.ax;
                        if (f >= 0.0f) {
                            jSONObject.put("progress", ((double) Math.round(f * 100.0f)) / 100.0d);
                        }
                    }
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.gq.ax.pFY(pfy.gb, str2, str4, jSONObject);
            }
        });
    }

    public static List<com.bytedance.sdk.openadsdk.core.Rct.pFY.pFY> pFY(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new pFY.gb(jSONObjectOptJSONObject.optString("content"), (float) jSONObjectOptJSONObject.optDouble("trackingFraction", 0.0d)).gb());
                }
            }
        }
        return arrayList;
    }

    public static boolean gb(bwT bwt, @NonNull List<ax> list, @Nullable com.bytedance.sdk.openadsdk.core.Rct.gb.gb gbVar, @Nullable long j, @Nullable String str, pFY pfy, @Nullable String str2) {
        List<String> listGb = gb(bwt, list, gbVar, j, str, str2);
        gb(listGb, pfy);
        return !listGb.isEmpty();
    }

    public static void gb(List<String> list, pFY pfy) {
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (!TextUtils.isEmpty(str)) {
                gb(str, pfy, false);
            }
        }
    }

    private static void gb(final String str, final pFY pfy, final boolean z) {
        com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
        if (pfyAx == null) {
            return;
        }
        pfyAx.gb(true);
        pfyAx.pFY(str);
        pfyAx.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.2
            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy2) {
                String str2;
                boolean z2;
                pFY pfy3 = pfy;
                if (pfy3 == null || pfy3.gb == null) {
                    return;
                }
                String str3 = null;
                if (pfy2 == null || !pfy2.cHk()) {
                    if (pfy2 != null) {
                        str3 = pfy2.gb() + ":" + pfy2.pFY();
                        if (!z && (pfy2.gb() <= 300 || pfy2.gb() >= 400)) {
                            ax.gb.put(str, pfy);
                        }
                    }
                    str2 = str3;
                    z2 = false;
                } else {
                    str2 = null;
                    z2 = true;
                }
                ax.pFY(z2, str2, iwK.ax(pfy.gb.azh()), pfy, str, z);
                if (!z2 || ax.gb.isEmpty()) {
                    return;
                }
                ax.pFY();
            }

            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                bwT bwt;
                pFY pfy2 = pfy;
                if (pfy2 != null && (bwt = pfy2.gb) != null) {
                    ax.pFY(false, iOException != null ? iOException.getMessage() : null, iwK.ax(bwt.azh()), pfy, str, z);
                }
                if (z || pfy == null) {
                    return;
                }
                ax.gb.put(str, pfy);
            }
        });
    }

    public static JSONArray gb(List<ax> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            jSONArray.put(list.get(i).ax());
        }
        return jSONArray;
    }

    public static List<ax> gb(JSONArray jSONArray) {
        return gb(jSONArray, false);
    }

    public static List<ax> gb(JSONArray jSONArray, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(new gb(strOptString).gb(z).gb());
                }
            }
        }
        return arrayList;
    }
}
