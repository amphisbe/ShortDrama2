package com.bytedance.adsdk.pFY.jK;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class CJb {
    private static final Interpolator gb = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> pFY;

    private static SparseArray<WeakReference<Interpolator>> gb() {
        if (pFY == null) {
            pFY = new SparseArray<>();
        }
        return pFY;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0099, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0031, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        r23 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static <T> com.bytedance.adsdk.pFY.Czi.gb<T> pFY(com.bytedance.adsdk.pFY.Czi r26, android.util.JsonReader r27, float r28, com.bytedance.adsdk.pFY.jK.HzY<T> r29) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 774
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.jK.CJb.pFY(com.bytedance.adsdk.pFY.Czi, android.util.JsonReader, float, com.bytedance.adsdk.pFY.jK.HzY):com.bytedance.adsdk.pFY.Czi.gb");
    }

    private static WeakReference<Interpolator> gb(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (CJb.class) {
            weakReference = gb().get(i);
        }
        return weakReference;
    }

    private static void gb(int i, WeakReference<Interpolator> weakReference) {
        synchronized (CJb.class) {
            pFY.put(i, weakReference);
        }
    }

    public static <T> com.bytedance.adsdk.pFY.Czi.gb<T> gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi, float f, HzY<T> hzY, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return pFY(czi, jsonReader, f, hzY);
        }
        if (z) {
            return gb(czi, jsonReader, f, hzY);
        }
        return gb(jsonReader, f, hzY);
    }

    private static <T> com.bytedance.adsdk.pFY.Czi.gb<T> gb(com.bytedance.adsdk.pFY.Czi czi, JsonReader jsonReader, float f, HzY<T> hzY) throws IOException {
        Interpolator interpolatorGb;
        jsonReader.beginObject();
        PointF pointFPFY = null;
        T tPFY = null;
        T tPFY2 = null;
        PointF pointFPFY2 = null;
        PointF pointFPFY3 = null;
        float fNextDouble = 0.0f;
        boolean z = false;
        PointF pointFPFY4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    tPFY = hzY.pFY(jsonReader, f);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "i":
                    pointFPFY4 = BPf.pFY(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFPFY = BPf.pFY(jsonReader, 1.0f);
                    break;
                case "s":
                    tPFY2 = hzY.pFY(jsonReader, f);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFPFY3 = BPf.pFY(jsonReader, f);
                    break;
                case "to":
                    pointFPFY2 = BPf.pFY(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z) {
            if (pointFPFY != null && pointFPFY4 != null) {
                interpolatorGb = gb(pointFPFY, pointFPFY4);
            }
            com.bytedance.adsdk.pFY.Czi.gb<T> gbVar = new com.bytedance.adsdk.pFY.Czi.gb<>(czi, tPFY2, tPFY, interpolatorGb, fNextDouble, null);
            gbVar.Ofk = pointFPFY2;
            gbVar.id = pointFPFY3;
            return gbVar;
        }
        tPFY = tPFY2;
        interpolatorGb = gb;
        com.bytedance.adsdk.pFY.Czi.gb<T> gbVar2 = new com.bytedance.adsdk.pFY.Czi.gb<>(czi, tPFY2, tPFY, interpolatorGb, fNextDouble, null);
        gbVar2.Ofk = pointFPFY2;
        gbVar2.id = pointFPFY3;
        return gbVar2;
    }

    private static Interpolator gb(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.pFY.cHk.jK.pFY(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.pFY.cHk.jK.pFY(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.pFY.cHk.jK.pFY(pointF2.x, -1.0f, 1.0f);
        float fPFY = com.bytedance.adsdk.pFY.cHk.jK.pFY(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fPFY;
        int iGb = com.bytedance.adsdk.pFY.cHk.cHk.gb(pointF.x, pointF.y, pointF2.x, fPFY);
        WeakReference<Interpolator> weakReferenceGb = com.bytedance.adsdk.pFY.jK.gb() ? null : gb(iGb);
        Interpolator interpolator = weakReferenceGb != null ? weakReferenceGb.get() : null;
        if (weakReferenceGb != null && interpolator != null) {
            return interpolator;
        }
        try {
            linearInterpolator = com.bytedance.adsdk.pFY.ZMn.gb(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                linearInterpolator = com.bytedance.adsdk.pFY.ZMn.gb(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
            } else {
                linearInterpolator = new LinearInterpolator();
            }
        }
        if (!com.bytedance.adsdk.pFY.jK.gb()) {
            try {
                gb(iGb, (WeakReference<Interpolator>) new WeakReference(linearInterpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return linearInterpolator;
    }

    private static <T> com.bytedance.adsdk.pFY.Czi.gb<T> gb(JsonReader jsonReader, float f, HzY<T> hzY) throws IOException {
        return new com.bytedance.adsdk.pFY.Czi.gb<>(hzY.pFY(jsonReader, f));
    }
}
