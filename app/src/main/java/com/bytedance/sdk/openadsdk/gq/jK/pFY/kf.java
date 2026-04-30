package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.openadsdk.core.model.bwT;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class kf {
    private int ax;
    private long gb;
    private com.bykv.vk.openvk.gb.gb.gb.ax.ax gq;
    private bwT jK;
    private String pFY;

    public static class gb {
        private int Is;
        private int LQ;
        private int Ofk;
        private int Rct;
        private boolean gq;
        private int id;
        private boolean jK;
        private com.bykv.vk.openvk.gb.gb.gb.ax.gb pn;
        private long gb = 0;
        private long pFY = 0;
        private long ax = 0;
        private long cHk = 0;
        private boolean Czi = false;
        private boolean Db = false;

        public long ax() {
            return this.pFY;
        }

        public long gb() {
            return this.cHk;
        }

        public long gq() {
            return this.ax;
        }

        public long pFY() {
            return this.gb;
        }

        private void YM() {
            long j = this.ax;
            if (j > 0) {
                long j2 = this.gb;
                if (j2 > j) {
                    long j3 = j2 % j;
                    this.gb = j3;
                    if (j3 == 0) {
                        this.gb = j;
                    }
                }
            }
        }

        public int Czi() {
            long j = this.ax;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.gb * 100) / j), 100);
        }

        public com.bykv.vk.openvk.gb.gb.gb.ax.gb Db() {
            return this.pn;
        }

        public boolean Is() {
            return this.Db;
        }

        public int LQ() {
            return this.Rct;
        }

        public int Ofk() {
            return this.LQ;
        }

        public boolean Rct() {
            return this.Czi;
        }

        public void ax(long j) {
            this.pFY = j;
        }

        public int cHk() {
            return this.id;
        }

        public void gb(long j) {
            this.cHk = j;
        }

        public void gq(long j) {
            this.ax = j;
            YM();
        }

        public int id() {
            return this.Is;
        }

        public int jK() {
            return this.Ofk;
        }

        public boolean kf() {
            return this.jK;
        }

        public void pFY(long j) {
            this.gb = j;
            YM();
        }

        public boolean pn() {
            return this.gq;
        }

        public void ax(int i) {
            this.LQ = i;
        }

        public void gb(int i) {
            this.Ofk = i;
        }

        public void ax(boolean z) {
            this.jK = z;
        }

        public void gb(boolean z) {
            this.Czi = z;
        }

        public void gq(int i) {
            this.Rct = i;
        }

        public void pFY(int i) {
            this.id = i;
        }

        public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar) {
            this.pn = gbVar;
        }

        public void pFY(boolean z) {
            this.gq = z;
        }
    }

    public int ax() {
        return this.ax;
    }

    public long gb() {
        return this.gb;
    }

    public com.bykv.vk.openvk.gb.gb.gb.ax.ax gq() {
        return this.gq;
    }

    public bwT jK() {
        return this.jK;
    }

    public String pFY() {
        return this.pFY;
    }

    public kf(long j, String str, int i, com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, bwT bwt) {
        this.gb = j;
        this.pFY = str;
        this.ax = i;
        this.gq = axVar;
        this.jK = bwt;
    }
}
