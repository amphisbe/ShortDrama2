package com.bytedance.sdk.openadsdk.core.ax;

import android.content.Context;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.Ll1;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Db.pFY.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.id.fw;
import com.bytedance.sdk.openadsdk.core.model.YM;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.Rct;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class id extends com.bytedance.sdk.openadsdk.core.id.gb implements ax.InterfaceC0185ax, ax.gq {
    private CJb Db;
    private String YM;
    private long ZMn;
    private PAGBannerAdWrapperListener fw;
    public boolean gb;
    private com.bytedance.sdk.openadsdk.core.Db.pFY.cHk kf;
    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk pn;

    public static class gb {
        public com.bytedance.sdk.openadsdk.core.jK.gq ax;
        public FrameLayout gb;
        public PAGLogoView gq;
        public com.bytedance.sdk.openadsdk.core.jK.gq jK;
        public Rct pFY;

        private gb() {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void g_() {
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gq
    public void gb(int i, int i2) {
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void h_() {
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void i_() {
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void j_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void jK() {
        fw fwVarGb = pFY.gb(this.Db.getExpectExpressWidth(), this.Db.getExpectExpressHeight());
        if (this.Db.getExpectExpressWidth() <= 0 || this.Db.getExpectExpressHeight() <= 0) {
            int iAx = Lb.ax(this.pFY);
            this.Czi = iAx;
            this.Ofk = Float.valueOf(iAx / fwVarGb.pFY).intValue();
        } else {
            this.Czi = Lb.pFY(this.pFY, this.Db.getExpectExpressWidth());
            this.Ofk = Lb.pFY(this.pFY, this.Db.getExpectExpressHeight());
        }
        int i = this.Czi;
        if (i > 0 && i > Lb.ax(this.pFY)) {
            this.Czi = Lb.ax(this.pFY);
            this.Ofk = Float.valueOf(this.Ofk * (Lb.ax(this.pFY) / this.Czi)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.Czi, this.Ofk);
        }
        layoutParams.width = this.Czi;
        layoutParams.height = this.Ofk;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        gb(fwVarGb);
    }

    private gb pFY(fw fwVar) {
        gb gbVar = new gb();
        gbVar.gb = new FrameLayout(this.pFY);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        gbVar.gb.setLayoutParams(layoutParams);
        gbVar.pFY = new Rct(this.pFY);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        gbVar.pFY.setLayoutParams(layoutParams2);
        gbVar.gb.addView(gbVar.pFY);
        int iPFY = Lb.pFY(this.pFY, 5.0f);
        if (fwVar == null || fwVar.gb != 1) {
            gbVar.ax = com.bytedance.sdk.openadsdk.core.widget.cHk.pFY(getContext());
        } else {
            gbVar.ax = com.bytedance.sdk.openadsdk.core.widget.cHk.gb(getContext());
        }
        gbVar.ax.setId(520093697);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = GravityCompat.END;
        layoutParams3.setMargins(iPFY, iPFY, iPFY, iPFY);
        gbVar.ax.setLayoutParams(layoutParams3);
        gbVar.gb.addView(gbVar.ax);
        gbVar.gq = PAGLogoView.createPAGLogoViewByMaterial(this.pFY, this.ax);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388691;
        layoutParams4.setMargins(iPFY, iPFY, iPFY, iPFY);
        gbVar.gq.setLayoutParams(layoutParams4);
        gbVar.gb.addView(gbVar.gq);
        gbVar.jK = new com.bytedance.sdk.openadsdk.core.jK.gq(this.pFY);
        int iPFY2 = Lb.pFY(this.pFY, 11.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iPFY2, iPFY2);
        layoutParams5.gravity = 8388693;
        layoutParams5.rightMargin = iPFY;
        layoutParams5.bottomMargin = iPFY;
        gbVar.jK.setVisibility(8);
        gbVar.jK.setScaleType(ImageView.ScaleType.FIT_CENTER);
        gbVar.jK.setLayoutParams(layoutParams5);
        gbVar.gb.addView(gbVar.jK);
        return gbVar;
    }

    public long getVideoProgress() {
        return this.ZMn;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.fw = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.YM = str;
    }

    public id(@NonNull Context context) {
        super(context);
        this.gb = true;
        this.pFY = context;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb
    public void gb(View view, int i, YM ym) {
        CJb cJb = this.Db;
        if (cJb != null) {
            cJb.gb(view, i, ym);
            com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.kf;
            if (chk == null || !Ll1.IL1Iii(chk.getNativeVideoController())) {
                return;
            }
            this.kf.getNativeVideoController().iwK();
        }
    }

    public void gb(bwT bwt, CJb cJb, com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk chk) {
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.ax = bwt;
        this.Db = cJb;
        this.pn = chk;
        this.cHk = "banner_ad";
        cJb.addView(this, new ViewGroup.LayoutParams(-2, -2));
        jK();
    }

    private void gb(fw fwVar) {
        View view;
        bwT bwt = this.ax;
        if (bwt != null) {
            int iZU = bwt.ZU();
            gb gbVarPFY = pFY(fwVar);
            if (gbVarPFY == null || (view = gbVarPFY.gb) == null) {
                return;
            }
            addView(view);
            com.bytedance.sdk.openadsdk.core.jK.gq gqVar = gbVarPFY.ax;
            PAGLogoView pAGLogoView = gbVarPFY.gq;
            com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = gbVarPFY.jK;
            if (gqVar2 != null && this.ax.fw()) {
                Lb.gb((View) gqVar2, 0);
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb((int) Lb.gb(ZMn.gb(), 11.0f, true), gqVar2, this.ax);
            }
            com.bytedance.sdk.openadsdk.core.Db.pFY.cHk videoView = getVideoView();
            if (Ll1.IL1Iii(videoView)) {
                this.kf = videoView;
                videoView.setVideoAdLoadListener(this);
                this.kf.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(gqVar, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(gqVar2, friendlyObstructionPurpose));
                this.kf.gb(arrayList);
                this.kf.setAdCreativeClickListener(new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.core.ax.id.1
                    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.gb
                    public void gb(View view2, int i) {
                        if (id.this.fw != null) {
                            id.this.fw.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.id.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/ax/id$2;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_id$2_onClick_7672bf6575625a0d7cbd48a6704d8746(view2);
                    }

                    public void safedk_id$2_onClick_7672bf6575625a0d7cbd48a6704d8746(View p0) {
                        TTWebsiteActivity.gb(((com.bytedance.sdk.openadsdk.core.id.gb) id.this).pFY, ((com.bytedance.sdk.openadsdk.core.id.gb) id.this).ax, ((com.bytedance.sdk.openadsdk.core.id.gb) id.this).cHk);
                    }
                });
            }
            if (gqVar != null) {
                gqVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.id.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/ax/id$3;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_id$3_onClick_c6c0a7e31a31a8d2ed27cae9a9fef52c(view2);
                    }

                    public void safedk_id$3_onClick_c6c0a7e31a31a8d2ed27cae9a9fef52c(View p0) {
                        id.this.gb();
                    }
                });
                CJb cJb = this.Db;
                if (cJb != null) {
                    if (cJb.getClickListener() != null) {
                        this.Db.getClickListener().pFY(gqVar);
                    }
                    if (this.Db.getClickCreativeListener() != null) {
                        this.Db.getClickCreativeListener().pFY(gqVar);
                    }
                }
            }
            Rct rct = gbVarPFY.pFY;
            bwT bwt2 = this.ax;
            if (bwt2 != null && bwt2.tEL() != null && rct != null) {
                int iIs = this.ax.tEL().Is();
                float fRct = this.ax.tEL().Rct();
                if (iIs > 0 && fRct > 0.0f) {
                    rct.setRatio(iIs / fRct);
                } else if (iZU == 15) {
                    rct.setRatio(0.5625f);
                } else if (iZU == 5) {
                    rct.setRatio(1.7777778f);
                } else {
                    rct.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && rct != null) {
                rct.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            gb((View) videoView, true);
            gb((View) this, true);
            gb(rct);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb
    public void gb() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.jK;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.ax.ax axVar = this.gq;
        if (axVar != null) {
            axVar.gb();
        } else {
            TTDelegateActivity.gb(this.ax, this.YM);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void gb(long j, long j2) {
        this.ZMn = j;
    }
}
