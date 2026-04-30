package com.bytedance.adsdk.pFY;

import android.content.Context;
import android.os.Trace;
import com.thinkup.core.common.n.mo;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class jK {
    private static int Czi = 0;
    private static volatile com.bytedance.adsdk.pFY.gq.Ofk Is = null;
    private static com.bytedance.adsdk.pFY.gq.jK LQ = null;
    private static int Ofk = 0;
    private static volatile com.bytedance.adsdk.pFY.gq.Czi Rct = null;
    private static boolean ax = true;
    private static long[] cHk = null;
    public static boolean gb = false;
    private static boolean gq = true;
    private static com.bytedance.adsdk.pFY.gq.cHk id;
    private static String[] jK;
    private static boolean pFY;

    public static void gb(String str) {
        if (pFY) {
            int i = Czi;
            if (i == 20) {
                Ofk++;
                return;
            }
            jK[i] = str;
            cHk[i] = System.nanoTime();
            Trace.beginSection(str);
            Czi++;
        }
    }

    public static float pFY(String str) {
        int i = Ofk;
        if (i > 0) {
            Ofk = i - 1;
            return 0.0f;
        }
        if (!pFY) {
            return 0.0f;
        }
        int i2 = Czi - 1;
        Czi = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(jK[i2])) {
            Trace.endSection();
            return (System.nanoTime() - cHk[Czi]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + jK[Czi] + mo.ono);
    }

    public static com.bytedance.adsdk.pFY.gq.Ofk gb(Context context) {
        com.bytedance.adsdk.pFY.gq.Ofk ofk;
        com.bytedance.adsdk.pFY.gq.Ofk ofk2 = Is;
        if (ofk2 != null) {
            return ofk2;
        }
        synchronized (com.bytedance.adsdk.pFY.gq.Ofk.class) {
            try {
                ofk = Is;
                if (ofk == null) {
                    com.bytedance.adsdk.pFY.gq.Czi cziPFY = pFY(context);
                    com.bytedance.adsdk.pFY.gq.cHk pfy = id;
                    if (pfy == null) {
                        pfy = new com.bytedance.adsdk.pFY.gq.pFY();
                    }
                    ofk = new com.bytedance.adsdk.pFY.gq.Ofk(cziPFY, pfy);
                    Is = ofk;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ofk;
    }

    public static com.bytedance.adsdk.pFY.gq.Czi pFY(Context context) {
        com.bytedance.adsdk.pFY.gq.Czi czi;
        if (!ax) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        com.bytedance.adsdk.pFY.gq.Czi czi2 = Rct;
        if (czi2 != null) {
            return czi2;
        }
        synchronized (com.bytedance.adsdk.pFY.gq.Czi.class) {
            try {
                czi = Rct;
                if (czi == null) {
                    com.bytedance.adsdk.pFY.gq.jK jKVar = LQ;
                    if (jKVar == null) {
                        jKVar = new com.bytedance.adsdk.pFY.gq.jK() { // from class: com.bytedance.adsdk.pFY.jK.1
                            @Override // com.bytedance.adsdk.pFY.gq.jK
                            public File gb() {
                                return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                            }
                        };
                    }
                    czi = new com.bytedance.adsdk.pFY.gq.Czi(jKVar);
                    Rct = czi;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return czi;
    }

    public static boolean gb() {
        return gq;
    }
}
