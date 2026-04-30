package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.gq.LQ;
import com.bytedance.adsdk.ugeno.gq.Ofk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class jK {
    private static volatile jK gb;
    private com.bytedance.adsdk.ugeno.core.gb.gb Czi;
    private com.bytedance.adsdk.ugeno.core.ax ax;
    private com.bytedance.adsdk.ugeno.core.pFY.gq cHk;
    private gb gq;
    private com.bytedance.adsdk.ugeno.ax.gb jK;
    private List<com.bytedance.adsdk.ugeno.core.pFY> pFY;

    public static jK gb() {
        if (gb == null) {
            synchronized (jK.class) {
                try {
                    if (gb == null) {
                        gb = new jK();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private void cHk() {
        ArrayList arrayList = new ArrayList();
        this.pFY = arrayList;
        com.bytedance.adsdk.ugeno.core.ax axVar = this.ax;
        if (axVar != null) {
            arrayList.addAll(axVar.gb());
        }
        com.bytedance.adsdk.ugeno.core.gq.gb(this.pFY);
    }

    public com.bytedance.adsdk.ugeno.ax.gb ax() {
        return this.jK;
    }

    public com.bytedance.adsdk.ugeno.core.pFY.gq gq() {
        return this.cHk;
    }

    public com.bytedance.adsdk.ugeno.core.gb.gb jK() {
        return this.Czi;
    }

    public gb pFY() {
        return this.gq;
    }

    private jK() {
    }

    public void gb(Context context, com.bytedance.adsdk.ugeno.core.ax axVar, gb gbVar) {
        this.ax = axVar;
        this.gq = gbVar;
        cHk();
    }

    public void gb(com.bytedance.adsdk.ugeno.ax.gb gbVar) {
        this.jK = gbVar;
    }

    public void gb(Ofk ofk) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.gq.gb().gb());
        if (ofk != null) {
            arrayList.addAll(ofk.gb());
        }
        LQ.gb(arrayList);
    }

    public void gb(com.bytedance.adsdk.ugeno.gq.ax axVar) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.gq.jK().gb());
        if (axVar != null) {
            arrayList.addAll(axVar.gb());
        }
        com.bytedance.adsdk.ugeno.gq.gq.gb(arrayList);
    }
}
