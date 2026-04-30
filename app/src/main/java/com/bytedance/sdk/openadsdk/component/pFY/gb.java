package com.bytedance.sdk.openadsdk.component.pFY;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.cHk;
import com.bytedance.sdk.openadsdk.core.CJb;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.Ofk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.eo;
import com.bytedance.sdk.openadsdk.core.model.ax;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.lK;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Xia;
import com.bytedance.sdk.openadsdk.utils.pFY;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    private static volatile gb gb;
    private final ED pFY = ZMn.ax();

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private gb() {
    }

    public void gb(final Context context, final AdSlot adSlot, final cHk chk) {
        final Xia xiaPFY = Xia.pFY();
        if (pFY.gb()) {
            this.pFY.gb(adSlot, new lK(), 5, (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.component.pFY.gb.1
                @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(int i, String str) {
                    chk.onError(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, ax axVar) {
                    gb.this.gb(gbVar, axVar, context, adSlot, chk, xiaPFY);
                }
            });
        } else {
            this.pFY.gb(adSlot, new lK(), 5, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.component.pFY.gb.2
                @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(int i, String str) {
                    chk.onError(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, ax axVar) {
                    gb.this.gb(gbVar, axVar, context, adSlot, chk, xiaPFY);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, ax axVar, Context context, AdSlot adSlot, cHk chk, Xia xia) {
        if (gbVar.gq() != null && !gbVar.gq().isEmpty()) {
            List<bwT> listGq = gbVar.gq();
            ArrayList arrayList = new ArrayList(listGq.size());
            for (bwT bwt : listGq) {
                if (bwT.jK(bwt) || (bwt != null && bwt.jiY())) {
                    PAGNativeAd pAGNativeAdGb = gb(context, bwt, adSlot);
                    if (chk instanceof PAGNativeAdLoadListener) {
                        arrayList.add(pAGNativeAdGb);
                    }
                }
                if (bwT.jK(bwt) && bwt.hZZ() != null && bwt.hZZ().Is() != null) {
                    if (ZMn.gq().gq(String.valueOf(bwt.ItR())) && ZMn.gq().Bn()) {
                        if (bwt.hZZ() != null) {
                            bwt.hZZ().cHk(1);
                        }
                        if (bwt.hXt() != null) {
                            bwt.hXt().cHk(1);
                        }
                        com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(bwt.Wa()).ax(), bwt);
                        pfyGb.gb("material_meta", bwt);
                        pfyGb.gb("ad_slot", adSlot);
                        com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, null);
                    }
                    IPMiBroadcastReceiver.gb(context, bwt);
                }
            }
            boolean z = chk instanceof PAGNativeAdLoadListener;
            if (z && !arrayList.isEmpty()) {
                if (adSlot != null && !TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.kf.ax.gb(listGq.get(0), xia.gq());
                }
                if (z) {
                    ((PAGNativeAdLoadListener) chk).onAdLoaded(arrayList.get(0));
                }
                if (axVar.jK() == null || axVar.jK().isEmpty()) {
                    return;
                }
                axVar.ax(4);
                ax.gb(axVar);
                return;
            }
            chk.onError(-4, Ofk.gb(-4));
            axVar.gb(-4);
            axVar.ax(4);
            ax.gb(axVar);
            return;
        }
        chk.onError(-3, Ofk.gb(-3));
        axVar.gb(-3);
        axVar.ax(4);
        ax.gb(axVar);
    }

    private PAGNativeAd gb(Context context, bwT bwt, AdSlot adSlot) {
        if (bwt.sF() != 2) {
            return new com.bytedance.sdk.openadsdk.gb.pFY.pFY(context, bwt, 5, adSlot);
        }
        if (bwt.hZZ() != null) {
            return new com.bytedance.sdk.openadsdk.gb.pFY.gb.pFY(context, bwt, adSlot);
        }
        return new com.bytedance.sdk.openadsdk.gb.pFY.gb.ax(context, bwt, adSlot);
    }
}
