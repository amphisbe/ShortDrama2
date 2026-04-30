package com.bytedance.adsdk.ugeno.jK;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax {
    int Czi;
    int Db;
    float Is;
    float LQ;
    int Ofk;
    int Rct;
    int YM;
    boolean ZMn;
    int cHk;
    boolean fw;
    int id;
    int jK;
    int kf;
    int gb = Integer.MAX_VALUE;
    int pFY = Integer.MAX_VALUE;
    int ax = Integer.MIN_VALUE;
    int gq = Integer.MIN_VALUE;
    List<Integer> pn = new ArrayList();

    public int gb() {
        return this.Czi;
    }

    public void gb(View view, int i, int i2, int i3, int i4) {
        pFY pfy = (pFY) view.getLayoutParams();
        this.gb = Math.min(this.gb, (view.getLeft() - pfy.Db()) - i);
        this.pFY = Math.min(this.pFY, (view.getTop() - pfy.pn()) - i2);
        this.ax = Math.max(this.ax, view.getRight() + pfy.kf() + i3);
        this.gq = Math.max(this.gq, view.getBottom() + pfy.YM() + i4);
    }

    public int pFY() {
        return this.Ofk - this.id;
    }
}
