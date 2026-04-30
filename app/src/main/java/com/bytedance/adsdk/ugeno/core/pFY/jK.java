package com.bytedance.adsdk.ugeno.core.pFY;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.core.kf;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class jK {
    private Db Czi;
    private gb Db;
    private boolean Is;
    private Context LQ;
    private Db Ofk;
    private boolean Rct;
    private String id;
    private float gb = Float.MIN_VALUE;
    private float pFY = Float.MIN_VALUE;
    private int ax = 0;
    private int gq = Integer.MAX_VALUE;
    private int jK = Integer.MAX_VALUE;
    private AtomicBoolean cHk = new AtomicBoolean(true);

    public jK(Context context, Db db, boolean z, boolean z2) {
        this.LQ = context;
        this.Czi = db;
        this.Is = z;
        this.Rct = z2;
        ax();
    }

    public void pFY() {
        this.gb = Float.MIN_VALUE;
        this.pFY = Float.MIN_VALUE;
    }

    private void ax() {
        if (this.Rct) {
            this.Db = new gb();
        }
        Db db = this.Czi;
        if (db == null) {
            return;
        }
        this.ax = db.ax().optInt("slideThreshold");
        this.id = this.Czi.ax().optString("slideDirection");
        this.gq = this.Czi.ax().optInt("frequency", Integer.MAX_VALUE);
        this.jK = this.Czi.ax().optInt("effectiveDuration", Integer.MAX_VALUE);
        this.cHk.get();
    }

    public void gb() {
        if (this.jK == Integer.MAX_VALUE) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.pFY.jK.1
            @Override // java.lang.Runnable
            public void run() {
                jK.this.cHk.set(false);
            }
        }, this.jK);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean gb(com.bytedance.adsdk.ugeno.core.kf r7, com.bytedance.adsdk.ugeno.pFY.ax r8, android.view.MotionEvent r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.core.pFY.jK.gb(com.bytedance.adsdk.ugeno.core.kf, com.bytedance.adsdk.ugeno.pFY.ax, android.view.MotionEvent, boolean):boolean");
    }

    public jK(Context context, Db db, Db db2, boolean z, boolean z2) {
        this.LQ = context;
        this.Czi = db;
        this.Ofk = db2;
        this.Is = z;
        this.Rct = z2;
        ax();
    }

    private void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        gb gbVar = this.Db;
        if (gbVar != null) {
            gbVar.gb(axVar);
        }
    }

    private void gb(kf kfVar, Db db, com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        if (this.gq <= 0) {
            gb(axVar);
            return;
        }
        if (!this.cHk.get()) {
            gb(axVar);
            return;
        }
        kfVar.gb(db, axVar, axVar);
        int i = this.gq;
        if (i != Integer.MAX_VALUE) {
            this.gq = i - 1;
        }
    }
}
