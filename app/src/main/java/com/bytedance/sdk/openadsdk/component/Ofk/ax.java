package com.bytedance.sdk.openadsdk.component.Ofk;

import android.content.Context;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pFY.gb;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax implements gb.InterfaceC0274gb {
    private bwT ax;
    private Context gb;
    private pFY gq;
    private boolean jK = false;
    private FrameLayout pFY;

    public void gb(FrameLayout frameLayout, bwT bwt) {
        this.pFY = frameLayout;
        this.ax = bwt;
        this.gq = new pFY(this.gb, frameLayout, bwt);
    }

    public boolean Czi() {
        pFY pfy = this.gq;
        return pfy != null && pfy.pn();
    }

    public long Db() {
        pFY pfy = this.gq;
        if (pfy != null) {
            return pfy.cHk();
        }
        return 0L;
    }

    public void Is() {
        pFY pfy = this.gq;
        if (pfy != null) {
            pfy.ax();
        }
    }

    public void LQ() {
        pFY pfy = this.gq;
        if (pfy == null) {
            return;
        }
        pfy.gq();
        this.gq = null;
    }

    public void Rct() {
        pFY pfy = this.gq;
        if (pfy == null) {
            return;
        }
        this.gb = null;
        pfy.gq();
        this.gq = null;
    }

    public boolean ax() {
        return this.jK;
    }

    public boolean cHk() {
        pFY pfy = this.gq;
        return (pfy == null || pfy.Is() == null || !this.gq.Is().Czi()) ? false : true;
    }

    public boolean gq() {
        pFY pfy = this.gq;
        return (pfy == null || pfy.Is() == null || !this.gq.Is().pFY()) ? false : true;
    }

    public boolean jK() {
        pFY pfy = this.gq;
        return (pfy == null || pfy.Is() == null || !this.gq.Is().cHk()) ? false : true;
    }

    public long kf() {
        pFY pfy = this.gq;
        if (pfy != null) {
            return pfy.id() + this.gq.Czi();
        }
        return 0L;
    }

    public pFY pFY() {
        return this.gq;
    }

    public long pn() {
        pFY pfy = this.gq;
        if (pfy != null) {
            return pfy.Czi();
        }
        return 0L;
    }

    public ax(Context context) {
        this.gb = context.getApplicationContext();
    }

    public void Ofk() {
        try {
            if (jK()) {
                this.gq.pFY();
            }
        } catch (Throwable th) {
            CJb.ax("TTAppOpenVideoManager", "open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.gb.InterfaceC0274gb
    public long getVideoProgress() {
        return Db();
    }

    public void id() {
        try {
            if (cHk()) {
                Is();
            }
        } catch (Throwable th) {
            CJb.ax("TTAppOpenVideoManager", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public boolean gb() {
        com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(0).pFY(), this.ax);
        pfyGb.pFY(this.ax.yP());
        pfyGb.pFY(this.pFY.getWidth());
        pfyGb.ax(this.pFY.getHeight());
        pfyGb.ax(this.ax.Ii());
        pfyGb.gb(0L);
        pfyGb.gb(true);
        return this.gq.gb(pfyGb);
    }

    public void gb(boolean z) {
        this.jK = z;
    }

    public void gb(ax.gb gbVar) {
        pFY pfy = this.gq;
        if (pfy != null) {
            pfy.gb(gbVar);
        }
    }

    public boolean gb(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.gb gbVar, bwT bwt) {
        gb(frameLayout, bwt);
        gb(gbVar);
        try {
            return gb();
        } catch (Throwable th) {
            CJb.ax("TTAppOpenVideoManager", "open_ad", "ttAppOpenAd playVideo error: " + th.getMessage());
            return false;
        }
    }

    public boolean gb(float f) {
        try {
            pFY pfy = this.gq;
            if (pfy != null) {
                return pfy.gb(f);
            }
        } catch (Throwable th) {
            CJb.ax("TTAppOpenVideoManager", "open_ad", "setPlaybackSpeed error: " + th.getMessage());
        }
        return false;
    }

    public void gb(int i) {
        if (this.gq != null) {
            kf.gb gbVar = new kf.gb();
            gbVar.pFY(Db());
            gbVar.gq(kf());
            gbVar.ax(pn());
            gbVar.ax(i);
            gbVar.gq(this.gq.Ofk());
            gbVar.gb(this.gq.ZMn());
            this.gq.gb(gbVar);
        }
    }
}
