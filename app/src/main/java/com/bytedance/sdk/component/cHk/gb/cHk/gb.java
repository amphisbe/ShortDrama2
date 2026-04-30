package com.bytedance.sdk.component.cHk.gb.cHk;

import com.bytedance.sdk.component.cHk.gb.Ofk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private static volatile pFY gb;

    public static pFY gb() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new ax(Ofk.Czi().cHk(), new cHk(Ofk.Czi().cHk()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }
}
