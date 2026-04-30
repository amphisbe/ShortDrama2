package com.bytedance.sdk.component.cHk.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb Czi;
    private long Db;
    private int Is;
    private boolean LQ;
    private boolean Ofk;
    private int Rct;
    private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb ax;
    private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb cHk;
    private com.bytedance.sdk.component.cHk.gb.gb.jK gb;
    private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb gq;
    private jK id;
    private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb jK;
    private com.bytedance.sdk.component.cHk.gb.pFY.ax pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.cHk.gb.gb$gb, reason: collision with other inner class name */
    public static class C0219gb {
        private jK Czi;
        private com.bytedance.sdk.component.cHk.gb.gb.jK Ofk;
        private long Rct;
        private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb ax;
        private boolean cHk;
        private com.bytedance.sdk.component.cHk.gb.pFY.ax gb;
        private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb gq;
        private boolean id;
        private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb jK;
        private com.bytedance.sdk.component.cHk.gb.gq.pFY.gb pFY;
        private int LQ = 5000;
        private int Is = 10;

        public C0219gb gb(long j) {
            this.Rct = j;
            return this;
        }

        public C0219gb pFY(com.bytedance.sdk.component.cHk.gb.gq.pFY.gb gbVar) {
            this.ax = gbVar;
            return this;
        }

        public C0219gb ax(com.bytedance.sdk.component.cHk.gb.gq.pFY.gb gbVar) {
            this.gq = gbVar;
            return this;
        }

        public C0219gb gb(com.bytedance.sdk.component.cHk.gb.gb.jK jKVar) {
            this.Ofk = jKVar;
            return this;
        }

        public C0219gb pFY(int i) {
            this.Is = i;
            return this;
        }

        public C0219gb gb(jK jKVar) {
            this.Czi = jKVar;
            return this;
        }

        public C0219gb gb(boolean z) {
            this.cHk = z;
            return this;
        }

        public C0219gb gb(com.bytedance.sdk.component.cHk.gb.gq.pFY.gb gbVar) {
            this.pFY = gbVar;
            return this;
        }

        public C0219gb gb(com.bytedance.sdk.component.cHk.gb.pFY.ax axVar) {
            this.gb = axVar;
            return this;
        }

        public C0219gb gb(int i) {
            this.LQ = i;
            return this;
        }

        public gb gb() {
            gb gbVar = new gb();
            gbVar.pFY = this.gb;
            gbVar.ax = this.pFY;
            gbVar.gq = this.ax;
            gbVar.jK = this.gq;
            gbVar.cHk = this.jK;
            gbVar.Ofk = this.cHk;
            gbVar.id = this.Czi;
            gbVar.gb = this.Ofk;
            gbVar.LQ = this.id;
            gbVar.Rct = this.Is;
            gbVar.Is = this.LQ;
            gbVar.Db = this.Rct;
            return gbVar;
        }
    }

    private gb() {
        this.Is = 200;
        this.Rct = 10;
    }

    public com.bytedance.sdk.component.cHk.gb.gq.pFY.gb Czi() {
        return this.ax;
    }

    public int Db() {
        return this.Rct;
    }

    public boolean Is() {
        return this.Ofk;
    }

    public com.bytedance.sdk.component.cHk.gb.pFY.ax LQ() {
        return this.pFY;
    }

    public com.bytedance.sdk.component.cHk.gb.gq.pFY.gb Ofk() {
        return this.gq;
    }

    public int Rct() {
        return this.Is;
    }

    public boolean ax() {
        return this.LQ;
    }

    public com.bytedance.sdk.component.cHk.gb.gq.pFY.gb cHk() {
        return this.Czi;
    }

    public jK gq() {
        return this.id;
    }

    public com.bytedance.sdk.component.cHk.gb.gq.pFY.gb id() {
        return this.jK;
    }

    public long jK() {
        return this.Db;
    }

    public com.bytedance.sdk.component.cHk.gb.gq.pFY.gb pFY() {
        return this.cHk;
    }

    public com.bytedance.sdk.component.cHk.gb.gb.jK gb() {
        return this.gb;
    }
}
