package com.bytedance.sdk.openadsdk.component.reward.pFY;

import android.app.Activity;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.fw;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Czi extends pFY {
    private ViewGroup YM;
    private com.bytedance.sdk.openadsdk.component.reward.view.Czi ZMn;
    private String fw;
    private final int kf;

    private void gb(ImageView imageView) {
        List<fw> listLbW;
        fw fwVar;
        bwT bwt = this.pFY;
        if (bwt == null || (listLbW = bwt.lbW()) == null || listLbW.size() <= 0 || (fwVar = listLbW.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.id.gq.gb(listLbW.get(0)).ax(1).gb(com.bytedance.sdk.openadsdk.id.ax.gb(this.pFY, fwVar.gb(), imageView));
    }

    private boolean MW() {
        bwT bwt = this.pFY;
        return bwt != null && bwt.sF() == 2;
    }

    private void OR() {
        FrameLayout frameLayout = new FrameLayout(this.gb.Lb);
        this.YM = frameLayout;
        frameLayout.setId(YM.tEL);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.YM.setLayoutParams(layoutParams);
        View viewIs = this.gb.Xia.Is();
        if (viewIs != null) {
            layoutParams.bottomMargin = viewIs.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.Czi czi = new com.bytedance.sdk.openadsdk.component.reward.view.Czi(this.gb.Lb);
        this.ZMn = czi;
        czi.setId(YM.SJ);
        FrameLayout.LayoutParams layoutParams2 = this.gb.pFY.Rnz() == 1 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.ZMn.setLayoutParams(layoutParams2);
        this.YM.addView(this.ZMn);
        pst();
    }

    private void oD() {
        fw fwVar;
        List<fw> listLbW = this.pFY.lbW();
        if (listLbW == null || listLbW.size() <= 0 || (fwVar = listLbW.get(0)) == null) {
            return;
        }
        try {
            int iPFY = fwVar.pFY();
            int iAx = fwVar.ax();
            if (iPFY != 0 && iAx != 0) {
                this.ZMn.setRatio(iPFY / iAx);
                return;
            }
            int i = this.kf;
            if (i == 33) {
                this.ZMn.setRatio(1.0f);
            } else if (i == 3) {
                this.ZMn.setRatio(1.91f);
            } else {
                this.ZMn.setRatio(0.56f);
            }
        } catch (Exception e) {
            CJb.ax("TTAD.RFTI", e.getMessage());
        }
    }

    private void pFY(bwT bwt) {
        if (bwt == null || this.ZMn == null) {
            return;
        }
        oD();
        gb((ImageView) this.ZMn);
    }

    private void pst() {
        if (this.YM == null) {
            return;
        }
        gb((View) this.ZMn);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void Czi() {
        if (com.bytedance.sdk.openadsdk.core.model.CJb.pFY(this.pFY)) {
            this.cHk.pFY(8);
        }
        this.Ofk.ax(false);
        this.Ofk.gq(false);
        if (this.pFY.sF() == 2) {
            this.Ofk.gb(false);
            this.cHk.cHk(8);
            return;
        }
        this.Ofk.gb(this.pFY.EIm());
        if (this.gb.wQM) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            int iUF = (int) (gbVar.bwT.UF() * 1000.0d);
            gbVar.id = iUF;
            messageObtain.arg1 = iUF;
            this.gb.jnv.sendMessage(messageObtain);
        }
    }

    public Czi(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        super(gbVar);
        this.fw = "fullscreen_interstitial_ad";
        this.kf = this.pFY.ZU();
    }

    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk ax(bwT bwt) {
        if (bwt.Kq() == 4) {
            return new com.bytedance.sdk.openadsdk.BPf.gb.gb.gq(ZMn.gb(), this.fw);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public boolean cHk() {
        return MW();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public boolean jK() {
        if (!MW() && !ixo.Czi(this.pFY)) {
            return false;
        }
        return true;
    }

    public void gb(View view) {
        if (view == null || this.gb.Lb == null || this.pFY == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.pFY.pFY gbVar = this.Rct;
        if (gbVar == null) {
            Activity activity = this.gb.Lb;
            bwT bwt = this.pFY;
            String str = this.fw;
            gbVar = new com.bytedance.sdk.openadsdk.core.pFY.gb(activity, bwt, str, iwK.gb(str));
            gbVar.gb(ax(this.pFY));
            HashMap map = new HashMap();
            if (ixo.ZMn(this.pFY)) {
                map.put("click_scence", 3);
            } else {
                map.put("click_scence", 1);
            }
            gbVar.gb(map);
        }
        Activity activity2 = this.gb.Lb;
        if (activity2 != null) {
            gbVar.gb(activity2);
        }
        view.setOnTouchListener(gbVar);
        view.setOnClickListener(gbVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void gb(FrameLayout frameLayout) {
        try {
            OR();
            pFY(this.pFY);
            frameLayout.addView(this.YM);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void gb(com.bytedance.sdk.openadsdk.component.reward.view.id idVar) {
        if (com.bytedance.sdk.openadsdk.core.model.CJb.pFY(this.pFY)) {
            gq.gb(idVar, this.pFY);
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            gbVar.Kj.gb((long) (gbVar.bwT.UF() * 1000.0d));
        } else {
            if (!com.bytedance.sdk.openadsdk.core.model.CJb.gq(this.pFY) && !com.bytedance.sdk.openadsdk.core.model.CJb.jK(this.pFY)) {
                super.gb(idVar);
                return;
            }
            gq.pFY(idVar, this.pFY);
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
            gbVar2.Kj.gb((long) (gbVar2.bwT.UF() * 1000.0d));
        }
    }

    public static boolean gb(bwT bwt) {
        return !bwT.jK(bwt) && bwt.wIH() == 100.0f;
    }
}
