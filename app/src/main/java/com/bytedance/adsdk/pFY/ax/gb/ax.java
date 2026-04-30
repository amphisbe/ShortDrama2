package com.bytedance.adsdk.pFY.ax.gb;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax extends pn<com.bytedance.adsdk.pFY.ax.pFY.gq, com.bytedance.adsdk.pFY.ax.pFY.gq> {
    private static List<com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.gq>> gb(List<com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.gq>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, gb(list.get(i)));
        }
        return list;
    }

    public ax(List<com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.gq>> list) {
        super(gb(list));
    }

    private static com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.gq> gb(com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.gq> gbVar) {
        com.bytedance.adsdk.pFY.ax.pFY.gq gqVar = gbVar.gb;
        com.bytedance.adsdk.pFY.ax.pFY.gq gqVar2 = gbVar.pFY;
        if (gqVar == null || gqVar2 == null || gqVar.gb().length == gqVar2.gb().length) {
            return gbVar;
        }
        float[] fArrGb = gb(gqVar.gb(), gqVar2.gb());
        return gbVar.gb(gqVar.gb(fArrGb), gqVar2.gb(fArrGb));
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.pn, com.bytedance.adsdk.pFY.ax.gb.Db
    public /* bridge */ /* synthetic */ List ax() {
        return super.ax();
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.pn, com.bytedance.adsdk.pFY.ax.gb.Db
    public /* bridge */ /* synthetic */ boolean pFY() {
        return super.pFY();
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.pn
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static float[] gb(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public com.bytedance.adsdk.pFY.gb.pFY.gb<com.bytedance.adsdk.pFY.ax.pFY.gq, com.bytedance.adsdk.pFY.ax.pFY.gq> gb() {
        return new com.bytedance.adsdk.pFY.gb.pFY.jK(this.gb);
    }
}
