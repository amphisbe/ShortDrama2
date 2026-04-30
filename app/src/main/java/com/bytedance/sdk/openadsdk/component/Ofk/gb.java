package com.bytedance.sdk.openadsdk.component.Ofk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class gb {
    private boolean ax;
    private float gb;
    private long gq;
    private long pFY;

    public void gb(boolean z) {
        this.ax = z;
    }

    public float pFY() {
        return this.gb;
    }

    public long ax() {
        return this.pFY;
    }

    public long gb() {
        return this.gq;
    }

    public void pFY(long j) {
        this.pFY = j;
    }

    public void gb(long j) {
        this.gq = j;
    }

    public void gb(float f) {
        StringBuilder sb = new StringBuilder("setTotalTime() called with: time = [");
        sb.append(f);
        sb.append("]");
        this.gb = f;
    }
}
