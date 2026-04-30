package com.bytedance.sdk.component.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class cHk {
    private final String[] gb;

    public int gb() {
        return this.gb.length / 2;
    }

    public String gb(int i) {
        return this.gb[i * 2];
    }

    public String pFY(int i) {
        return this.gb[(i * 2) + 1];
    }

    public cHk(String[] strArr) {
        this.gb = strArr;
    }
}
