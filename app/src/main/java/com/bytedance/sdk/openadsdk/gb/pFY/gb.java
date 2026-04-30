package com.bytedance.sdk.openadsdk.gb.pFY;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.BPf;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.id.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.fw;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb {
    private com.bytedance.sdk.openadsdk.gb.pFY.gb.ax Czi;
    private boolean Db = false;
    private com.bytedance.sdk.openadsdk.core.pFY.gb Is;
    private PAGMediaView LQ;
    private PAGMediaView Ofk;
    private com.bytedance.sdk.openadsdk.core.pFY.pFY Rct;
    private final String ax;
    private pFY cHk;
    protected final bwT gb;
    private boolean gq;
    private CJb id;
    private WeakReference<com.bytedance.sdk.openadsdk.core.Db.pFY.cHk> jK;
    private final Context pFY;
    private WeakReference<com.bytedance.sdk.openadsdk.core.Rct.cHk> pn;

    public void gb(pFY pfy) {
        this.cHk = pfy;
    }

    public CJb pFY() {
        return this.id;
    }

    private String pFY(bwT bwt) {
        return !TextUtils.isEmpty(bwt.Aqy()) ? bwt.Aqy() : !TextUtils.isEmpty(bwt.Iye()) ? bwt.Iye() : "";
    }

    private PAGMediaView pn() {
        if (!bwT.jK(this.gb)) {
            com.bytedance.sdk.openadsdk.gb.pFY.gb.ax axVar = this.Czi;
            if (axVar == null) {
                return null;
            }
            CJb cJbGq = axVar.gq();
            cJbGq.setTag(520093762, Boolean.TRUE);
            if (!this.Db) {
                this.Czi.jK();
            }
            this.Db = true;
            return gb(cJbGq);
        }
        com.bytedance.sdk.openadsdk.gb.pFY.gb.ax axVar2 = this.Czi;
        if (axVar2 == null || !(axVar2 instanceof com.bytedance.sdk.openadsdk.gb.pFY.gb.pFY)) {
            return null;
        }
        BPf bPf = (BPf) axVar2.gq();
        bPf.setTag(520093762, Boolean.TRUE);
        if (!this.Db) {
            this.Czi.jK();
        }
        this.Db = true;
        return gb(bPf);
    }

    public PAGMediaView Czi() {
        PAGMediaView pAGMediaViewId;
        com.bytedance.sdk.openadsdk.utils.pFY.gb(this.gb);
        if (this.gb.sF() == 2) {
            pAGMediaViewId = pn();
            gb(pAGMediaViewId);
        } else {
            pAGMediaViewId = id();
        }
        if (pAGMediaViewId != null) {
            pAGMediaViewId.setMrcTrackerKey(com.bytedance.sdk.openadsdk.Wm.pFY.jK.pFY(this.gb));
        } else {
            pAGMediaViewId = new PAGMediaView(this.pFY) { // from class: com.bytedance.sdk.openadsdk.gb.pFY.gb.1
                @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView, android.view.ViewGroup, android.view.View
                public boolean dispatchTouchEvent(MotionEvent me) {
                    DetectTouchUtils.viewOnTouch(h.u, this, me);
                    return super.dispatchTouchEvent(me);
                }

                @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView, android.widget.FrameLayout, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    if (1 == 0) {
                        setMeasuredDimension(0, 0);
                    } else {
                        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                        CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
                    }
                }

                @Override // android.view.ViewGroup, android.view.View
                public void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.gq.gb(this, gb.this.gb);
                }
            };
        }
        if (pAGMediaViewId instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) pAGMediaViewId).setMaterialMeta(this.gb);
        }
        this.LQ = pAGMediaViewId;
        return pAGMediaViewId;
    }

    public void Db() {
        com.bytedance.sdk.openadsdk.core.Rct.cHk chk;
        WeakReference<com.bytedance.sdk.openadsdk.core.Rct.cHk> weakReference = this.pn;
        if (weakReference == null || (chk = weakReference.get()) == null) {
            return;
        }
        chk.gb(13);
    }

    public PAGMediaView Ofk() {
        return this.LQ;
    }

    public void Rct() {
        Context context = this.pFY;
        if (context != null) {
            TTWebsiteActivity.gb(context, this.gb, this.ax);
        }
    }

    public PAGImageItem ax() {
        bwT bwt = this.gb;
        if (bwt == null || bwt.SMs() == null) {
            return null;
        }
        return new PAGImageItem(this.gb.SMs().ax(), this.gb.SMs().pFY(), this.gb.SMs().gb(), (float) this.gb.SMs().gq());
    }

    public String cHk() {
        bwT bwt = this.gb;
        if (bwt != null) {
            return bwt.Joy();
        }
        return null;
    }

    public void gb(com.bytedance.sdk.openadsdk.gb.pFY.gb.ax axVar) {
        this.Czi = axVar;
    }

    public String gq() {
        bwT bwt = this.gb;
        if (bwt != null) {
            return gb(bwt);
        }
        return null;
    }

    public PAGMediaView id() {
        if (!bwT.jK(this.gb)) {
            List<fw> listLbW = this.gb.lbW();
            if (listLbW == null || listLbW.isEmpty()) {
                ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
                return null;
            }
            ImageView imageView = new ImageView(this.pFY);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            fw fwVar = listLbW.get(0);
            if (fwVar != null) {
                com.bytedance.sdk.openadsdk.id.gq.gb(fwVar).ax(1).gb(com.bytedance.sdk.openadsdk.id.ax.gb(this.gb, fwVar.gb(), imageView));
            }
            PAGMediaView pAGMediaViewGb = gb(imageView);
            if (this.Is == null || !Db.Bt().ax(String.valueOf(this.gb.ItR()))) {
                pAGMediaViewGb.setOnClickListener(null);
                pAGMediaViewGb.setOnTouchListener(null);
            } else {
                pAGMediaViewGb.setOnClickListener(this.Is);
                pAGMediaViewGb.setOnTouchListener(this.Is);
            }
            pAGMediaViewGb.setTag(520093762, Boolean.TRUE);
            PAGMediaView pAGMediaView = this.Ofk;
            if (pAGMediaView != null) {
                pAGMediaView.setOnClickListener(null);
                this.Ofk.setOnTouchListener(null);
            }
            this.Ofk = pAGMediaViewGb;
            return pAGMediaViewGb;
        }
        pFY pfy = this.cHk;
        if (pfy == null) {
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        View viewJK = pfy.jK();
        if (viewJK == null) {
            ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
            return null;
        }
        if (viewJK.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewJK.getParent()).removeView(viewJK);
        }
        PAGMediaView pAGMediaView2 = this.Ofk;
        if (pAGMediaView2 != null) {
            pAGMediaView2.setOnClickListener(null);
            this.Ofk.setOnTouchListener(null);
        }
        PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.pFY, viewJK, this);
        pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
        if (this.Is == null || !Db.Bt().ax(String.valueOf(this.gb.ItR()))) {
            com.bytedance.sdk.openadsdk.core.pFY.ax axVar = new com.bytedance.sdk.openadsdk.core.pFY.ax() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.gb.2
                @Override // com.bytedance.sdk.openadsdk.core.pFY.ax
                public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
                    try {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    } catch (Exception unused) {
                    }
                }
            };
            pAGVideoMediaView.setOnClickListener(axVar);
            pAGVideoMediaView.setOnTouchListener(axVar);
        } else {
            pAGVideoMediaView.setOnClickListener(this.Is);
            pAGVideoMediaView.setOnTouchListener(this.Is);
        }
        this.Ofk = pAGVideoMediaView;
        pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return pAGVideoMediaView;
    }

    public String jK() {
        bwT bwt = this.gb;
        if (bwt != null) {
            return pFY(bwt);
        }
        return null;
    }

    public gb(Context context, bwT bwt, String str) {
        this.pFY = context;
        this.gb = bwt;
        this.ax = str;
    }

    public View Is() {
        bwT bwt;
        if (ZMn.gb() == null || (bwt = this.gb) == null || !bwt.QU() || !this.gb.fw()) {
            return null;
        }
        ImageView imageView = new ImageView(ZMn.gb());
        com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb((int) Lb.gb(ZMn.gb(), 14.0f, true), imageView, this.gb);
        return imageView;
    }

    public View LQ() {
        if (ZMn.gb() == null) {
            return null;
        }
        PAGLogoView pAGLogoView = new PAGLogoView(ZMn.gb()) { // from class: com.bytedance.sdk.openadsdk.gb.pFY.gb.4
            int gb = 0;
            int pFY = 0;

            @Override // com.bytedance.sdk.openadsdk.core.widget.PAGLogoView, android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent me) {
                DetectTouchUtils.viewOnTouch(h.u, this, me);
                return super.dispatchTouchEvent(me);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.PAGLogoView, android.widget.LinearLayout, android.view.View
            public void onMeasure(int i, int i2) {
                if (this.gb == 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, Integer.MIN_VALUE), i2);
                    this.gb = getMeasuredWidth();
                    this.pFY = this.containerHeight;
                }
                setMeasuredDimension(this.gb, this.pFY);
            }

            @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                try {
                    Object parent = getParent();
                    if (parent != null && this.gb != 0 && this.pFY != 0) {
                        int width = ((View) parent).getWidth();
                        int height = ((View) parent).getHeight();
                        int i5 = this.gb;
                        if (width < i5 || height < this.pFY) {
                            float fMin = Math.min(height / this.pFY, width / i5);
                            int i6 = (width - this.gb) / 2;
                            if (fMin != 1.0f) {
                                setScaleX(fMin);
                                setScaleY(fMin);
                                setTranslationX(i6);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        };
        pAGLogoView.initData(this.gb);
        pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.gb.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/gb/pFY/gb$5;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_gb$5_onClick_f71a9f3c806d4cc03f3d10f679f70a7e(view);
            }

            public void safedk_gb$5_onClick_f71a9f3c806d4cc03f3d10f679f70a7e(View p0) {
                gb.this.Rct();
            }
        });
        return pAGLogoView;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk) {
        this.jK = new WeakReference<>(chk);
    }

    public void gb(boolean z) {
        this.gq = z;
    }

    public PAGMediaView gb() {
        return this.Ofk;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.gb gbVar) {
        this.Is = gbVar;
    }

    private String gb(bwT bwt) {
        if (bwt.pqc() != null && !TextUtils.isEmpty(bwt.pqc().pFY())) {
            return bwt.pqc().pFY();
        }
        if (!TextUtils.isEmpty(bwt.Bt())) {
            return bwt.Bt();
        }
        if (!TextUtils.isEmpty(bwt.Aqy())) {
            return bwt.Aqy();
        }
        return "";
    }

    private ax pFY(final PAGVideoAdListener pAGVideoAdListener) {
        return new ax() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.gb.6
            @Override // com.bytedance.sdk.openadsdk.gb.pFY.ax
            public void gb(int i, int i2) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.gb.pFY.ax
            public void ax(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.gb.pFY.ax
            public void pFY(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.gb.pFY.ax
            public void gb(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }
        };
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.pFY pfy) {
        this.Rct = pfy;
    }

    private void gb(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        } catch (Exception unused) {
        }
    }

    private PAGMediaView gb(final View view) {
        int i;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        CJb cJb = this.id;
        if (cJb != null) {
            cJb.setClickListener(null);
            this.id.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.pFY.pFY pfy = this.Rct;
        if (pfy != null && (pfy instanceof id) && (view instanceof CJb)) {
            ((CJb) view).setClickListener((id) pfy);
        }
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar = this.Is;
        if (gbVar != null && (gbVar instanceof com.bytedance.sdk.openadsdk.core.id.Ofk) && (view instanceof CJb)) {
            ((CJb) view).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.id.Ofk) gbVar);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.pFY) { // from class: com.bytedance.sdk.openadsdk.gb.pFY.gb.3
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView, android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent me) {
                DetectTouchUtils.viewOnTouch(h.u, this, me);
                return super.dispatchTouchEvent(me);
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView, android.widget.FrameLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                if (1 == 0) {
                    setMeasuredDimension(0, 0);
                } else {
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                    CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
                }
            }

            private void gb(boolean z) {
                Integer num = this.gb;
                if (num != null) {
                    com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(num), z ? 4 : 8);
                }
                bwT bwt = gb.this.gb;
                if (bwt != null) {
                    com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(bwt, z);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.gq.gb(this, gb.this.gb);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (!(view instanceof CJb)) {
                    gb(z);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                gb.this.gb(pAGVideoAdListener);
            }
        };
        int i2 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i2 = layoutParams.width;
            i = layoutParams.height;
        } else {
            i = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof CJb) {
            this.id = (CJb) view;
        }
        return pAGMediaView;
    }

    public void gb(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.gb.pFY.gb.ax axVar;
        if (this.gb.sF() == 2 && bwT.jK(this.gb) && (axVar = this.Czi) != null && (axVar instanceof com.bytedance.sdk.openadsdk.gb.pFY.gb.pFY)) {
            BPf bPf = (BPf) axVar.gq();
            if (bPf != null) {
                bPf.setVideoAdListener(pFY(pAGVideoAdListener));
                return;
            }
            return;
        }
        pFY pfy = this.cHk;
        if (pfy != null) {
            pfy.gb(pFY(pAGVideoAdListener));
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Rct.cHk chk) {
        this.pn = new WeakReference<>(chk);
    }
}
