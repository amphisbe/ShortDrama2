package com.bytedance.sdk.openadsdk.core.id;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.UF;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class eo extends com.bytedance.sdk.component.adexpress.pFY.gb<gb> {
    private final View ax;
    private final com.bytedance.sdk.component.adexpress.pFY.Db cHk;
    AtomicBoolean gb = new AtomicBoolean(false);
    private com.bytedance.sdk.component.adexpress.pFY.ax gq;
    private com.bytedance.sdk.component.adexpress.pFY.Czi jK;
    private gb pFY;

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY() {
        if (this.gb.get()) {
            return;
        }
        com.bytedance.sdk.component.adexpress.pFY.ax axVar = this.gq;
        if (axVar == null || !axVar.gb((CJb) this.ax, 0)) {
            this.jK.gb(107, "backup false");
            return;
        }
        this.cHk.jK().Czi();
        gb gbVar = (gb) this.ax.findViewWithTag("tt_express_backup_fl_tag_26");
        this.pFY = gbVar;
        if (gbVar == null) {
            this.jK.gb(107, "backupview is null");
            return;
        }
        com.bytedance.sdk.component.adexpress.pFY.pn pnVar = new com.bytedance.sdk.component.adexpress.pFY.pn();
        gb gbVar2 = this.pFY;
        float realWidth = gbVar2 == null ? 0.0f : gbVar2.getRealWidth();
        gb gbVar3 = this.pFY;
        float realHeight = gbVar3 != null ? gbVar3.getRealHeight() : 0.0f;
        pnVar.gb(true);
        pnVar.gb(realWidth);
        pnVar.pFY(realHeight);
        this.jK.gb(this.pFY, pnVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    public void gb(com.bytedance.sdk.component.adexpress.pFY.Czi czi) {
        this.jK = czi;
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.eo.1
            @Override // java.lang.Runnable
            public void run() {
                eo.this.pFY();
            }
        });
    }

    public eo(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.component.adexpress.pFY.Db db) {
        this.ax = view;
        this.cHk = db;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public gb jK() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gb
    public void gb(com.bytedance.sdk.component.adexpress.pFY.ax axVar) {
        this.gq = axVar;
    }
}
