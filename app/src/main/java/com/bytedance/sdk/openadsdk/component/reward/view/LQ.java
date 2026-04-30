package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.kf;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LQ {
    private final bwT Czi;
    private boolean Is;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb LQ;
    private final String Ofk;
    private final Activity cHk;
    com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk gb;
    private gq id;
    Handler pFY;
    boolean ax = false;
    boolean gq = false;
    boolean jK = false;

    public void gb(AdSlot adSlot, CJb cJb) {
        if (this.jK) {
            return;
        }
        this.jK = true;
        gq gqVar = new gq(this.LQ, adSlot, this.Ofk);
        this.id = gqVar;
        cJb.gb(gqVar, gqVar.getVideoFrameLayout());
    }

    public FrameLayout pFY() {
        gq gqVar = this.id;
        if (gqVar == null) {
            return null;
        }
        FrameLayout videoFrameLayout = gqVar.getVideoFrameLayout();
        if (this.id.eo()) {
            pn();
        }
        return videoFrameLayout;
    }

    public void Czi() {
        gq gqVar = this.id;
        if (gqVar != null) {
            gqVar.LQ();
        }
    }

    public void Db() {
        gq gqVar = this.id;
        if (gqVar == null) {
            return;
        }
        gqVar.BPf();
        this.id.LQ();
    }

    public boolean Is() {
        gq gqVar = this.id;
        if (gqVar != null) {
            return gqVar.ixo instanceof com.bytedance.sdk.component.adexpress.jK.gb;
        }
        return false;
    }

    public int LQ() {
        gq gqVar = this.id;
        if (gqVar != null) {
            return gqVar.getDynamicShowType();
        }
        return 0;
    }

    public void Ofk() {
        gq gqVar = this.id;
        if (gqVar != null) {
            gqVar.Is();
        }
    }

    public void Rct() {
        gq gqVar = this.id;
        if (gqVar == null) {
            return;
        }
        gqVar.fw();
    }

    public boolean ax() {
        return this.ax;
    }

    public void cHk() {
        if (this.Is) {
            return;
        }
        this.Is = true;
        gq gqVar = this.id;
        if (gqVar != null) {
            gqVar.Rct();
        }
        Handler handler = this.pFY;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public boolean gq() {
        return this.gq;
    }

    public boolean id() {
        gq gqVar = this.id;
        if (gqVar == null) {
            return false;
        }
        return gqVar.eo();
    }

    public Handler jK() {
        if (this.pFY == null) {
            this.pFY = new Handler(Looper.getMainLooper());
        }
        return this.pFY;
    }

    public void pn() {
        if (bwT.jK(this.Czi) && this.Czi.fOT() == 3 && this.Czi.gX() == 0) {
            try {
                if (this.Czi.Rnz() == 1) {
                    int iPFY = Lb.pFY(ZMn.gb(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.id.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = iPFY;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public LQ(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.LQ = gbVar;
        this.cHk = gbVar.Lb;
        this.Czi = gbVar.pFY;
        this.Ofk = gbVar.jK;
    }

    public gq gb() {
        return this.id;
    }

    public void pFY(boolean z) {
        this.gq = z;
    }

    public void gb(boolean z) {
        this.ax = z;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.id.id idVar, com.bytedance.sdk.openadsdk.core.id.Ofk ofk) {
        bwT bwt;
        if (this.id == null || (bwt = this.Czi) == null) {
            return;
        }
        this.gb = gb(bwt);
        idVar.gb(this.id);
        idVar.gb(this.gb);
        this.id.setClickListener(idVar);
        ofk.gb((View) this.id);
        ofk.gb(this.gb);
        this.id.setClickCreativeListener(ofk);
    }

    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk gb(bwT bwt) {
        if (bwt.Kq() == 4) {
            return com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(this.cHk, this.Ofk);
        }
        return null;
    }

    public void gb(kf kfVar) {
        gq gqVar = this.id;
        if (gqVar == null) {
            return;
        }
        gqVar.setExpressVideoListenerProxy(kfVar);
    }

    public void gb(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        gq gqVar = this.id;
        if (gqVar == null) {
            return;
        }
        gqVar.setExpressInteractionListener(pAGExpressAdWrapperListener);
    }

    public JSONObject gb(JSONObject jSONObject) {
        gq gqVar = this.id;
        if (gqVar != null) {
            return gqVar.gb(jSONObject, this.LQ.pFY);
        }
        return null;
    }

    public void gb(int i, boolean z) {
        gq gqVar = this.id;
        if (gqVar != null) {
            gqVar.gb(i, z, false);
        }
    }

    public void gb(int i, String str) {
        gq gqVar = this.id;
        if (gqVar != null) {
            gqVar.pFY(i, str);
        }
    }
}
