package com.bytedance.sdk.component.cHk.pFY.gb;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ofk {
    private static Ofk Db;
    private static volatile com.bytedance.sdk.component.cHk.pFY.gb.jK.gb LQ;
    private volatile com.bytedance.sdk.component.cHk.pFY.gb.gb.jK Czi;
    private volatile com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax Is;
    private volatile boolean Ofk;
    private volatile Map<Integer, com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax> Rct;
    private volatile com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb ax;
    private volatile com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb cHk;
    private volatile Context gb;
    private volatile com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gq;
    private volatile jK id;
    private volatile com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb jK;
    private long kf;
    private volatile com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb pFY;
    private final AtomicBoolean pn = new AtomicBoolean(false);

    public static com.bytedance.sdk.component.cHk.pFY.gb.jK.gb jK() {
        if (LQ == null) {
            synchronized (Ofk.class) {
                try {
                    if (LQ == null) {
                        LQ = new com.bytedance.sdk.component.cHk.pFY.gb.jK.pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return LQ;
    }

    public Map<Integer, com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax> ax() {
        return this.Rct;
    }

    public boolean gb() {
        return this.pn.get();
    }

    public com.bytedance.sdk.component.cHk.pFY.gb.gb.jK gq() {
        return this.Czi;
    }

    public boolean pFY() {
        return this.Ofk;
    }

    public static synchronized Ofk Czi() {
        try {
            if (Db == null) {
                Db = new Ofk();
            }
        } catch (Throwable th) {
            throw th;
        }
        return Db;
    }

    public com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Db() {
        return this.ax;
    }

    public void Is() {
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.jK();
    }

    public com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb LQ() {
        return this.cHk;
    }

    public com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax Ofk() {
        return this.Is;
    }

    public com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Rct() {
        return this.pFY;
    }

    public jK YM() {
        return this.id;
    }

    public long ZMn() {
        return this.kf * 86400000;
    }

    public void ax(com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar) {
        this.ax = gbVar;
    }

    public Context cHk() {
        return this.gb;
    }

    public void gb(boolean z) {
        this.pn.set(z);
    }

    public void gq(com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar) {
        this.gq = gbVar;
    }

    public void id() {
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.pFY();
    }

    public com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb kf() {
        return this.jK;
    }

    public void pFY(boolean z) {
        this.Ofk = z;
    }

    public com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb pn() {
        return this.gq;
    }

    private Ofk() {
    }

    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gb.jK jKVar) {
        this.Czi = jKVar;
    }

    public void pFY(com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar) {
        this.pFY = gbVar;
    }

    public void gb(Context context) {
        this.gb = context;
    }

    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax axVar) {
        this.Is = axVar;
    }

    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar) {
        this.cHk = gbVar;
    }

    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null) {
            return;
        }
        gbVar.gb(System.currentTimeMillis());
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.gb(gbVar, gbVar.gq());
    }

    public void jK(com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar) {
        this.jK = gbVar;
    }

    public void gb(jK jKVar) {
        this.id = jKVar;
    }

    public void gb(long j) {
        this.kf = j;
    }
}
