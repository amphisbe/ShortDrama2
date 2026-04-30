package com.bytedance.sdk.openadsdk.core.id;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.OR;
import com.bytedance.sdk.openadsdk.core.id.jK;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ax {
    private int Czi;
    private ScheduledFuture<?> Ofk;
    private gb ax;
    private int cHk;
    com.bytedance.sdk.openadsdk.core.model.bwT gb;
    private com.bytedance.sdk.component.adexpress.pFY.kf gq;
    private int id;
    private CJb jK;
    private final Context pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.id.ax$ax, reason: collision with other inner class name */
    public interface InterfaceC0272ax {
        void gb();

        void gb(int i, int i2);

        void gb(String str);

        void pFY(String str);
    }

    public static class gb implements com.bytedance.sdk.component.adexpress.pFY.gq<View>, jK.pFY {
        private final int Czi;
        private int Db;
        private String Is;
        private final int LQ;
        private FrameLayout Ofk;
        private jK Rct;
        private TTDislikeDialogAbstract ax;
        private final int cHk;
        AtomicBoolean gb = new AtomicBoolean(false);
        private String gq;
        private com.bytedance.sdk.openadsdk.core.model.bwT id;
        private final Context jK;
        private PAGExpressAdWrapperListener kf;
        private com.bytedance.sdk.openadsdk.ax.ax pFY;
        private com.bytedance.sdk.component.adexpress.pFY.Czi pn;

        @Override // com.bytedance.sdk.component.adexpress.pFY.gq
        public int ax() {
            return 5;
        }

        @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
        public View gb() {
            return null;
        }

        private View Czi() {
            PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.jK, this.id);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.id;
            if (bwt == null || !bwt.uSv()) {
                int i = this.LQ;
                layoutParams.topMargin = i;
                layoutParams.leftMargin = i;
            } else {
                layoutParams.leftMargin = Lb.pFY(this.jK, 20.0f);
                layoutParams.bottomMargin = Lb.pFY(this.jK, 20.0f);
                layoutParams.gravity = 8388691;
            }
            pAGLogoViewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams);
            pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.id.ax.gb.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/ax$gb$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_ax$gb$1_onClick_fcdae4ef0729385765eb5803b19ed93d(view);
                }

                public void safedk_ax$gb$1_onClick_fcdae4ef0729385765eb5803b19ed93d(View p0) {
                    TTWebsiteActivity.gb(gb.this.jK, gb.this.id, gb.this.Is);
                }
            });
            return pAGLogoViewCreatePAGLogoViewByMaterial;
        }

        private void cHk() {
            FrameLayout frameLayout = new FrameLayout(this.jK);
            this.Ofk = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.cHk, this.Czi);
            }
            layoutParams.width = this.cHk;
            layoutParams.height = this.Czi;
            layoutParams.gravity = 17;
            this.Ofk.setLayoutParams(layoutParams);
            jK jKVarOfk = Ofk();
            this.Ofk.addView(jKVarOfk);
            View viewCzi = Czi();
            this.Ofk.addView(viewCzi);
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.id;
            if (bwt != null && bwt.uSv()) {
                jKVarOfk.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                jKVarOfk.gb(((Activity) this.jK).findViewById(com.bytedance.sdk.openadsdk.utils.YM.Cl), FriendlyObstructionPurpose.OTHER);
            }
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            jKVarOfk.gb(viewCzi, friendlyObstructionPurpose);
            Context context = this.jK;
            if (context == null || !(context instanceof Activity)) {
                return;
            }
            View viewFindViewById = ((Activity) context).findViewById(com.bytedance.sdk.openadsdk.utils.YM.TTY);
            if (viewFindViewById != null) {
                jKVarOfk.gb(viewFindViewById, friendlyObstructionPurpose);
            }
            View viewFindViewById2 = ((Activity) this.jK).findViewById(com.bytedance.sdk.openadsdk.utils.YM.LJu);
            if (viewFindViewById2 != null) {
                jKVarOfk.gb(viewFindViewById2, friendlyObstructionPurpose);
            }
        }

        public void gq() {
            this.Ofk = null;
            this.pFY = null;
            this.ax = null;
            this.pn = null;
            this.id = null;
            jK jKVar = this.Rct;
            if (jKVar != null) {
                jKVar.YM();
                gq.gb().gb(this.Rct);
            }
            this.gb.set(true);
        }

        @Override // com.bytedance.sdk.component.adexpress.pFY.gq
        public View jK() {
            return this.Ofk;
        }

        @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
        public void k_() {
            if (this.pn != null) {
                com.bytedance.sdk.component.adexpress.pFY.pn pnVar = new com.bytedance.sdk.component.adexpress.pFY.pn();
                pnVar.gb(true);
                pnVar.gb(Lb.ax(this.jK, this.cHk));
                pnVar.pFY(Lb.ax(this.jK, this.Czi));
                this.pn.gb(this.Ofk, pnVar);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
        public View pFY() {
            FrameLayout frameLayout = this.Ofk;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        public gb(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, int i2, String str, int i3) {
            this.Is = str;
            if (bwt != null && bwt.uSv()) {
                this.Is = "fullscreen_interstitial_ad";
            }
            this.jK = context;
            this.cHk = i;
            this.Czi = i2;
            this.id = bwt;
            this.LQ = Lb.pFY(context, 3.0f);
            this.Db = i3;
            cHk();
        }

        private jK Ofk() {
            jK jKVarPFY = gq.gb().pFY();
            this.Rct = jKVarPFY;
            if (jKVarPFY == null) {
                this.Rct = new jK(this.jK);
            }
            gq.gb().ax(this.Rct);
            this.Rct.gb(this.id, this, this.Is);
            this.Rct.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.Rct;
        }

        @Override // com.bytedance.sdk.component.adexpress.pFY.gq
        public void gb(com.bytedance.sdk.component.adexpress.pFY.Czi czi) {
            com.bytedance.sdk.openadsdk.core.model.bwT bwt;
            if (this.gb.get()) {
                return;
            }
            if (this.jK != null && (bwt = this.id) != null) {
                this.pn = czi;
                if (TextUtils.isEmpty(bwt.zAq())) {
                    czi.gb(106, "dsp data is null");
                    return;
                } else {
                    this.Rct.CJb();
                    return;
                }
            }
            czi.gb(106, "material null");
        }

        public void gb(OR or) {
            if (or instanceof com.bytedance.sdk.openadsdk.ax.ax) {
                this.pFY = (com.bytedance.sdk.openadsdk.ax.ax) or;
            }
        }

        public void gb(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            com.bytedance.sdk.openadsdk.core.model.bwT bwt;
            if (tTDislikeDialogAbstract != null && (bwt = this.id) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(bwt.Ii(), this.id.lka());
            }
            this.ax = tTDislikeDialogAbstract;
        }

        public void gb(String str) {
            this.gq = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
        public void gb(View view, int i) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.kf;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
        public void gb(int i, int i2) {
            com.bytedance.sdk.component.adexpress.pFY.Czi czi = this.pn;
            if (czi != null) {
                czi.gb(i, "render fail");
            }
        }

        public void gb(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.kf = pAGExpressAdWrapperListener;
        }
    }

    public static class pFY implements Runnable {
        InterfaceC0272ax gb;

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC0272ax interfaceC0272ax = this.gb;
            if (interfaceC0272ax != null) {
                interfaceC0272ax.gb(107, 107);
            }
        }

        public pFY(InterfaceC0272ax interfaceC0272ax) {
            this.gb = interfaceC0272ax;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        try {
            ScheduledFuture<?> scheduledFuture = this.Ofk;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.Ofk.cancel(false);
            this.Ofk = null;
        } catch (Throwable unused) {
        }
    }

    private void gb(CJb cJb) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.gb;
        if (bwt != null && bwt.uSv()) {
            this.cHk = -1;
            this.Czi = -1;
            return;
        }
        fw fwVarGb = com.bytedance.sdk.openadsdk.core.ax.pFY.gb(cJb.getExpectExpressWidth(), cJb.getExpectExpressHeight());
        this.id = fwVarGb.gb;
        if (cJb.getExpectExpressWidth() <= 0 || cJb.getExpectExpressHeight() <= 0) {
            int iAx = Lb.ax(this.pFY);
            this.cHk = iAx;
            this.Czi = Float.valueOf(iAx / fwVarGb.pFY).intValue();
        } else {
            this.cHk = Lb.pFY(this.pFY, cJb.getExpectExpressWidth());
            this.Czi = Lb.pFY(this.pFY, cJb.getExpectExpressHeight());
        }
        int i = this.cHk;
        if (i <= 0 || i <= Lb.ax(this.pFY)) {
            return;
        }
        this.cHk = Lb.ax(this.pFY);
        this.Czi = Float.valueOf(this.Czi * (Lb.ax(this.pFY) / this.cHk)).intValue();
    }

    public void pFY() {
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.gq();
            this.ax = null;
        }
        ax();
        this.gq = null;
        this.jK = null;
    }

    public ax(Context context, CJb cJb, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str) {
        this.gb = bwt;
        this.pFY = context;
        this.jK = cJb;
        gb(cJb);
        this.ax = new gb(context, bwt, this.cHk, this.Czi, str, this.id);
    }

    public void gb(com.bytedance.sdk.component.adexpress.pFY.kf kfVar) {
        this.gq = kfVar;
    }

    public void gb() {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.gb;
        if (bwt != null && bwt.uSv()) {
            this.Ofk = UF.gb().schedule(new pFY(this.ax.Rct), com.bytedance.sdk.openadsdk.core.ZMn.gq().Wm(), TimeUnit.MILLISECONDS);
        }
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.gb(new com.bytedance.sdk.component.adexpress.pFY.Czi() { // from class: com.bytedance.sdk.openadsdk.core.id.ax.1
                @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
                public void gb(View view, com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
                    if (ax.this.jK == null || view == null) {
                        if (ax.this.gq != null) {
                            ax.this.gq.a_(106);
                        }
                    } else if (ax.this.gq != null) {
                        ax.this.gq.gb(ax.this.ax, pnVar);
                    }
                    ax.this.ax();
                }

                @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
                public void gb(int i, String str) {
                    if (ax.this.gq != null) {
                        ax.this.gq.a_(106);
                    }
                    ax.this.ax();
                }
            });
            View viewJK = this.ax.jK();
            this.jK.removeView(viewJK);
            if (viewJK.getParent() != null) {
                ((ViewGroup) viewJK.getParent()).removeView(viewJK);
            }
            this.jK.addView(viewJK, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        com.bytedance.sdk.component.adexpress.pFY.kf kfVar = this.gq;
        if (kfVar != null) {
            kfVar.a_(106);
        }
    }

    public void gb(OR or) {
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.gb(or);
        }
    }

    public void gb(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.gb(tTDislikeDialogAbstract);
        }
    }

    public void gb(String str) {
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.gb(str);
        }
    }

    public void gb(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.gb(pAGExpressAdWrapperListener);
        }
    }
}
