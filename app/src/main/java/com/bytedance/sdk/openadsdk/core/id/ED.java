package com.bytedance.sdk.openadsdk.core.id;

import android.os.SystemClock;
import com.smartdigimkt.m6.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ED implements com.bytedance.sdk.openadsdk.core.Is.Czi.ax {
    private String cHk;
    private long gb = 0;
    private long pFY = 0;
    private int ax = 0;
    private String gq = null;
    private String jK = null;
    private final AtomicBoolean Czi = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
    public void gb(String str) {
        this.cHk = str;
        this.gb = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
    public void pFY(String str) {
        this.jK = str;
        this.pFY = SystemClock.elapsedRealtime();
        this.Czi.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
    public void gb(int i, String str, String str2) {
        this.ax = i;
        this.gq = str;
        this.jK = str2;
        this.pFY = SystemClock.elapsedRealtime();
        this.Czi.set(false);
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str) {
        if (this.Czi.get()) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, false, str, "success", this.pFY - this.gb, this.jK, this.cHk, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, false, str, a.r.o, this.pFY - this.gb, this.jK, this.cHk, this.ax, this.gq);
        }
    }
}
