package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.cHk;
import com.bytedance.sdk.openadsdk.component.id.jK;
import com.bytedance.sdk.openadsdk.core.jK.Ofk;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.fw;
import com.bytedance.sdk.openadsdk.core.pFY.pFY;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YM;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.ZMn;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax {
    private Ofk BPf;
    private Ofk CJb;
    protected int Czi;
    private RelativeLayout Db;
    private float ED;
    protected Ofk Is;
    protected com.bytedance.sdk.openadsdk.core.jK.gq LQ;
    protected FrameLayout Ofk;
    protected final com.bytedance.sdk.openadsdk.component.Ofk.gb Rct;
    private com.bytedance.sdk.openadsdk.component.Ofk.ax Wm;
    private Ofk YM;
    private ImageView ZMn;
    protected final boolean ax;

    @NonNull
    private final com.bytedance.sdk.openadsdk.component.id.Ofk bwT = new com.bytedance.sdk.openadsdk.component.id.Ofk();
    protected final int cHk;
    private float eo;
    private ZMn fw;
    protected final Activity gb;
    protected final FrameLayout gq;
    protected View id;
    private View ixo;
    protected final com.bytedance.sdk.openadsdk.component.gb jK;
    private PAGLogoView kf;
    private com.bytedance.sdk.openadsdk.core.jK.gq lK;
    private Ofk lw;
    protected final bwT pFY;
    private ImageView pn;
    private YM rpe;

    public static class gb implements cHk.ax {
        WeakReference<Activity> gb;
        private final WeakReference<ax> pFY;

        @Override // com.bytedance.sdk.openadsdk.component.cHk.ax
        public void gb(Object obj) {
            ax axVar;
            if (this.gb.get() == null || this.gb.get().isFinishing() || (axVar = this.pFY.get()) == null) {
                return;
            }
            axVar.gb(obj);
        }

        public gb(Activity activity, ax axVar) {
            this.gb = new WeakReference<>(activity);
            this.pFY = new WeakReference<>(axVar);
        }
    }

    public static class pFY implements ZMn.gb {
        private final WeakReference<ax> gb;

        @Override // com.bytedance.sdk.openadsdk.utils.ZMn.gb
        public void gb() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.ZMn.gb
        public void gb(com.bytedance.sdk.openadsdk.fw.gb.pFY pfy) {
            ax axVar;
            if (!pfy.jK() || (axVar = this.gb.get()) == null) {
                return;
            }
            axVar.gb(pfy);
            if (pfy.pFY() != null) {
                axVar.gb(pfy.gb());
            }
        }

        public pFY(ax axVar) {
            this.gb = new WeakReference<>(axVar);
        }
    }

    public JSONObject gb(JSONObject jSONObject) {
        return null;
    }

    public int gq() {
        return -1;
    }

    public void jK() {
    }

    public void pFY() {
        if (this.pFY.TTY()) {
            this.jK.ax();
        } else {
            Ofk();
        }
    }

    private void LQ() {
        fw fwVar = this.pFY.lbW().get(0);
        com.bytedance.sdk.openadsdk.utils.ZMn.gb(new com.bytedance.sdk.openadsdk.fw.gb(fwVar.gb(), fwVar.Czi()), fwVar.pFY(), fwVar.ax(), new pFY(this), com.bytedance.sdk.openadsdk.component.Czi.gb.pFY(TextUtils.isEmpty(fwVar.Czi()) ? com.bytedance.sdk.component.utils.jK.gb(fwVar.gb()) : fwVar.Czi()).getParent(), 25);
    }

    private void Ofk() {
        boolean z;
        this.bwT.gb();
        this.YM.setText(this.pFY.Joy());
        if (this.pFY.lw()) {
            id();
            return;
        }
        if (this.ax) {
            pFY(0);
            gb(8);
            if (gb(this.Ofk)) {
                this.jK.ax();
            } else {
                this.jK.gq();
            }
            cHk.gb(this.pFY, new gb(this.gb, this), 25);
        } else {
            pFY(8);
            gb(0);
            LQ();
            this.jK.ax();
        }
        boolean z2 = true;
        if (this.lw == null) {
            z = false;
        } else {
            if (TextUtils.isEmpty(this.pFY.Bt())) {
                if (this.pFY.pqc() != null) {
                    this.lw.setText(this.pFY.pqc().pFY());
                }
                z = false;
            } else {
                this.lw.setText(this.pFY.Bt());
            }
            z = true;
        }
        if (this.lK != null) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.pFY.SMs(), this.lK, this.pFY);
        }
        YM ym = this.rpe;
        if (ym != null) {
            Lb.gb((TextView) null, ym, this.pFY);
            if (this.pFY.pqc() == null || this.pFY.pqc().gq() < 0.0d) {
                this.rpe.setVisibility(8);
                z2 = z;
            }
        } else {
            z2 = z;
        }
        View view = this.ixo;
        if (view != null) {
            view.setVisibility(z2 ? 0 : 8);
        }
    }

    private void id() {
        if (this.BPf != null) {
            if (this.pFY.pqc() != null && !TextUtils.isEmpty(this.pFY.pqc().pFY())) {
                this.BPf.setText(this.pFY.pqc().pFY());
            } else if (TextUtils.isEmpty(this.pFY.Bt())) {
                this.BPf.setVisibility(8);
            } else {
                this.BPf.setText(this.pFY.Bt());
            }
        }
        if (this.CJb != null) {
            if (TextUtils.isEmpty(this.pFY.Aqy())) {
                this.CJb.setVisibility(8);
            } else {
                this.CJb.setText(this.pFY.Aqy());
            }
        }
        if (this.fw != null && this.pFY.SMs() != null && !TextUtils.isEmpty(this.pFY.SMs().gb())) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.pFY.SMs().gb(), this.pFY.SMs().pFY(), this.pFY.SMs().ax(), this.fw, this.pFY);
        }
        this.jK.ax();
    }

    public com.bytedance.sdk.openadsdk.component.Ofk.ax Czi() {
        return this.Wm;
    }

    public void ax() {
        com.bytedance.sdk.openadsdk.component.Ofk.ax axVar = this.Wm;
        if (axVar != null) {
            axVar.Rct();
        }
    }

    public void cHk() {
        this.id.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.ax.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/ax$4;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_ax$4_onClick_8035603b45645447265d974c9ab26573(view);
            }

            public void safedk_ax$4_onClick_8035603b45645447265d974c9ab26573(View p0) {
                com.bytedance.sdk.openadsdk.component.gb gbVar = ax.this.jK;
                if (gbVar != null) {
                    gbVar.pFY(p0);
                }
            }
        });
        this.LQ.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.ax.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/ax$5;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_ax$5_onClick_1360820209e0b95779d7fa62b2cf622f(view);
            }

            public void safedk_ax$5_onClick_1360820209e0b95779d7fa62b2cf622f(View p0) {
                com.bytedance.sdk.openadsdk.component.gb gbVar = ax.this.jK;
                if (gbVar != null) {
                    gbVar.gb(p0);
                }
            }
        });
    }

    public ax(Activity activity, bwT bwt, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.gb gbVar, int i, boolean z, com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar2) {
        this.gb = activity;
        this.pFY = bwt;
        this.gq = frameLayout;
        this.Czi = i;
        this.ax = z;
        this.jK = gbVar;
        this.cHk = bwt.ItR();
        this.Rct = gbVar2;
    }

    public void gb(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.id.ax gqVar = new com.bytedance.sdk.openadsdk.component.id.gq(this.gb, this.pFY);
        int iChH = this.pFY.ChH();
        if (iChH == 5) {
            gqVar = new com.bytedance.sdk.openadsdk.component.id.cHk(this.gb, this.pFY);
        } else if (iChH == 4) {
            gqVar = new com.bytedance.sdk.openadsdk.component.id.jK(this.gb, this.pFY);
        }
        com.bytedance.sdk.openadsdk.component.id.ax axVar = gqVar;
        this.Db = axVar;
        viewGroup.addView(axVar);
        this.ZMn = axVar.getBackImage();
        this.Ofk = axVar.getVideoContainer();
        this.pn = axVar.getImageView();
        this.YM = axVar.getClickButton();
        this.kf = axVar.getAdLogo();
        this.lw = axVar.getAdTitleTextView();
        this.lK = axVar.getAdIconView();
        this.rpe = axVar.getScoreBar();
        this.ixo = axVar.getOverlayLayout();
        if (this.pFY.lw()) {
            this.fw = axVar.getIconOnlyView();
            this.BPf = axVar.getTitle();
            this.CJb = axVar.getContent();
        }
        if (axVar.getDspAdChoice() != null) {
            axVar.getDspAdChoice().gb(14, this.pFY);
        }
        if (!this.pFY.TTY()) {
            this.bwT.gb(axVar, this.pFY, this.ED, this.eo, this.ax);
        }
        this.id = axVar.getTopDisLike();
        this.LQ = axVar.getTopSkip();
        this.Is = axVar.getTopCountDown();
        if (axVar instanceof com.bytedance.sdk.openadsdk.component.id.jK) {
            ((com.bytedance.sdk.openadsdk.component.id.jK) axVar).setRenderListener(new jK.gb() { // from class: com.bytedance.sdk.openadsdk.component.ax.1
                @Override // com.bytedance.sdk.openadsdk.component.id.jK.gb
                public void gb(View view, int i) {
                    ax.this.jK.jK();
                }
            });
        }
    }

    private void pFY(int i) {
        Lb.gb((View) this.Ofk, i);
    }

    public void gb() {
        this.kf.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.ax.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/ax$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_ax$2_onClick_50a00cafde7c6ba45486dee62eb82acd(view);
            }

            public void safedk_ax$2_onClick_50a00cafde7c6ba45486dee62eb82acd(View p0) {
                try {
                    ax axVar = ax.this;
                    TTWebsiteActivity.gb(axVar.gb, axVar.pFY, "open_ad");
                } catch (Throwable th) {
                    CJb.ax("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        cHk();
        if (this.pFY.TTY()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.gb.gb gbVarGb = com.bytedance.sdk.openadsdk.component.gb.pFY.gb(this.pFY, this.gb, this.Rct);
        gbVarGb.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.component.ax.3
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view, int i) {
                ax.this.jK.jK();
            }
        });
        gbVarGb.gb(this.Wm);
        if (this.pFY.Bn() == 1) {
            this.Db.setOnClickListener(gbVarGb);
            this.Db.setOnTouchListener(gbVarGb);
        }
        this.YM.setOnClickListener(gbVarGb);
        this.YM.setOnTouchListener(gbVarGb);
    }

    public boolean gb(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.Ofk.ax axVar = new com.bytedance.sdk.openadsdk.component.Ofk.ax(this.gb);
        this.Wm = axVar;
        return axVar.gb(frameLayout, this.jK, this.pFY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Object obj) {
        try {
            if (obj instanceof Bitmap) {
                this.ZMn.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.ZMn.gb().getResources(), (Bitmap) obj));
            }
        } catch (Throwable unused) {
            CJb.ax("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.fw.gb.pFY pfy) {
        if (this.pn == null) {
            return;
        }
        if (pfy.pFY() != null) {
            this.pn.setImageBitmap(pfy.pFY());
            return;
        }
        Drawable drawableGq = pfy.gq();
        if (drawableGq != null) {
            this.pn.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(drawableGq)) {
                ILil.IL1Iii(drawableGq).start();
            }
            this.pn.setImageDrawable(drawableGq);
            return;
        }
        if (this.pFY.lbW() == null || this.pFY.lbW().get(0) == null) {
            return;
        }
        Drawable drawableGb = com.bytedance.sdk.openadsdk.utils.ZMn.gb(pfy.ax(), this.pFY.lbW().get(0).pFY());
        this.pn.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.pn.setImageDrawable(drawableGb);
    }

    public void gb(int i) {
        Lb.gb((View) this.pn, i);
    }

    public void gb(float f, float f2) {
        this.ED = f;
        this.eo = f2;
    }

    public void gb(int i, boolean z) {
        Ofk ofk;
        if (this.LQ == null || (ofk = this.Is) == null) {
            return;
        }
        if (z) {
            if (ofk.getVisibility() != 8) {
                this.Is.setVisibility(8);
            }
            if (this.LQ.getVisibility() != 0) {
                this.LQ.setVisibility(0);
                return;
            }
            return;
        }
        this.Is.setText(i + CmcdData.STREAMING_FORMAT_SS);
        if (this.Is.getVisibility() != 0) {
            this.Is.setVisibility(0);
        }
    }
}
