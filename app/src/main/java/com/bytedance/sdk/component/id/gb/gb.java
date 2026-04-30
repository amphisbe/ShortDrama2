package com.bytedance.sdk.component.id.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb {
    private static volatile gb pFY;
    private volatile pFY gb;

    private gb() {
    }

    public static gb gb() {
        if (pFY == null) {
            synchronized (gb.class) {
                try {
                    if (pFY == null) {
                        pFY = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    public pFY pFY() {
        return this.gb;
    }

    public void gb(pFY pfy) {
        this.gb = pfy;
    }
}
