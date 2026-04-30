package com.bytedance.adsdk.pFY.gq;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public enum ax {
    JSON(".json"),
    ZIP(".zip");

    public final String ax;

    public String gb() {
        return ".temp" + this.ax;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.ax;
    }

    ax(String str) {
        this.ax = str;
    }
}
