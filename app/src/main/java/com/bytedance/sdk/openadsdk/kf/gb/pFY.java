package com.bytedance.sdk.openadsdk.kf.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY {
    private int Czi;
    private String ax;
    private String cHk;
    private String gb;
    private int gq;
    private boolean jK;
    private bwT pFY;
    private int Ofk = 0;
    private int id = 0;

    public String ax() {
        bwT bwt;
        if (TextUtils.isEmpty(this.ax) && (bwt = this.pFY) != null) {
            this.ax = iwK.gb(bwt);
        }
        return this.ax;
    }

    public String gb() {
        return this.gb;
    }

    public int gq() {
        return this.gq;
    }

    public bwT pFY() {
        return this.pFY;
    }

    public int Czi() {
        return this.Czi;
    }

    public int Ofk() {
        return this.Ofk;
    }

    public String cHk() {
        return this.cHk;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public void gq(int i) {
        this.id = i;
    }

    public int id() {
        return this.id;
    }

    public boolean jK() {
        return this.jK;
    }

    public void pFY(String str) {
        this.ax = str;
    }

    public void gb(bwT bwt) {
        this.pFY = bwt;
    }

    public void pFY(int i) {
        this.Czi = i;
    }

    public void gb(int i) {
        this.gq = i;
    }

    public void ax(String str) {
        this.cHk = str;
    }

    public void gb(boolean z) {
        this.jK = z;
    }

    public void ax(int i) {
        this.Ofk = i;
    }
}
