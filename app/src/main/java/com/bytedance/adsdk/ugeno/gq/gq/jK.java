package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class jK extends ax {
    private int Db;
    private float Is;
    private float Rct;
    private AtomicBoolean YM;
    private String ZMn;
    private com.bytedance.adsdk.ugeno.core.pFY.gb fw;
    private int kf;
    private int pn;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.jK;
        if (map != null) {
            this.ZMn = TextUtils.isEmpty(map.get("direction")) ? TtmlNode.COMBINE_ALL : this.jK.get("direction");
            this.Db = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("distance"), 0);
            if (this.pn == Integer.MAX_VALUE) {
                this.pn = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("frequency"), Integer.MAX_VALUE);
            }
            if (this.kf == Integer.MAX_VALUE) {
                this.kf = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("effectiveDuration"), Integer.MAX_VALUE);
            }
            this.YM.get();
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.pFY;
        if (axVar != null && axVar.xQf() && this.fw == null) {
            this.fw = new com.bytedance.adsdk.ugeno.core.pFY.gb();
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        gb();
        return gb(this.pFY, motionEvent);
    }

    private void ax(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        if (this.pn <= 0) {
            pFY(axVar);
            return;
        }
        if (!this.YM.get()) {
            pFY(axVar);
            return;
        }
        this.gb.gb(axVar, this.cHk, this.ax.pFY());
        int i = this.pn;
        if (i != Integer.MAX_VALUE) {
            this.pn = i - 1;
        }
    }

    private void pFY(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        com.bytedance.adsdk.ugeno.core.pFY.gb gbVar = this.fw;
        if (gbVar != null) {
            gbVar.gb(axVar);
        }
    }

    public jK(Context context) {
        super(context);
        this.Db = 0;
        this.pn = Integer.MAX_VALUE;
        this.kf = Integer.MAX_VALUE;
        this.YM = new AtomicBoolean(true);
        this.ZMn = "up";
    }

    private void gb() {
        if (this.kf == Integer.MAX_VALUE || this.pFY == null || System.currentTimeMillis() - this.pFY.lw() < this.kf) {
            return;
        }
        this.YM.set(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean gb(com.bytedance.adsdk.ugeno.pFY.ax r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.gq.gq.jK.gb(com.bytedance.adsdk.ugeno.pFY.ax, android.view.MotionEvent):boolean");
    }
}
