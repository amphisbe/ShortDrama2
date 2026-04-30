package com.bytedance.sdk.openadsdk.gb.pFY;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.Db.pFY.cHk;
import com.bytedance.sdk.openadsdk.core.YM;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.multipro.pFY.gb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY extends Ofk implements ax.InterfaceC0185ax, ax.gq, gb.InterfaceC0349gb {
    private long Db;
    private boolean Is;
    private boolean LQ;
    private ax Ofk;
    private AdSlot Rct;
    private final com.bytedance.sdk.openadsdk.multipro.pFY.gb id;

    public pFY(@NonNull Context context, @NonNull bwT bwt, int i, AdSlot adSlot) {
        super(context, bwt, i, true);
        this.LQ = false;
        this.Is = true;
        this.jK = i;
        this.Rct = adSlot;
        this.id = new com.bytedance.sdk.openadsdk.multipro.pFY.gb();
        gb(this.cHk);
        gb("embeded_ad");
        this.gq.gb(this);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void i_() {
    }

    private void gb(int i) {
        int iPFY = ZMn.gq().pFY(i);
        int iAx = fw.ax(ZMn.gb());
        if (3 == iPFY) {
            this.LQ = false;
            this.Is = false;
        } else {
            if (1 == iPFY && iwK.gq(iAx)) {
                this.LQ = false;
            } else if (2 == iPFY) {
                if (iwK.jK(iAx) || iwK.gq(iAx) || iwK.cHk(iAx)) {
                    this.LQ = false;
                }
            } else if (4 == iPFY) {
                this.LQ = true;
            } else if (5 == iPFY && (iwK.gq(iAx) || iwK.cHk(iAx))) {
            }
            this.Is = true;
        }
        gb gbVar = this.gq;
        if (gbVar != null) {
            gbVar.gb(this.LQ);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pFY.gb.InterfaceC0349gb
    public com.bytedance.sdk.openadsdk.multipro.pFY.gb cHk() {
        return this.id;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void g_() {
        ax axVar = this.Ofk;
        if (axVar != null) {
            axVar.gb(this);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void h_() {
        ax axVar = this.Ofk;
        if (axVar != null) {
            axVar.pFY(this);
        }
    }

    public View jK() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk;
        bwT bwt = this.pFY;
        if (bwt != null && this.ax != null) {
            if (bwT.jK(bwt)) {
                try {
                    chk = new com.bytedance.sdk.openadsdk.core.Db.pFY.cHk(this.ax, this.pFY, this.gb.gb());
                    bwT bwt2 = this.pFY;
                    if (bwt2 != null && bwt2.QU()) {
                        com.bytedance.sdk.openadsdk.core.Rct.cHk chkGb = chk.gb((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        gb gbVar = this.gq;
                        if (gbVar != null) {
                            gbVar.gb(chkGb);
                        }
                    }
                    this.gb.gb(chk.getNativeVideoController());
                    gb gbVar2 = this.gq;
                    if (gbVar2 != null) {
                        gbVar2.gb(chk);
                    }
                    chk.setVideoAdClickListenerTTNativeAd(this);
                    chk.setAdCreativeClickListener(new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.pFY.1
                        @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.gb
                        public void gb(View view, int i) {
                            YM ym = pFY.this.gb;
                            if (ym != null) {
                                ym.gb(view, i);
                            }
                        }
                    });
                    chk.setControllerStatusCallBack(new cHk.pFY() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.pFY.2
                        @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.pFY
                        public void gb(boolean z, long j, long j2, long j3, boolean z2) {
                            pFY.this.id.gb = z;
                            pFY.this.id.jK = j;
                            pFY.this.id.cHk = j2;
                            pFY.this.id.Czi = j3;
                            pFY.this.id.gq = z2;
                        }
                    });
                    chk.setVideoAdLoadListener(this);
                    chk.setVideoAdInteractionListener(this);
                    if (5 == this.jK) {
                        chk.setIsAutoPlay(this.LQ ? this.Rct.isAutoPlay() : this.Is);
                    } else {
                        chk.setIsAutoPlay(this.Is);
                    }
                    chk.gb(ZMn.gq().pFY(String.valueOf(this.cHk)), "feedGetAdView");
                } catch (Exception e) {
                    ApmHelper.reportCustomError("", "getAdView null", e);
                    chk = null;
                }
                if (!bwT.jK(this.pFY) && chk != null && chk.gb(0L, true, false)) {
                    return chk;
                }
                ApmHelper.reportCustomError(this.pFY.ZU() + "," + chk, "getAdView null", new RuntimeException());
            } else {
                chk = null;
                if (!bwT.jK(this.pFY)) {
                }
                ApmHelper.reportCustomError(this.pFY.ZU() + "," + chk, "getAdView null", new RuntimeException());
            }
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void j_() {
        ax axVar = this.Ofk;
        if (axVar != null) {
            axVar.ax(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gb.pFY.Ofk, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        gb gbVar = this.gq;
        if (gbVar != null) {
            gbVar.Rct();
        }
    }

    public pFY(@NonNull Context context, @NonNull bwT bwt, int i, AdSlot adSlot, gb gbVar, YM ym) {
        super(context, bwt, i, false);
        this.LQ = false;
        this.Is = true;
        this.gq = gbVar;
        this.gb = ym;
        this.jK = i;
        this.Rct = adSlot;
        this.id = new com.bytedance.sdk.openadsdk.multipro.pFY.gb();
        gb(this.cHk);
        gb("embeded_ad");
        gbVar.gb(this);
    }

    public void gb(ax axVar) {
        this.Ofk = axVar;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gq
    public void gb(int i, int i2) {
        ax axVar = this.Ofk;
        if (axVar != null) {
            axVar.gb(i, i2);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void gb(long j, long j2) {
        this.Db = j;
    }

    @Override // com.bytedance.sdk.openadsdk.gb.pFY.Ofk
    public void gb(String str) {
        super.gb(str);
    }
}
