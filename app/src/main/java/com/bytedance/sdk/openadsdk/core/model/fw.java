package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class fw {
    private int ax;
    private String cHk;
    private String gb;
    private double gq;
    private boolean jK;
    private int pFY;

    public String gb() {
        return this.gb;
    }

    public int pFY() {
        return this.pFY;
    }

    public String Czi() {
        return this.cHk;
    }

    public int ax() {
        return this.ax;
    }

    public boolean cHk() {
        return this.jK;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public double gq() {
        return this.gq;
    }

    public boolean jK() {
        return !TextUtils.isEmpty(this.gb) && this.pFY > 0 && this.ax > 0;
    }

    public void pFY(int i) {
        this.ax = i;
    }

    public void gb(int i) {
        this.pFY = i;
    }

    public void pFY(String str) {
        this.cHk = str;
    }

    public void gb(boolean z) {
        this.jK = z;
    }
}
