package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk extends com.bytedance.sdk.component.adexpress.dynamic.gb.gb {
    private final com.bytedance.sdk.component.Ofk.Ofk ax;
    private final com.bytedance.sdk.component.adexpress.pFY.Db gb;
    private final Runnable gq;
    private com.bytedance.sdk.component.adexpress.pFY.Czi pFY;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gb.gb
    public void pFY() {
        super.pFY();
        com.bytedance.sdk.openadsdk.core.pn.ax().removeCallbacks(this.gq);
    }

    public cHk(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.jK.Ofk ofk, com.bytedance.sdk.component.adexpress.pFY.Db db, com.bytedance.sdk.component.adexpress.dynamic.cHk.gb gbVar) {
        super(context, themeStatusBroadcastReceiver, z, ofk, db, gbVar);
        this.ax = new com.bytedance.sdk.component.Ofk.Ofk("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.id.cHk.1
            @Override // java.lang.Runnable
            public void run() {
                cHk.this.gb.ax();
                com.bytedance.sdk.openadsdk.core.pn.ax().post(cHk.this.gq);
            }
        };
        this.gq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.cHk.2
            @Override // java.lang.Runnable
            public void run() {
                if (cHk.this.pFY != null) {
                    cHk chk = cHk.this;
                    cHk.super.gb(chk.pFY);
                }
            }
        };
        this.gb = db;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gb.gb, com.bytedance.sdk.component.adexpress.pFY.gq
    public void gb(com.bytedance.sdk.component.adexpress.pFY.Czi czi) {
        this.pFY = czi;
        UF.pFY(this.ax);
    }
}
