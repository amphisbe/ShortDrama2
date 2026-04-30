package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class YM implements com.bytedance.sdk.component.adexpress.ax {
    public int BPf;
    public final int Czi;
    public JSONObject Db;
    public final String Is;
    public final int LQ;
    public final int Ofk;
    public int Rct;
    public int YM;
    public JSONObject ZMn;
    public final float ax;
    public final long cHk;
    public boolean fw;
    public final float gb;
    public final float gq;
    public final int id;
    public final long jK;
    public final boolean kf;
    public final float pFY;
    public SparseArray<ax.gb> pn;

    public static class gb {
        private boolean BPf;
        private float Czi;
        private String Db;
        private int Is;
        private int LQ;
        private int Ofk;
        private int Rct;
        private int YM;
        private JSONObject ZMn;
        private long ax;
        private float cHk;
        private boolean fw = false;
        protected SparseArray<ax.gb> gb = new SparseArray<>();
        private float gq;
        private int id;
        private float jK;
        private JSONObject kf;
        private long pFY;
        private int pn;

        public gb Czi(int i) {
            this.Is = i;
            return this;
        }

        public gb ax(int i) {
            this.Rct = i;
            return this;
        }

        public gb cHk(int i) {
            this.LQ = i;
            return this;
        }

        public gb gb(int i) {
            this.YM = i;
            return this;
        }

        public gb gq(float f) {
            this.Czi = f;
            return this;
        }

        public gb jK(int i) {
            this.id = i;
            return this;
        }

        public gb pFY(int i) {
            this.pn = i;
            return this;
        }

        public gb ax(float f) {
            this.cHk = f;
            return this;
        }

        public gb gb(JSONObject jSONObject) {
            this.kf = jSONObject;
            return this;
        }

        public gb gq(int i) {
            this.Ofk = i;
            return this;
        }

        public gb pFY(long j) {
            this.ax = j;
            return this;
        }

        public gb gb(boolean z) {
            this.BPf = z;
            return this;
        }

        public gb pFY(float f) {
            this.jK = f;
            return this;
        }

        public gb gb(long j) {
            this.pFY = j;
            return this;
        }

        public gb pFY(JSONObject jSONObject) {
            this.ZMn = jSONObject;
            return this;
        }

        public gb gb(float f) {
            this.gq = f;
            return this;
        }

        public gb pFY(boolean z) {
            this.fw = z;
            return this;
        }

        public gb gb(String str) {
            this.Db = str;
            return this;
        }

        public gb gb(SparseArray<ax.gb> sparseArray) {
            this.gb = sparseArray;
            return this;
        }

        public YM gb() {
            return new YM(this);
        }
    }

    private YM(@NonNull gb gbVar) {
        this.fw = false;
        this.gb = gbVar.Czi;
        this.pFY = gbVar.cHk;
        this.ax = gbVar.jK;
        this.gq = gbVar.gq;
        this.jK = gbVar.ax;
        this.cHk = gbVar.pFY;
        this.Czi = gbVar.Ofk;
        this.Ofk = gbVar.id;
        this.id = gbVar.LQ;
        this.LQ = gbVar.Is;
        this.Is = gbVar.Db;
        this.pn = gbVar.gb;
        this.kf = gbVar.BPf;
        this.Rct = gbVar.pn;
        this.Db = gbVar.kf;
        this.YM = gbVar.YM;
        this.ZMn = gbVar.ZMn;
        this.fw = gbVar.fw;
        this.BPf = gbVar.Rct;
    }
}
