package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.YM;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.fw;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax extends com.bytedance.sdk.openadsdk.core.id.gb {
    private FrameLayout BPf;
    private com.bytedance.sdk.openadsdk.core.pFY.jK CJb;
    private boolean Db;
    private int YM;
    private View ZMn;
    private View fw;
    private float gb;
    private int kf;
    private int pn;

    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb
    public void gb(View view, int i, YM ym) {
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void Czi() {
        com.bytedance.sdk.openadsdk.pn.pFY pfy = new com.bytedance.sdk.openadsdk.pn.pFY(this.pFY);
        this.ZMn = pfy;
        pFY(pfy);
        gq();
        cHk();
    }

    private void Db() {
        com.bytedance.sdk.openadsdk.pn.id idVar = new com.bytedance.sdk.openadsdk.pn.id(this.pFY);
        this.ZMn = idVar;
        pFY(idVar);
        gq();
        cHk();
    }

    private void Is() {
        View jKVar = new com.bytedance.sdk.openadsdk.pn.jK(this.pFY);
        this.ZMn = jKVar;
        pFY(jKVar);
        this.BPf = (FrameLayout) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.xz);
        ImageView imageView = (ImageView) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.hZZ);
        TextView textView = (TextView) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.Bt);
        View viewFindViewById = this.ZMn.findViewById(520093739);
        gb(this.BPf, imageView);
        textView.setText(getDescription());
        ax(this.BPf);
        ax(imageView);
        ax(textView);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.ax);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ax.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/ax$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_ax$2_onClick_ccc30c65b2abb7c76f5b33a342d4913e(view);
            }

            public void safedk_ax$2_onClick_ccc30c65b2abb7c76f5b33a342d4913e(View p0) {
                try {
                    TTWebsiteActivity.gb(((com.bytedance.sdk.openadsdk.core.id.gb) ax.this).pFY, ((com.bytedance.sdk.openadsdk.core.id.gb) ax.this).ax, ((com.bytedance.sdk.openadsdk.core.id.gb) ax.this).cHk);
                } catch (Throwable th) {
                    CJb.ax("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void LQ() {
        com.bytedance.sdk.openadsdk.pn.Ofk ofk = new com.bytedance.sdk.openadsdk.pn.Ofk(this.pFY);
        this.ZMn = ofk;
        pFY(ofk);
        gq();
    }

    private void Ofk() {
        com.bytedance.sdk.openadsdk.pn.gq gqVar = new com.bytedance.sdk.openadsdk.pn.gq(this.pFY);
        this.ZMn = gqVar;
        pFY(gqVar);
        gq();
    }

    private void Rct() {
        com.bytedance.sdk.openadsdk.pn.Czi czi = new com.bytedance.sdk.openadsdk.pn.Czi(this.pFY);
        this.ZMn = czi;
        pFY(czi);
        gq();
    }

    private void ax() {
        com.bytedance.sdk.openadsdk.pn.gb gbVar = new com.bytedance.sdk.openadsdk.pn.gb(this.pFY);
        this.ZMn = gbVar;
        pFY(gbVar);
        gq();
        cHk();
    }

    private void cHk() {
        TextView textView = (TextView) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.xw);
        if (textView != null) {
            textView.setText(getDescription());
            ax(textView);
        }
    }

    private float getHeightDp() {
        return Lb.ax(this.pFY, Lb.Rct(this.pFY));
    }

    private float getWidthDp() {
        return Lb.ax(this.pFY, Lb.Db(this.pFY));
    }

    private void gq() {
        this.BPf = (FrameLayout) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.xz);
        ImageView imageView = (ImageView) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.eE);
        ZMn zMn = (ZMn) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.UZV);
        TextView textView = (TextView) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.Irz);
        TextView textView2 = (TextView) this.ZMn.findViewById(com.bytedance.sdk.openadsdk.utils.YM.bWe);
        View viewFindViewById = this.ZMn.findViewById(520093739);
        if (!TextUtils.isEmpty(this.ax.Joy())) {
            textView2.setText(this.ax.Joy());
        }
        gb(this.BPf, imageView);
        if (this.ax.SMs() != null && !TextUtils.isEmpty(this.ax.SMs().gb())) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.ax.SMs().gb(), this.ax.SMs().pFY(), this.ax.SMs().ax(), zMn, this.ax);
        }
        textView.setText(getTitle());
        ax(this.BPf);
        ax(imageView);
        ax(zMn);
        ax(textView);
        ax(textView2);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.ax);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ax.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/ax$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_ax$1_onClick_6e7e68d6685e34e61d47735655f6b0da(view);
            }

            public void safedk_ax$1_onClick_6e7e68d6685e34e61d47735655f6b0da(View p0) {
                try {
                    TTWebsiteActivity.gb(((com.bytedance.sdk.openadsdk.core.id.gb) ax.this).pFY, ((com.bytedance.sdk.openadsdk.core.id.gb) ax.this).ax, ((com.bytedance.sdk.openadsdk.core.id.gb) ax.this).cHk);
                } catch (Throwable th) {
                    CJb.ax("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void id() {
        com.bytedance.sdk.openadsdk.pn.cHk chk = new com.bytedance.sdk.openadsdk.pn.cHk(this.pFY);
        this.ZMn = chk;
        pFY(chk);
        gq();
        cHk();
    }

    private void jK() {
        com.bytedance.sdk.openadsdk.pn.ax axVar = new com.bytedance.sdk.openadsdk.pn.ax(this.pFY);
        this.ZMn = axVar;
        pFY(axVar);
        gq();
        cHk();
    }

    private void pFY() {
        this.Czi = Lb.pFY(this.pFY, this.pn);
        this.Ofk = Lb.pFY(this.pFY, this.kf);
        int i = (int) (this.gb * 1000.0f);
        if (this.YM == 1) {
            if (i == 666) {
                jK();
                return;
            }
            if (i == 1000) {
                ax();
                return;
            }
            if (i == 1500) {
                Is();
                return;
            } else if (i == 1777) {
                Db();
                return;
            } else {
                gb(0.562f);
                Rct();
                return;
            }
        }
        if (i == 562) {
            id();
            return;
        }
        if (i == 666) {
            Czi();
            return;
        }
        if (i == 1000) {
            ax();
        } else if (i == 1500) {
            Ofk();
        } else {
            gb(1.777f);
            LQ();
        }
    }

    public FrameLayout getVideoContainer() {
        return this.BPf;
    }

    public void setDownloadListener(com.bytedance.sdk.openadsdk.core.pFY.jK jKVar) {
        this.CJb = jKVar;
    }

    public void setIsMute(boolean z) {
        this.Db = z;
        View view = this.fw;
        if (view != null && (view instanceof com.bytedance.sdk.openadsdk.core.Db.pFY.cHk)) {
            ((com.bytedance.sdk.openadsdk.core.Db.pFY.cHk) view).gb(z, "interactionStyle");
        }
    }

    public ax(@NonNull Context context, String str) {
        super(context, str);
        this.YM = 1;
        this.pFY = context;
    }

    public void gb(bwT bwt, float f, int i, int i2, int i3) {
        this.gb = f;
        this.YM = i;
        this.ax = bwt;
        this.cHk = "fullscreen_interstitial_ad";
        this.pn = i2;
        this.kf = i3;
        gb(this.id);
        pFY();
    }

    private void ax(View view) {
        if (view == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.pFY.pFY gbVar = this.CJb;
        if (gbVar == null) {
            Context context = this.pFY;
            bwT bwt = this.ax;
            String str = this.cHk;
            gbVar = new com.bytedance.sdk.openadsdk.core.pFY.gb(context, bwt, str, iwK.gb(str));
            gbVar.gb(gb(this.ax, this.pFY));
        }
        view.setOnTouchListener(gbVar);
        view.setOnClickListener(gbVar);
    }

    private void gb(FrameLayout frameLayout, ImageView imageView) {
        bwT bwt = this.ax;
        if (bwt == null) {
            return;
        }
        boolean zJK = bwT.jK(bwt);
        if (this.ax.hZZ() != null && zJK) {
            Lb.gb((View) imageView, 8);
            Lb.gb((View) frameLayout, 0);
        } else {
            gb(imageView);
            Lb.gb((View) imageView, 0);
            Lb.gb((View) frameLayout, 8);
        }
    }

    private void pFY(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private void gb(ImageView imageView) {
        List<fw> listLbW;
        fw fwVar;
        bwT bwt = this.ax;
        if (bwt == null || (listLbW = bwt.lbW()) == null || listLbW.size() <= 0 || (fwVar = listLbW.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.id.gq.gb(fwVar).ax(1).gb(com.bytedance.sdk.openadsdk.id.ax.gb(this.ax, fwVar.gb(), imageView));
    }

    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk gb(bwT bwt, Context context) {
        if (bwt != null && bwt.Kq() == 4) {
            return new com.bytedance.sdk.openadsdk.BPf.gb.gb.gq(context, this.cHk);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(float r10) {
        /*
            r9 = this;
            float r0 = r9.getHeightDp()
            float r1 = r9.getWidthDp()
            int r2 = r9.YM
            r3 = 2
            if (r2 != r3) goto L16
            float r2 = java.lang.Math.max(r0, r1)
            float r0 = java.lang.Math.min(r0, r1)
            goto L1e
        L16:
            float r2 = java.lang.Math.min(r0, r1)
            float r0 = java.lang.Math.max(r0, r1)
        L1e:
            int r1 = r9.YM
            if (r1 == r3) goto L38
            android.content.Context r1 = r9.pFY
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r1 = com.bytedance.sdk.openadsdk.utils.Lb.ax(r1)
            if (r1 == 0) goto L38
            android.content.Context r1 = r9.pFY
            float r4 = com.bytedance.sdk.openadsdk.utils.Lb.gb()
            int r1 = com.bytedance.sdk.openadsdk.utils.Lb.ax(r1, r4)
            float r1 = (float) r1
            float r0 = r0 - r1
        L38:
            int r1 = r9.YM
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1120403456(0x42c80000, float:100.0)
            r6 = 1101004800(0x41a00000, float:20.0)
            r7 = 20
            r8 = 0
            if (r1 == r3) goto L5b
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L71
            int r1 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r1 == 0) goto L71
            float r2 = r2 - r6
            float r2 = r2 - r6
            float r2 = r2 / r10
            float r0 = r0 - r2
            float r0 = r0 / r4
            float r10 = java.lang.Math.max(r0, r8)
            int r10 = (int) r10
            r0 = r7
            r1 = r0
            r7 = r10
            goto L75
        L5b:
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L71
            int r1 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r1 == 0) goto L71
            float r0 = r0 - r6
            float r0 = r0 - r6
            float r0 = r0 * r10
            float r2 = r2 - r0
            float r2 = r2 / r4
            float r10 = java.lang.Math.max(r2, r8)
            int r10 = (int) r10
            r0 = r10
            r1 = r0
            r10 = r7
            goto L75
        L71:
            r7 = 0
            r10 = r7
            r0 = r10
            r1 = r0
        L75:
            android.content.Context r2 = r9.pFY
            float r3 = (float) r7
            int r2 = com.bytedance.sdk.openadsdk.utils.Lb.pFY(r2, r3)
            android.content.Context r3 = r9.pFY
            float r10 = (float) r10
            int r10 = com.bytedance.sdk.openadsdk.utils.Lb.pFY(r3, r10)
            android.content.Context r3 = r9.pFY
            float r0 = (float) r0
            int r0 = com.bytedance.sdk.openadsdk.utils.Lb.pFY(r3, r0)
            android.content.Context r3 = r9.pFY
            float r1 = (float) r1
            int r1 = com.bytedance.sdk.openadsdk.utils.Lb.pFY(r3, r1)
            android.content.Context r3 = r9.pFY
            android.app.Activity r3 = (android.app.Activity) r3
            android.view.Window r3 = r3.getWindow()
            android.view.View r3 = r3.getDecorView()
            r3.setPadding(r0, r2, r1, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.view.ax.gb(float):void");
    }
}
