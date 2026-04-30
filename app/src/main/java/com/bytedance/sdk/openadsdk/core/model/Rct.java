package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.facebook.share.internal.ShareConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Rct {
    private final JSONObject BPf;
    private final float Czi;
    private final int Db;
    private final int Is;
    private final long LQ;
    private final float Ofk;
    private final int Rct;
    private final int YM;
    private final JSONObject ZMn;
    private final int[] ax;
    private final float cHk;
    private final String fw;
    private final int[] gb;
    private final int[] gq;
    private final long id;
    private final float jK;
    private final SparseArray<ax.gb> kf;
    private final int[] pFY;
    private final int pn;

    public static class gb {
        private String BPf;
        private int CJb;
        private float Czi;
        private int[] Db;
        private JSONObject ED;
        private int[] Is;
        private int[] LQ;
        private float Ofk;
        private int[] Rct;
        private int YM;
        private SparseArray<ax.gb> ZMn;
        float ax;
        private float cHk;
        private JSONObject eo;
        private int fw;
        float gb;
        private long gq;
        private float id;
        private long jK;
        private int kf;
        int pFY;
        private int pn;

        public gb ax(int i) {
            this.pFY = i;
            return this;
        }

        public gb cHk(float f) {
            this.id = f;
            return this;
        }

        public gb gb(int i) {
            this.CJb = i;
            return this;
        }

        public gb gq(float f) {
            this.Czi = f;
            return this;
        }

        public gb jK(float f) {
            this.Ofk = f;
            return this;
        }

        public gb pFY(JSONObject jSONObject) {
            this.ED = jSONObject;
            return this;
        }

        public gb ax(float f) {
            this.cHk = f;
            return this;
        }

        public gb cHk(int i) {
            this.YM = i;
            return this;
        }

        public gb gb(JSONObject jSONObject) {
            this.eo = jSONObject;
            return this;
        }

        public gb gq(int[] iArr) {
            this.Db = iArr;
            return this;
        }

        public gb jK(int i) {
            this.kf = i;
            return this;
        }

        public gb pFY(int i) {
            this.fw = i;
            return this;
        }

        public gb ax(int[] iArr) {
            this.Rct = iArr;
            return this;
        }

        public gb gb(SparseArray<ax.gb> sparseArray) {
            this.ZMn = sparseArray;
            return this;
        }

        public gb gq(int i) {
            this.pn = i;
            return this;
        }

        public gb pFY(float f) {
            this.ax = f;
            return this;
        }

        public gb gb(float f) {
            this.gb = f;
            return this;
        }

        public gb pFY(long j) {
            this.jK = j;
            return this;
        }

        public gb gb(long j) {
            this.gq = j;
            return this;
        }

        public gb pFY(int[] iArr) {
            this.Is = iArr;
            return this;
        }

        public gb gb(int[] iArr) {
            this.LQ = iArr;
            return this;
        }

        public gb gb(String str) {
            this.BPf = str;
            return this;
        }

        public Rct gb() {
            return new Rct(this);
        }
    }

    public JSONObject gb() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.BPf;
            if (jSONObject2 != null) {
                try {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.putOpt(next, this.BPf.opt(next));
                    }
                } catch (Exception unused) {
                }
            }
            int[] iArr = this.gb;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.gb[1]));
            }
            int[] iArr2 = this.pFY;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.pFY[1]));
            }
            int[] iArr3 = this.ax;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.ax[1]));
            }
            int[] iArr4 = this.gq;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.gq[1]));
            }
            jSONObject.putOpt("down_x", Float.toString(this.jK)).putOpt("down_y", Float.toString(this.cHk)).putOpt("up_x", Float.toString(this.Czi)).putOpt("up_y", Float.toString(this.Ofk)).putOpt("down_time", Long.valueOf(this.id)).putOpt("up_time", Long.valueOf(this.LQ)).putOpt("toolType", Integer.valueOf(this.Is)).putOpt("deviceId", Integer.valueOf(this.Rct)).putOpt(ShareConstants.FEED_SOURCE_PARAM, Integer.valueOf(this.Db)).putOpt("ft", gb(this.kf, this.pn)).putOpt("click_area_type", this.fw);
            int i = this.YM;
            if (i > 0) {
                jSONObject.putOpt("areaType", Integer.valueOf(i));
            }
            JSONObject jSONObject3 = this.ZMn;
            if (jSONObject3 != null) {
                jSONObject.putOpt("rectInfo", jSONObject3);
            }
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    private Rct(gb gbVar) {
        this.gb = gbVar.Is;
        this.pFY = gbVar.Rct;
        this.gq = gbVar.Db;
        this.ax = gbVar.LQ;
        this.jK = gbVar.id;
        this.cHk = gbVar.Ofk;
        this.Czi = gbVar.Czi;
        this.Ofk = gbVar.cHk;
        this.id = gbVar.jK;
        this.LQ = gbVar.gq;
        this.Is = gbVar.pn;
        this.Rct = gbVar.kf;
        this.Db = gbVar.YM;
        this.pn = gbVar.fw;
        this.kf = gbVar.ZMn;
        this.fw = gbVar.BPf;
        this.YM = gbVar.CJb;
        this.ZMn = gbVar.eo;
        this.BPf = gbVar.ED;
    }

    public static JSONObject gb(SparseArray<ax.gb> sparseArray, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ax.gb gbVarValueAt = sparseArray.valueAt(i2);
                    if (gbVarValueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(gbVarValueAt.ax)).putOpt("mr", Double.valueOf(gbVarValueAt.pFY)).putOpt(TypedValues.CycleType.S_WAVE_PHASE, Integer.valueOf(gbVarValueAt.gb)).putOpt("ts", Long.valueOf(gbVarValueAt.gq));
                        jSONArray.put(jSONObject2);
                        jSONObject.putOpt("ftc", Integer.valueOf(i)).putOpt("info", jSONArray);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
