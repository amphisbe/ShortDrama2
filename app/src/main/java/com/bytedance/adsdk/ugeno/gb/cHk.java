package com.bytedance.adsdk.ugeno.gb;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class cHk {
    private Context ax;
    private List<ax> gb;
    private com.bytedance.adsdk.ugeno.pFY.ax gq;
    private List<gb> pFY;

    public void gb() {
        List<gb> list = this.pFY;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (gb gbVar : this.pFY) {
            if (gbVar != null) {
                gbVar.gq();
            }
        }
    }

    public void pFY() {
        List<gb> list = this.pFY;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (gb gbVar : this.pFY) {
            if (gbVar != null) {
                gbVar.gb();
            }
        }
    }

    private void gq() {
        this.pFY = new ArrayList();
        List<ax> list = this.gb;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.gb.size(); i++) {
            ax axVar = this.gb.get(i);
            if (axVar != null) {
                this.pFY.add(new gb(this.ax, this.gq, axVar));
            }
        }
    }

    public void ax() {
        List<gb> list = this.pFY;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (gb gbVar : this.pFY) {
            if (gbVar != null) {
                gbVar.ax();
            }
        }
    }

    public cHk(Context context, com.bytedance.adsdk.ugeno.pFY.ax axVar, List<ax> list) {
        this.gq = axVar;
        this.ax = context;
        this.gb = list;
        gq();
    }

    public void gb(Canvas canvas) {
        List<gb> list = this.pFY;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (gb gbVar : this.pFY) {
            if (gbVar != null) {
                gbVar.gb(canvas);
            }
        }
    }

    public void pFY(Canvas canvas) {
        List<gb> list = this.pFY;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (gb gbVar : this.pFY) {
            if (gbVar != null) {
                gbVar.pFY(canvas);
            }
        }
    }

    public void gb(int i, int i2) {
        List<gb> list = this.pFY;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (gb gbVar : this.pFY) {
            if (gbVar != null) {
                gbVar.gb(i, i2);
            }
        }
    }

    public gb gb(String str) {
        List<gb> list = this.pFY;
        if (list != null && !list.isEmpty()) {
            for (gb gbVar : this.pFY) {
                if (gbVar != null && TextUtils.equals(gbVar.jK(), str)) {
                    return gbVar;
                }
            }
        }
        return null;
    }
}
