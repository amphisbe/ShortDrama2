package com.bytedance.sdk.openadsdk.core.gb;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.ZMn.ax;
import com.bytedance.sdk.openadsdk.ZMn.gq;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.vungle.ads.internal.Constants;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb implements ED.gb {
    private final boolean ax;
    private final ED.gb gb;
    private final AdSlot pFY;

    @Override // com.bytedance.sdk.openadsdk.core.ED.gb
    public void gb(final int i, final String str) {
        AdSlot adSlot;
        if (this.gb != null) {
            if (UF.cHk() || !((adSlot = this.pFY) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.eo.gb.gb("getads_callback_async", 0) != 1)) {
                this.gb.gb(i, str);
            } else {
                UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.gb.gb.1
                    @Override // java.lang.Runnable
                    public void run() {
                        gb.this.gb.gb(i, str);
                    }
                });
            }
            if (!this.ax || this.pFY == null) {
                return;
            }
            ax.ax(new gq() { // from class: com.bytedance.sdk.openadsdk.core.gb.gb.2
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar.pFY(Constants.LOAD_AD);
                    gbVar.ax(gb.this.pFY.getCodeId());
                    gbVar.gq(iwK.ax(gb.this.pFY.getDurationSlotType()));
                    gbVar.gb(BuildConfig.VERSION_NAME);
                    gbVar.Czi(iwK.gb(gb.this.pFY).toString());
                    return gbVar;
                }
            });
        }
    }

    public gb(ED.gb gbVar, AdSlot adSlot, boolean z) {
        this.gb = gbVar;
        this.pFY = adSlot;
        this.ax = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED.gb
    public void gb(final com.bytedance.sdk.openadsdk.core.model.gb gbVar, final com.bytedance.sdk.openadsdk.core.model.ax axVar) {
        AdSlot adSlot;
        if (this.gb != null) {
            if (!UF.cHk() && ((adSlot = this.pFY) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.eo.gb.gb("getads_callback_async", 0) != 1)) {
                UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.gb.gb.3
                    @Override // java.lang.Runnable
                    public void run() {
                        gb.this.gb.gb(gbVar, axVar);
                    }
                });
            } else {
                this.gb.gb(gbVar, axVar);
            }
            if (!this.ax || this.pFY == null) {
                return;
            }
            ax.pFY(new gq() { // from class: com.bytedance.sdk.openadsdk.core.gb.gb.4
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar2.pFY(Constants.LOAD_AD);
                    gbVar2.ax(gb.this.pFY.getCodeId());
                    gbVar2.gq(iwK.ax(gb.this.pFY.getDurationSlotType()));
                    gbVar2.gb(BuildConfig.VERSION_NAME);
                    gbVar2.Czi(iwK.gb(gb.this.pFY).toString());
                    return gbVar2;
                }
            });
        }
    }
}
