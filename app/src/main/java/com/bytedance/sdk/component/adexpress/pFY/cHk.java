package com.bytedance.sdk.component.adexpress.pFY;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.pFY.LQ;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class cHk implements LQ {
    private Db ax;
    private Context gb;
    private gb pFY;

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ
    public void gb() {
    }

    public cHk(Context context, Db db, gb gbVar) {
        this.gb = context;
        this.pFY = gbVar;
        this.ax = db;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ
    public boolean gb(final LQ.gb gbVar) {
        this.ax.jK().cHk();
        this.pFY.gb(new Czi() { // from class: com.bytedance.sdk.component.adexpress.pFY.cHk.1
            @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
            public void gb(View view, pn pnVar) {
                if (gbVar.ax()) {
                    return;
                }
                kf kfVarPFY = gbVar.pFY();
                if (kfVarPFY != null) {
                    kfVarPFY.gb(cHk.this.pFY, pnVar);
                }
                gbVar.gb(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
            public void gb(int i, String str) {
                kf kfVarPFY = gbVar.pFY();
                if (kfVarPFY != null) {
                    kfVarPFY.a_(i);
                }
            }
        });
        return true;
    }

    public void gb(ax axVar) {
        this.pFY.gb(axVar);
    }
}
