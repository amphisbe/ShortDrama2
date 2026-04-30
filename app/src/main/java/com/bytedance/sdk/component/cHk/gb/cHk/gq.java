package com.bytedance.sdk.component.cHk.gb.cHk;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq {
    private String Czi;
    private boolean Is;
    private String Ofk;
    private final boolean ax;
    private final String cHk;
    private final String gb;
    private final int jK;
    private final String pFY;
    private int gq = -1;
    private int id = 0;
    private String LQ = null;

    public boolean ax() {
        return this.ax;
    }

    public String gb() {
        return this.gb;
    }

    public String pFY() {
        return this.pFY;
    }

    public String Czi() {
        return this.Czi;
    }

    public boolean Is() {
        return this.gq == -1;
    }

    public boolean LQ() {
        return this.Is;
    }

    public int Ofk() {
        return this.id;
    }

    public void ax(String str) {
        this.LQ = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.Ofk)) {
            this.Ofk = String.valueOf(this.LQ);
            return;
        }
        this.Ofk += "," + this.LQ;
    }

    public String cHk() {
        return this.cHk;
    }

    public void gb(int i) {
        this.gq = i;
    }

    public int gq() {
        return this.gq;
    }

    public String id() {
        return this.Ofk;
    }

    public int jK() {
        return this.jK;
    }

    public void pFY(int i) {
        this.id = i;
        if (i == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.Czi)) {
            this.Czi = String.valueOf(this.id);
            return;
        }
        this.Czi += "," + this.id;
    }

    public gq(String str, String str2, boolean z, int i, String str3) {
        this.gb = str;
        this.pFY = str2;
        this.ax = z;
        this.jK = i;
        this.cHk = str3;
    }

    public void gb(String str) {
        this.Czi = str;
    }

    public void gb(boolean z) {
        this.Is = z;
    }

    public Runnable gb(String str, Map<String, String> map) {
        return gb.gb().gb(this, str, map);
    }

    public void pFY(String str) {
        this.Ofk = str;
    }
}
