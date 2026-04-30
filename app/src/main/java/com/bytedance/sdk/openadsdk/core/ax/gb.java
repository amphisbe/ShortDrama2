package com.bytedance.sdk.openadsdk.core.ax;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Czi;
import com.bytedance.sdk.openadsdk.core.ax.Czi;
import com.bytedance.sdk.openadsdk.core.id.BPf;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pFY.pFY;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Dy;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    private long BPf;
    private CJb Is;
    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk LQ;
    private final boolean Ofk;
    private Czi Rct;
    private final Context cHk;
    protected gq gb;
    private bwT gq;
    private boolean id;
    private PAGBannerAdWrapperListener jK;
    protected AdSlot pFY;
    private boolean pn;
    private String ax = "banner_ad";
    private long Czi = 0;
    private final AtomicBoolean Db = new AtomicBoolean(false);
    private final int kf = 1;
    private final int YM = 0;
    private int ZMn = -1;
    private final View.OnAttachStateChangeListener fw = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (gb.this.ZMn == 0 || gb.this.id) {
                return;
            }
            gb gbVar = gb.this;
            gbVar.gb(gbVar.gb.getCurView(), gb.this.gq);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (gb.this.pn) {
                gb.this.ZMn = 0;
            } else {
                gb.this.cHk();
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ax.gb$gb, reason: collision with other inner class name */
    public static class C0267gb extends com.bytedance.sdk.component.Ofk.Ofk {
        WeakReference<gb> ax;
        boolean gb;
        bwT pFY;

        public C0267gb(boolean z, bwT bwt, gb gbVar) {
            super("ReportWindowFocusChangedAdShow");
            this.gb = z;
            this.pFY = bwt;
            this.ax = new WeakReference<>(gbVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<gb> weakReference = this.ax;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.ax.get().pFY(this.gb, this.pFY);
        }
    }

    private Czi.gb Is() {
        return new Czi.gb() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.7
            @Override // com.bytedance.sdk.openadsdk.core.ax.Czi.gb
            public void gb() {
                int width = gb.this.Is.getWidth();
                int height = gb.this.Is.getHeight();
                View viewGb = gb(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                gb.this.Is.ED();
                gb.this.Is.removeAllViews();
                gb.this.Is.addView(viewGb, new ViewGroup.LayoutParams(width, height));
                gb.this.Is.setClickCreativeListener(null);
                gb.this.Is.setClickListener(null);
                if (gb.this.jK != null) {
                    gb.this.jK.onAdDismissed();
                }
                gb.this.id = true;
            }

            private View gb(boolean z) {
                com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(gb.this.cHk);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                axVar.setBackgroundColor(-1);
                axVar.setLayoutParams(layoutParams);
                View view = new View(gb.this.cHk);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                axVar.addView(view, layoutParams2);
                com.bytedance.sdk.openadsdk.core.jK.ax axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(gb.this.cHk);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z) {
                    axVar2.setBackground(com.bytedance.sdk.component.utils.bwT.ax(gb.this.cHk, "tt_ad_closed_background_300_250"));
                } else {
                    axVar2.setBackground(com.bytedance.sdk.component.utils.bwT.ax(gb.this.cHk, "tt_ad_closed_background_320_50"));
                }
                axVar.addView(axVar2, layoutParams3);
                PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(gb.this.cHk, gb.this.gq);
                pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z) {
                    int iPFY = Lb.pFY(gb.this.cHk, 16.0f);
                    layoutParams4.width = Lb.pFY(gb.this.cHk, 77.0f);
                    layoutParams4.height = Lb.pFY(gb.this.cHk, 14.0f);
                    layoutParams4.leftMargin = iPFY;
                    layoutParams4.topMargin = iPFY;
                } else {
                    int iPFY2 = Lb.pFY(gb.this.cHk, 8.0f);
                    layoutParams4.width = Lb.pFY(gb.this.cHk, 45.0f);
                    layoutParams4.height = Lb.pFY(gb.this.cHk, 8.18f);
                    layoutParams4.leftMargin = iPFY2;
                    layoutParams4.topMargin = iPFY2;
                }
                axVar2.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams4);
                com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(gb.this.cHk);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                ofk.setAlpha(0.5f);
                ofk.setLines(1);
                ofk.setText(com.bytedance.sdk.component.utils.bwT.gb(gb.this.cHk, "tt_ad_is_closed"));
                if (z) {
                    ofk.setTextSize(18.0f);
                } else {
                    ofk.setTextSize(12.0f);
                }
                axVar2.addView(ofk, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.7.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/ax/gb$7$1;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_gb$7$1_onClick_45376ef757c5384bcd375ad0dff3bd91(view2);
                    }

                    public void safedk_gb$7$1_onClick_45376ef757c5384bcd375ad0dff3bd91(View p0) {
                        TTWebsiteActivity.gb(gb.this.cHk, gb.this.gq, gb.this.ax);
                    }
                };
                pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(onClickListener);
                ofk.setOnClickListener(onClickListener);
                return axVar;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LQ() {
        Rct();
    }

    private void Rct() {
        this.gq.gb(SystemClock.elapsedRealtime());
        this.gb.jK();
    }

    public void Czi() {
        if (this.gb != null) {
            try {
                cHk();
                this.gb.removeOnAttachStateChangeListener(this.fw);
            } catch (Throwable unused) {
            }
        }
    }

    public void Ofk() {
        gq gqVar = this.gb;
        if (gqVar instanceof ax) {
            ((ax) gqVar).pFY();
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.pFY.gb ax() {
        gq gqVar = this.gb;
        if (gqVar instanceof ax) {
            return ((ax) gqVar).getVideoModel();
        }
        return null;
    }

    public void cHk() {
        this.ZMn = 1;
        this.gb.gq();
    }

    public void gq() {
        pFY(this.gq);
        this.Czi = 0L;
    }

    public void id() {
        gq gqVar = this.gb;
        if (gqVar instanceof ax) {
            ((ax) gqVar).gb();
        }
    }

    public void jK() {
        this.Czi = System.currentTimeMillis();
    }

    public gb(Context context, bwT bwt, AdSlot adSlot, Czi czi, boolean z) {
        this.pn = false;
        this.cHk = context;
        this.gq = bwt;
        this.pFY = adSlot;
        this.Rct = czi;
        this.pn = z;
        gb(context, bwt, adSlot);
        this.Ofk = false;
        this.id = false;
    }

    public boolean pFY() {
        return this.gb instanceof ax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(boolean z, bwT bwt) {
        try {
            if (z) {
                this.Czi = System.currentTimeMillis();
            } else {
                if (this.Czi <= 0 || this.Is == null) {
                    return;
                }
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.Czi);
                this.Czi = 0L;
                com.bytedance.sdk.openadsdk.gq.ax.gb(strValueOf, bwt, this.ax, this.Is.getAdShowTime());
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void gb(int i) {
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.setCurrentIndex(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(bwT bwt) {
        if (this.Czi <= 0 || bwt == null) {
            return;
        }
        try {
            if (this.Is != null) {
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.Czi);
                this.Czi = 0L;
                com.bytedance.sdk.openadsdk.gq.ax.gb(strValueOf, bwt, this.ax, this.Is.getAdShowTime());
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void gb(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        Ofk ofk = new Ofk(pAGBannerAdInteractionCallback);
        this.jK = ofk;
        this.gb.setExpressInteractionListener(ofk);
    }

    public void gb(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        Ofk ofk = new Ofk(pAGBannerAdInteractionListener);
        this.jK = ofk;
        this.gb.setExpressInteractionListener(ofk);
    }

    public View gb() {
        com.bytedance.sdk.openadsdk.utils.pFY.gb(this.gq);
        IPMiBroadcastReceiver.gb(this.cHk, this.gq);
        return this.gb;
    }

    private void gb(Context context, bwT bwt, AdSlot adSlot) {
        if (bwt.hZZ() != null) {
            ax axVar = new ax(context, bwt, adSlot, this.pn);
            this.gb = axVar;
            axVar.addOnAttachStateChangeListener(this.fw);
        } else {
            gq gqVar = new gq(context, bwt, adSlot, this.pn);
            this.gb = gqVar;
            gqVar.addOnAttachStateChangeListener(this.fw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(boolean z, bwT bwt) {
        if (z && this.gq.zDC() && !this.gq.ED()) {
            this.gq.cHk(true);
            bwT bwt2 = this.gq;
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt2, this.ax, bwt2.IrV());
        }
        UF.pFY(new C0267gb(z, bwt, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(View view, CJb cJb, bwT bwt, String str, Czi.gb gbVar) {
        com.bytedance.sdk.openadsdk.core.id.pFY().gb(str, gbVar);
        this.Czi = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            if (cJb != null) {
                jSONObject.put("dynamic_show_type", cJb.getDynamicShowType());
                cJb.gb(jSONObject, bwt);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.ax, jSONObject);
            com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(bwt);
        } catch (JSONException unused2) {
            com.bytedance.sdk.component.utils.CJb.ax("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.jK;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, bwt.Kq());
        }
        if (bwt.PQ()) {
            iwK.gb(bwt, view);
        }
    }

    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk gb(bwT bwt) {
        if (bwt.Kq() == 4) {
            return com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(this.cHk, this.ax);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(@NonNull final CJb cJb, @NonNull final bwT bwt) {
        gb gbVar;
        bwT bwt2;
        final CJb cJb2;
        com.bytedance.sdk.openadsdk.core.Czi czi;
        if (cJb == null || bwt == null) {
            return;
        }
        this.gq = bwt;
        this.LQ = gb(bwt);
        this.Is = cJb;
        final String strGb = lw.gb();
        final Czi.gb gbVarIs = Is();
        cJb.setClosedListenerKey(strGb);
        cJb.setBannerClickClosedListener(gbVarIs);
        cJb.setBackupListener(new com.bytedance.sdk.component.adexpress.pFY.ax() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.2
            @Override // com.bytedance.sdk.component.adexpress.pFY.ax
            public boolean gb(ViewGroup viewGroup, int i) {
                try {
                    cJb.CJb();
                    if (!gb.this.gq.QU()) {
                        pFY pfy = new pFY(cJb.getContext());
                        pfy.setClosedListenerKey(strGb);
                        pfy.gb(gb.this.gq, cJb, gb.this.LQ);
                        pfy.setAdInteractionListener(gb.this.jK);
                        return true;
                    }
                    id idVar = new id(cJb.getContext());
                    idVar.setClosedListenerKey(strGb);
                    idVar.gb(gb.this.gq, cJb, gb.this.LQ);
                    idVar.setAdInteractionListener(gb.this.jK);
                    cJb.setVastVideoHelper(idVar);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (!this.Ofk) {
            com.bytedance.sdk.openadsdk.core.Czi cziGb = gb(cJb);
            if (cziGb == null) {
                cziGb = new com.bytedance.sdk.openadsdk.core.Czi(this.cHk, cJb, this.Rct.gb());
                cJb.addView(cziGb);
            }
            cziGb.setAdType(1);
            cJb2 = cJb;
            cziGb.setCallback(new Czi.gb() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.3
                @Override // com.bytedance.sdk.openadsdk.core.Czi.gb
                public void gb(boolean z) {
                    gb.this.gb(z, bwt);
                }

                @Override // com.bytedance.sdk.openadsdk.core.Czi.gb
                public void gb() {
                    if (gb.this.ZMn != 0) {
                        gb.this.LQ();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.Czi.gb
                public void pFY() {
                    gb gbVar2 = gb.this;
                    gbVar2.pFY(gbVar2.gq);
                }

                @Override // com.bytedance.sdk.openadsdk.core.Czi.gb
                public void gb(View view) {
                    if (gb.this.Db.compareAndSet(false, true)) {
                        gb.this.gb(view, cJb2, bwt, strGb, gbVarIs);
                    }
                    gq gqVar = gb.this.gb;
                    if (gqVar == null || gqVar.getCurView() == null) {
                        return;
                    }
                    gb.this.gb.getCurView().LQ();
                    gb.this.gb.getCurView().fw();
                    gb.this.gb.setIsShow(true);
                }
            });
            czi = cziGb;
            gbVar = this;
            bwt2 = bwt;
        } else {
            boolean zGb = this.Rct.gb();
            Dy.pFY pfy = new Dy.pFY() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.4
                @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
                public void gb(boolean z) {
                    gb.this.gb(z, bwt);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
                public void gb() {
                    if (gb.this.ZMn != 0) {
                        gb.this.LQ();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
                public void pFY() {
                    gb gbVar2 = gb.this;
                    gbVar2.pFY(gbVar2.gq);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
                public void gb(View view, boolean z) {
                    if (!z) {
                        com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(gb.this.gq, 8);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(gb.this.gq, 4);
                    if (gb.this.Db.compareAndSet(false, true)) {
                        gb.this.gb(view, cJb, bwt, strGb, gbVarIs);
                    }
                    gq gqVar = gb.this.gb;
                    if (gqVar == null || gqVar.getCurView() == null) {
                        return;
                    }
                    gb.this.gb.getCurView().LQ();
                    gb.this.gb.getCurView().fw();
                    gb.this.gb.setIsShow(true);
                }
            };
            gbVar = this;
            bwt2 = bwt;
            Dy.gb(cJb, true, 1, zGb, pfy, null);
            cJb2 = cJb;
            czi = null;
        }
        Context contextGb = com.bytedance.sdk.component.utils.pFY.gb(cJb2);
        if (contextGb == null) {
            contextGb = gbVar.cHk;
        }
        com.bytedance.sdk.openadsdk.core.id.id idVar = new com.bytedance.sdk.openadsdk.core.id.id(contextGb, bwt2, gbVar.ax, 2);
        idVar.gb(cJb2);
        idVar.gb(this);
        idVar.gb(gbVar.LQ);
        idVar.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.5
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view, int i) {
                if (gb.this.jK != null) {
                    gb.this.jK.onAdClicked();
                }
            }
        });
        cJb2.setClickListener(idVar);
        com.bytedance.sdk.openadsdk.core.id.Ofk ofk = new com.bytedance.sdk.openadsdk.core.id.Ofk(gbVar.cHk, bwt2, gbVar.ax, 2);
        ofk.gb((View) cJb2);
        ofk.gb(this);
        ofk.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.6
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view, int i) {
                if (gb.this.jK != null) {
                    gb.this.jK.onAdClicked();
                }
            }
        });
        CJb cJb3 = gbVar.Is;
        if (cJb3 instanceof BPf) {
            ofk.gb(((BPf) cJb3).getVideoController());
        }
        ofk.gb(gbVar.LQ);
        cJb2.setClickCreativeListener(ofk);
        if (gbVar.Ofk) {
            return;
        }
        czi.setNeedCheckingShow(true);
    }

    private com.bytedance.sdk.openadsdk.core.Czi gb(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.Czi) {
                    return (com.bytedance.sdk.openadsdk.core.Czi) childAt;
                }
            } catch (Exception unused) {
            }
            return null;
        }
        return null;
    }

    public void gb(final com.bytedance.sdk.openadsdk.gb.gb.pFY pfy) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.BPf > 500) {
            this.BPf = jCurrentTimeMillis;
            gq gqVar = this.gb;
            if (gqVar instanceof ax) {
                gqVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ax.gb.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ((ax) gb.this.gb).gb(pfy);
                    }
                }, 500L);
            }
        }
    }
}
