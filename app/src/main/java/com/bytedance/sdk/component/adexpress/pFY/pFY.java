package com.bytedance.sdk.component.adexpress.pFY;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.pFY.LQ;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY implements LQ {
    private ThemeStatusBroadcastReceiver ax;
    private int cHk;
    private Context gb;
    private Ofk gq;
    private Db jK;
    private com.bytedance.sdk.component.adexpress.dynamic.gb.gb pFY;

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ
    public boolean gb(final LQ.gb gbVar) {
        this.jK.jK().gb(this.cHk);
        this.pFY.gb(new Czi() { // from class: com.bytedance.sdk.component.adexpress.pFY.pFY.1
            @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
            public void gb(View view, pn pnVar) {
                if (gbVar.ax()) {
                    return;
                }
                pFY.this.jK.jK().jK(pFY.this.cHk);
                pFY.this.jK.jK().cHk(pFY.this.cHk);
                pFY.this.jK.jK().LQ();
                kf kfVarPFY = gbVar.pFY();
                if (kfVarPFY == null) {
                    return;
                }
                kfVarPFY.gb(pFY.this.pFY, pnVar);
                gbVar.gb(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
            public void gb(int i, String str) {
                pFY.this.jK.jK().gb(pFY.this.cHk, i, str, gbVar.pFY(pFY.this));
                if (gbVar.pFY(pFY.this)) {
                    gbVar.gb(pFY.this);
                    return;
                }
                kf kfVarPFY = gbVar.pFY();
                if (kfVarPFY == null) {
                    return;
                }
                kfVarPFY.a_(i);
            }
        });
        return true;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.gq pFY() {
        com.bytedance.sdk.component.adexpress.dynamic.gb.gb gbVar = this.pFY;
        if (gbVar != null) {
            return gbVar.gq();
        }
        return null;
    }

    public pFY(Context context, Db db, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.jK.Ofk ofk, Ofk ofk2, com.bytedance.sdk.component.adexpress.dynamic.cHk.gb gbVar, com.bytedance.sdk.component.adexpress.dynamic.gb.gb gbVar2) {
        this.gb = context;
        this.jK = db;
        this.ax = themeStatusBroadcastReceiver;
        this.gq = ofk2;
        if (gbVar2 != null) {
            this.pFY = gbVar2;
        } else {
            this.pFY = new com.bytedance.sdk.component.adexpress.dynamic.gb.gb(context, themeStatusBroadcastReceiver, z, ofk, db, gbVar);
        }
        this.pFY.gb(this.gq);
        if (ofk instanceof com.bytedance.sdk.component.adexpress.dynamic.jK.Czi) {
            this.cHk = 3;
        } else {
            this.cHk = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ
    public void gb() {
        com.bytedance.sdk.component.adexpress.dynamic.gb.gb gbVar = this.pFY;
        if (gbVar != null) {
            gbVar.pFY();
        }
    }
}
