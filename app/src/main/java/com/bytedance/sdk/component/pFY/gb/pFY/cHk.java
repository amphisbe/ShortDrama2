package com.bytedance.sdk.component.pFY.gb.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class cHk {
    static jK gb;
    static long pFY;

    public static jK gb() {
        synchronized (cHk.class) {
            jK jKVar = gb;
            if (jKVar == null) {
                return new jK();
            }
            gb = jKVar.cHk;
            jKVar.cHk = null;
            pFY -= 8192;
            return jKVar;
        }
    }

    private cHk() {
    }

    public static void gb(jK jKVar) {
        if (jKVar.cHk == null && jKVar.Czi == null) {
            if (jKVar.gq) {
                return;
            }
            synchronized (cHk.class) {
                try {
                    long j = pFY;
                    if (j + 8192 > 65536) {
                        return;
                    }
                    pFY = j + 8192;
                    jKVar.cHk = gb;
                    jKVar.ax = 0;
                    jKVar.pFY = 0;
                    gb = jKVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
