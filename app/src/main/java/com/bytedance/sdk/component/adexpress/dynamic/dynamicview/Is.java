package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Is extends cHk {
    private String gb;

    public static class gb implements com.bytedance.sdk.component.jK.Ofk {
        private final WeakReference<Context> gb;

        @Override // com.bytedance.sdk.component.jK.Ofk
        public Bitmap gb(Bitmap bitmap) {
            Context context = this.gb.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.gq.gb.gb(context, bitmap, 25);
            }
            return null;
        }

        public gb(Context context) {
            this.gb = new WeakReference<>(context);
        }
    }

    public static class pFY implements com.bytedance.sdk.component.jK.YM {
        private WeakReference<View> gb;
        private Resources pFY;

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(com.bytedance.sdk.component.jK.Is is) {
            Object objPFY;
            View view = this.gb.get();
            if (view == null || (objPFY = is.pFY()) == null || is.ax() == null) {
                return;
            }
            if (objPFY instanceof Bitmap) {
                view.setBackground(new BitmapDrawable(this.pFY, (Bitmap) objPFY));
            } else if (objPFY instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(objPFY)) {
                    ILil.IL1Iii(objPFY).start();
                }
                view.setBackground((Drawable) objPFY);
            }
        }

        public pFY(View view, Resources resources) {
            this.gb = new WeakReference<>(view);
            this.pFY = resources;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private boolean gb() {
        String strRct = this.Rct.Rct();
        if (this.Rct.CJb()) {
            return true;
        }
        if (TextUtils.isEmpty(strRct)) {
            return false;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strRct);
            return Math.abs((((float) this.Czi) / (((float) this.Ofk) * 1.0f)) - (((float) jSONObjectJsonObjectInit.optInt("width")) / (((float) jSONObjectJsonObjectInit.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private String getImageKey() {
        Map<String, String> mapIs = this.pn.getRenderRequest().Is();
        if (mapIs == null || mapIs.size() <= 0) {
            return null;
        }
        return mapIs.get(this.Rct.Is());
    }

    public Is(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        if (!TextUtils.isEmpty(this.Rct.Kj()) && ofk.BPf()) {
            com.bytedance.sdk.component.adexpress.cHk.LQ lq = new com.bytedance.sdk.component.adexpress.cHk.LQ(context);
            lq.setAnimationsLoop(this.Rct.KiD());
            lq.setImageLottieTosPath(this.Rct.Kj());
            lq.setLottieAppNameMaxLength(this.Rct.fOT());
            lq.setLottieAdTitleMaxLength(this.Rct.lm());
            lq.setLottieAdDescMaxLength(this.Rct.WM());
            lq.setData(ofk.CJb());
            this.kf = lq;
        } else if (this.Rct.kf() > 0.0f) {
            com.bytedance.sdk.component.adexpress.cHk.lw lwVar = new com.bytedance.sdk.component.adexpress.cHk.lw(context);
            this.kf = lwVar;
            lwVar.setXRound((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, this.Rct.kf()));
            ((com.bytedance.sdk.component.adexpress.cHk.lw) this.kf).setYRound((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, this.Rct.kf()));
        } else if (!Ofk() && "arrowButton".equals(ofk.LQ().pFY())) {
            com.bytedance.sdk.component.adexpress.dynamic.animation.view.pFY pfy = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.pFY(context);
            pfy.setBrickNativeValue(this.Rct);
            this.kf = pfy;
        } else if (com.bytedance.sdk.component.adexpress.gq.id.pFY(this.Rct.Is())) {
            this.kf = new com.bytedance.sdk.component.adexpress.cHk.Db(context);
        } else {
            this.kf = new ImageView(context);
        }
        this.gb = getImageKey();
        this.kf.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(ofk.LQ().pFY())) {
            if (this.Rct.pFY() <= 0 && this.Rct.gb() <= 0) {
                int iMax = Math.max(this.Czi, this.Ofk);
                this.Czi = iMax;
                this.Ofk = Math.max(iMax, this.Ofk);
            } else {
                int iMin = Math.min(this.Czi, this.Ofk);
                this.Czi = iMin;
                this.Ofk = Math.min(iMin, this.Ofk);
                this.id = (int) (this.id + com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, this.Rct.pFY() + (this.Rct.gb() / 2) + 0.5f));
            }
            this.Rct.gb(this.Czi / 2);
        }
        addView(this.kf, new FrameLayout.LayoutParams(this.Czi, this.Ofk));
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        int iYM;
        String strWm;
        super.id();
        if (!TextUtils.isEmpty(this.Rct.Kj())) {
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        int iKf = 0;
        if ("arrowButton".equals(this.Db.LQ().pFY())) {
            ((ImageView) this.kf).setImageResource(com.bytedance.sdk.component.utils.bwT.gq(this.Is, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.kf).getDrawable() != null) {
                ((ImageView) this.kf).getDrawable().setAutoMirrored(true);
            }
            this.kf.setPadding(0, 0, 0, 0);
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.kf.setBackgroundColor(this.Rct.ixo());
        String strAx = this.Db.LQ().ax();
        if ("user".equals(strAx)) {
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.kf).setColorFilter(this.Rct.Czi());
            ((ImageView) this.kf).setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(getContext(), "tt_user"));
            ImageView imageView = (ImageView) this.kf;
            int i = this.Czi;
            imageView.setPadding(i / 10, this.Ofk / 5, i / 10, 0);
        } else if (strAx != null && strAx.startsWith("@")) {
            try {
                ((ImageView) this.kf).setImageResource(Integer.parseInt(strAx.substring(1)));
            } catch (Exception unused) {
            }
        }
        com.bytedance.sdk.component.jK.kf kfVarJK = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().jK();
        String strIs = this.Rct.Is();
        if (!TextUtils.isEmpty(strIs) && !strIs.startsWith("http:") && !strIs.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.pn;
            if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null) {
                strWm = this.pn.getRenderRequest().Wm();
            } else {
                strWm = null;
            }
            strIs = com.bytedance.sdk.component.adexpress.dynamic.jK.id.pFY(strIs, strWm);
        }
        com.bytedance.sdk.component.adexpress.gb.gb.ax axVarAx = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax();
        if (axVarAx != null) {
            iKf = axVarAx.kf();
            iYM = axVarAx.YM();
        } else {
            iYM = 0;
        }
        com.bytedance.sdk.component.jK.LQ lqJK = kfVarJK.gb(strIs).gb(this.gb).gb(this.Czi).pFY(this.Ofk).gq(iKf).jK(iYM);
        String strPn = this.pn.getRenderRequest().pn();
        if (!TextUtils.isEmpty(strPn)) {
            lqJK.pFY(strPn);
        }
        if (gb()) {
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.FIT_CENTER);
            lqJK.gb(Bitmap.Config.ARGB_4444).ax(2).gb(new gb(this.Is)).gb(new pFY(this.kf, getResources()));
        } else {
            if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                lqJK.ax(1).gb((ImageView) this.kf);
            }
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.kf instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = ((ImageView) this.kf).getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(drawable)) {
            ILil.IL1Iii(drawable).start();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = ((ImageView) this.kf).getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(drawable)) {
            ILil.IL1Iii(drawable).stop();
        }
    }
}
