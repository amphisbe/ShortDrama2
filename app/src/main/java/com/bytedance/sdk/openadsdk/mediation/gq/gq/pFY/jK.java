package com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY;

import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class jK implements Comparable<jK> {
    private long ax;
    public com.bytedance.sdk.openadsdk.mediation.ax.ax gb;
    private boolean gq = false;
    private com.bytedance.sdk.openadsdk.mediation.pFY.ax jK;
    public cHk pFY;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(jK jKVar) {
        return this.gb.compareTo(jKVar.gb);
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.ax ax() {
        return this.jK;
    }

    public long gb() {
        return this.ax;
    }

    public boolean pFY() {
        return this.gq;
    }

    public jK(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, cHk chk, long j, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2) {
        this.gb = axVar;
        this.pFY = chk;
        this.ax = j;
        this.jK = axVar2;
    }

    public void gb(boolean z) {
        this.gq = z;
    }
}
