package com.bytedance.sdk.component.ax.gb;

import android.os.SystemClock;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    long Czi;
    long Ofk;
    long ax;
    long cHk;
    long gb = SystemClock.elapsedRealtime();
    long gq;
    long jK;
    long pFY;

    public long Czi() {
        return this.ax;
    }

    public long LQ() {
        return this.Czi;
    }

    public long Ofk() {
        return this.gq;
    }

    public long Rct() {
        return this.Ofk;
    }

    public long cHk() {
        return this.cHk;
    }

    public long gq() {
        return this.gb;
    }

    public long id() {
        return this.jK;
    }

    public long pn() {
        return this.pFY;
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.gb + ", asyncCallExecTs=" + this.pFY + ", requestStartExecTs=" + this.ax + ", requestConnectStartTs=" + this.gq + ", requestConnectFinishTs=" + this.jK + ", reqCallServerStartTs=" + this.Czi + ", reqCallServerFinishTs=" + this.Ofk + AbstractJsonLexerKt.END_OBJ;
    }

    public void Db() {
        this.Ofk = SystemClock.elapsedRealtime();
    }

    public void Is() {
        this.Czi = SystemClock.elapsedRealtime();
    }

    public void ax() {
        this.jK = SystemClock.elapsedRealtime();
    }

    public void gb() {
        this.ax = SystemClock.elapsedRealtime();
    }

    public void jK() {
        this.cHk = SystemClock.elapsedRealtime();
    }

    public void kf() {
        this.pFY = SystemClock.elapsedRealtime();
    }

    public void pFY() {
        this.gq = SystemClock.elapsedRealtime();
    }
}
