package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LQ {
    private List<Is> Czi;
    private String ax;
    private List<Ofk> cHk;
    private String gb;
    private Is gq;
    private gb jK;
    private String pFY;

    public static class gb {
        private String gb;
        private List<kf> pFY = new ArrayList();

        public void gb(String str) {
            this.gb = str;
        }

        public void gb(List<kf> list) {
            this.pFY = list;
        }
    }

    public String ax() {
        return this.ax;
    }

    public List<Is> gb() {
        return this.Czi;
    }

    public List<Ofk> pFY() {
        return this.cHk;
    }

    public void ax(String str) {
        this.ax = str;
    }

    public void gb(List<Is> list) {
        this.Czi = list;
    }

    public boolean gq() {
        gb gbVar = this.jK;
        return (gbVar == null || TextUtils.isEmpty(gbVar.gb)) ? false : true;
    }

    public List<kf> jK() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return null;
        }
        return gbVar.pFY;
    }

    public void pFY(List<Ofk> list) {
        this.cHk = list;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public void pFY(String str) {
        this.pFY = str;
    }

    public void gb(Is is) {
        this.gq = is;
    }

    public void gb(gb gbVar) {
        this.jK = gbVar;
    }
}
