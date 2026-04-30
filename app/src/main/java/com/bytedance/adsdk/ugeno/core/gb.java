package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb {
    private List<C0197gb> ax;
    private String cHk;
    private String gb;
    private long gq;
    private long jK;
    private float pFY;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.gb$gb, reason: collision with other inner class name */
    public static class C0197gb {
        private float Czi;
        private String LQ;
        private float[] Ofk;
        private String ax;
        private float cHk;
        private long gb;
        private long gq;
        private String id;
        private String jK;
        private float pFY;

        public String ax() {
            return this.ax;
        }

        public long gb() {
            return this.gb;
        }

        public long gq() {
            return this.gq;
        }

        public float pFY() {
            return this.pFY;
        }

        public float Czi() {
            return this.Czi;
        }

        public String LQ() {
            return this.LQ;
        }

        public float[] Ofk() {
            return this.Ofk;
        }

        public void ax(float f) {
            this.Czi = f;
        }

        public float cHk() {
            return this.cHk;
        }

        public void gb(long j) {
            this.gb = j;
        }

        public void gq(String str) {
            this.id = str;
        }

        public String id() {
            return this.id;
        }

        public String jK() {
            return this.jK;
        }

        public void pFY(long j) {
            this.gq = j;
        }

        public void ax(String str) {
            this.LQ = str;
        }

        public void gb(float f) {
            this.pFY = f;
        }

        public void pFY(String str) {
            this.jK = str;
        }

        public void gb(String str) {
            this.ax = str;
        }

        public void pFY(float f) {
            this.cHk = f;
        }

        public void gb(float[] fArr) {
            this.Ofk = fArr;
        }

        public static C0197gb gb(JSONObject jSONObject, com.bytedance.adsdk.ugeno.pFY.ax axVar) {
            if (jSONObject == null) {
                return null;
            }
            C0197gb c0197gb = new C0197gb();
            c0197gb.gb(jSONObject.optLong("duration"));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                c0197gb.gb(-1.0f);
            } else {
                try {
                    c0197gb.gb(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    c0197gb.gb(0.0f);
                }
            }
            c0197gb.gb(jSONObject.optString("loopMode"));
            c0197gb.pFY(jSONObject.optString("type"));
            if (TextUtils.equals(c0197gb.jK(), "ripple")) {
                c0197gb.ax(jSONObject.optString("rippleColor"));
            }
            View viewIs = axVar.Is();
            Context context = viewIs != null ? viewIs.getContext() : null;
            if (TextUtils.equals(c0197gb.jK(), "backgroundColor")) {
                String strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObject.optString("valueTo"), axVar.Rct());
                int iGb = com.bytedance.adsdk.ugeno.Czi.gb.gb(jSONObject.optString("valueFrom"));
                int iGb2 = com.bytedance.adsdk.ugeno.Czi.gb.gb(strGb);
                c0197gb.pFY(iGb);
                c0197gb.ax(iGb2);
            } else if ((TextUtils.equals(c0197gb.jK(), "translateX") || TextUtils.equals(c0197gb.jK(), "translateY")) && context != null) {
                try {
                    float fGb = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(context, (float) jSONObject.optDouble("valueFrom"));
                    float fGb2 = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(context, (float) jSONObject.optDouble("valueTo"));
                    c0197gb.pFY(fGb);
                    c0197gb.ax(fGb2);
                } catch (Exception unused2) {
                }
            } else {
                c0197gb.pFY((float) jSONObject.optDouble("valueFrom"));
                c0197gb.ax((float) jSONObject.optDouble("valueTo"));
            }
            c0197gb.gq(jSONObject.optString("interpolator"));
            c0197gb.pFY(com.bytedance.adsdk.ugeno.Czi.ax.gb(com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObject.optString("startDelay"), axVar.Rct()), 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(c0197gb.jK(), "translateX") || TextUtils.equals(c0197gb.jK(), "translateY")) && context != null) {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(context, (float) gb.gb(jSONArrayOptJSONArray.optString(i), axVar.Rct()));
                        i++;
                    }
                } else {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = (float) gb.gb(jSONArrayOptJSONArray.optString(i), axVar.Rct());
                        i++;
                    }
                }
                c0197gb.gb(fArr);
            }
            return c0197gb;
        }
    }

    public String gb() {
        return this.gb;
    }

    public float pFY() {
        return this.pFY;
    }

    public List<C0197gb> ax() {
        return this.ax;
    }

    public String cHk() {
        return this.cHk;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public long gq() {
        return this.gq;
    }

    public long jK() {
        return this.jK;
    }

    public void pFY(long j) {
        this.jK = j;
    }

    public void gb(float f) {
        this.pFY = f;
    }

    public void pFY(String str) {
        this.cHk = str;
    }

    public void gb(List<C0197gb> list) {
        this.ax = list;
    }

    public void gb(long j) {
        this.gq = j;
    }

    public static gb gb(String str, com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return gb(new JSONObject(str), axVar);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static gb gb(JSONObject jSONObject, com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        return gb(jSONObject, null, axVar);
    }

    public static gb gb(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        if (jSONObject == null) {
            return null;
        }
        gb gbVar = new gb();
        gbVar.gb(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            gbVar.gb(-1.0f);
        } else {
            try {
                gbVar.gb(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                gbVar.gb(0.0f);
            }
        }
        gbVar.gb(jSONObject.optLong("duration", 0L));
        gbVar.pFY(com.bytedance.adsdk.ugeno.Czi.ax.gb(com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObject.optString("startDelay"), axVar.Rct()), 0L));
        gbVar.pFY(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.Czi.pFY.gb(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(C0197gb.gb(jSONObjectOptJSONObject, axVar));
            }
            gbVar.gb(arrayList);
        }
        return gbVar;
    }

    public static double gb(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.Czi.ax.gb(com.bytedance.adsdk.ugeno.ax.pFY.gb((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
