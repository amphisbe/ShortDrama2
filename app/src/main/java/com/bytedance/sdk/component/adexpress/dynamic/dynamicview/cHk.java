package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import com.smartdigimkt.x.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class cHk extends jK {
    private static String CJb = "";
    protected com.bytedance.sdk.component.adexpress.dynamic.ax.id BPf;
    private volatile boolean eo;
    private Runnable gb;
    private Runnable pFY;

    public static class ax implements com.bytedance.sdk.component.jK.Ofk {
        private final WeakReference<Context> gb;
        private final int pFY;

        @Override // com.bytedance.sdk.component.jK.Ofk
        public Bitmap gb(Bitmap bitmap) {
            Context context = this.gb.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.gq.gb.gb(context, bitmap, this.pFY);
            }
            return null;
        }

        public ax(Context context, int i) {
            this.gb = new WeakReference<>(context);
            this.pFY = i;
        }
    }

    public static class gb implements com.bytedance.sdk.component.jK.YM {
        private final com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ax;
        private final WeakReference<View> gb;
        private final WeakReference<DynamicRootView> pFY;

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(com.bytedance.sdk.component.jK.Is is) {
            Drawable bitmapDrawable;
            View view = this.gb.get();
            Object objPFY = is.pFY();
            if (objPFY instanceof Bitmap) {
                bitmapDrawable = new BitmapDrawable((Bitmap) objPFY);
            } else if (objPFY instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(objPFY)) {
                    ILil.IL1Iii(objPFY).start();
                }
                bitmapDrawable = (Drawable) objPFY;
            } else {
                bitmapDrawable = null;
            }
            if (!com.bytedance.sdk.component.adexpress.gq.pFY()) {
                DynamicRootView dynamicRootView = this.pFY.get();
                if (dynamicRootView == null) {
                    return;
                }
                if ("open_ad".equals(dynamicRootView.getRenderRequest().gq()) || "splash_ad".equals(dynamicRootView.getRenderRequest().gq())) {
                    view.setBackground(bitmapDrawable);
                    return;
                } else {
                    view.setBackground(bitmapDrawable);
                    return;
                }
            }
            if (view == null) {
                return;
            }
            view.setBackground(bitmapDrawable);
            com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk = this.ax;
            if (ofk == null || ofk.LQ() == null || 6 != this.ax.LQ().gb() || view.getBackground() == null) {
                return;
            }
            view.getBackground().setAutoMirrored(true);
        }

        public gb(View view, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
            this.gb = new WeakReference<>(view);
            this.pFY = new WeakReference<>(dynamicRootView);
            this.ax = ofk;
        }
    }

    public static class pFY implements com.bytedance.sdk.component.jK.YM {
        private final WeakReference<View> gb;
        private final WeakReference<jK> pFY;

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(com.bytedance.sdk.component.jK.Is is) {
            Object objPFY;
            jK jKVar;
            View view = this.gb.get();
            if (view == null || (objPFY = is.pFY()) == null || is.ax() == null || (jKVar = this.pFY.get()) == null || !(objPFY instanceof Bitmap)) {
                return;
            }
            view.setBackground(jKVar.gb((Bitmap) objPFY));
        }

        public pFY(View view, jK jKVar) {
            this.gb = new WeakReference<>(view);
            this.pFY = new WeakReference<>(jKVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable ax(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String string = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i));
                } else if (jSONArray.getString(i).endsWith("deg")) {
                    string = jSONArray.getString(i);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(((String) arrayList.get(i2)).substring(0, 7));
            }
            GradientDrawable gradientDrawableGb = gb(gb(string), iArr);
            gradientDrawableGb.setShape(0);
            gradientDrawableGb.setCornerRadius(com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.kf()));
            return gradientDrawableGb;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String pFY(String str) {
        try {
            Map<String, String> mapIs = this.pn.getRenderRequest().Is();
            if (mapIs != null && mapIs.size() > 0) {
                return mapIs.get(str);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.Czi, this.Ofk);
    }

    public boolean id() {
        int iKf;
        int iYM;
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject jSONObjectOptJSONObject;
        final View view = this.kf;
        if (view == null) {
            view = this;
        }
        setContentDescription(this.Db.gb(this.Rct.rpe()));
        String strGX = this.Rct.gX();
        String strWm = null;
        String strGb = (TextUtils.isEmpty(strGX) || (dynamicRootView = this.pn) == null || dynamicRootView.getRenderRequest() == null || this.pn.getRenderRequest().ax() == null || (jSONObjectOptJSONObject = this.pn.getRenderRequest().ax().optJSONObject(t.o1)) == null) ? null : gb(jSONObjectOptJSONObject.opt(strGX));
        if (TextUtils.isEmpty(strGb)) {
            strGb = this.Rct.eo();
        }
        com.bytedance.sdk.component.adexpress.gb.gb.ax axVarAx = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax();
        if (axVarAx != null) {
            iKf = axVarAx.kf();
            iYM = axVarAx.YM();
        } else {
            iKf = 0;
            iYM = 0;
        }
        if (this.Rct.CJb()) {
            int iBPf = this.Rct.BPf();
            String str = this.Rct.pFY;
            com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().jK().gb(str).gb(this.Czi).pFY(this.Ofk).gq(iKf).jK(iYM).gb(pFY(str)).ax(2).gb(new ax(this.Is, iBPf)).gb(new pFY(view, this));
        } else if (!TextUtils.isEmpty(strGb)) {
            if (!strGb.startsWith("http:") && !strGb.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.pn;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    strWm = this.pn.getRenderRequest().Wm();
                }
                strGb = com.bytedance.sdk.component.adexpress.dynamic.jK.id.pFY(strGb, strWm);
            }
            com.bytedance.sdk.component.jK.LQ lqAx = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().jK().gb(strGb).gb(this.Czi).pFY(this.Ofk).gq(iKf).jK(iYM).gb(pFY(strGb)).ax(1);
            gb(lqAx);
            lqAx.gb(new gb(view, this.pn, this.Db));
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view.setBackground(backgroundDrawable);
        }
        if (this.Rct.OR() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (cHk.this.Rct.vA() > 0) {
                            cHk chk = cHk.this;
                            Drawable drawableAx = chk.ax(chk.pn.getBgMaterialCenterCalcColor().get(Integer.valueOf(cHk.this.Rct.vA())));
                            if (drawableAx == null) {
                                cHk chk2 = cHk.this;
                                drawableAx = chk2.gb(true, chk2.pn.getBgMaterialCenterCalcColor().get(Integer.valueOf(cHk.this.Rct.vA())));
                            }
                            if (drawableAx != null) {
                                view.setBackground(drawableAx);
                                return;
                            }
                            View view2 = view;
                            cHk chk3 = cHk.this;
                            view2.setBackground(chk3.gb(true, chk3.pn.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.Rct.OR() * 1000.0d));
        }
        View view2 = this.kf;
        if (view2 != null) {
            view2.setPadding((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.ax()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.pFY()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.gq()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.gb()));
        }
        if (this.YM || this.Rct.pn() > 0.0d) {
            setShouldInvisible(true);
            view.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View view = this.kf;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        double dCJb = this.Db.LQ().jK().CJb();
        if (dCJb < 90.0d && dCJb > 0.0d) {
            com.bytedance.sdk.component.utils.id.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk.2
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.setVisibility(8);
                }
            }, (long) (dCJb * 1000.0d));
        }
        gb(this.Db.LQ().jK().BPf(), view2);
        if (!TextUtils.isEmpty(this.Rct.HzY())) {
            gb();
        }
        super.onAttachedToWindow();
    }

    public cHk(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        this.eo = true;
        setTag(Integer.valueOf(getClickArea()));
        String strPFY = ofk.LQ().pFY();
        if ("logo-union".equals(strPFY)) {
            dynamicRootView.setLogoUnionHeight(this.Ofk - ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, this.Rct.pFY() + this.Rct.gb())));
        } else if ("scoreCountWithIcon".equals(strPFY)) {
            dynamicRootView.setScoreCountWithIcon(this.Ofk - ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, this.Rct.pFY() + this.Rct.gb())));
        }
    }

    private static String getBuildModel() {
        try {
            CJb = com.bytedance.sdk.component.utils.lw.gb();
        } catch (Throwable unused) {
            CJb = Build.MODEL;
        }
        if (TextUtils.isEmpty(CJb)) {
            CJb = Build.MODEL;
        }
        return CJb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.gb);
            removeCallbacks(this.pFY);
        } catch (Exception unused) {
        }
    }

    private String gb(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return gb(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return gb((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private static void gb(com.bytedance.sdk.component.jK.LQ lq) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            lq.gb(Bitmap.Config.ARGB_8888);
        }
    }

    private void gb(double d, final View view) {
        if (d > 0.0d) {
            com.bytedance.sdk.component.utils.id.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk.3
                @Override // java.lang.Runnable
                public void run() {
                    if (cHk.this.Db.LQ().jK().xz() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    cHk.this.setVisibility(0);
                }
            }, (long) (d * 1000.0d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) instanceof com.bytedance.sdk.component.adexpress.dynamic.ax.id) {
                viewGroup.removeViewAt(i);
            }
        }
    }

    private void gb() {
        if (this.eo) {
            int iBn = this.Rct.Bn();
            int iChH = this.Rct.ChH();
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk.4
                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = cHk.this.pn;
                    if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                        cHk chk = cHk.this;
                        cHk chk2 = cHk.this;
                        chk.BPf = new com.bytedance.sdk.component.adexpress.dynamic.ax.id(chk2.Is, chk2, chk2.Rct);
                    } else {
                        com.bytedance.sdk.component.adexpress.pFY.Db renderRequest = cHk.this.pn.getRenderRequest();
                        com.bytedance.sdk.component.adexpress.dynamic.gq.LQ lq = new com.bytedance.sdk.component.adexpress.dynamic.gq.LQ();
                        lq.gb(renderRequest.kf());
                        lq.pFY(renderRequest.YM());
                        lq.ax(renderRequest.ZMn());
                        lq.gb(renderRequest.fw());
                        lq.pFY(renderRequest.BPf());
                        lq.ax(renderRequest.CJb());
                        lq.gq(renderRequest.eo());
                        lq.jK(renderRequest.ED());
                        cHk chk3 = cHk.this;
                        cHk chk4 = cHk.this;
                        chk3.BPf = new com.bytedance.sdk.component.adexpress.dynamic.ax.id(chk4.Is, chk4, chk4.Rct, lq, renderRequest);
                    }
                    cHk chk5 = cHk.this;
                    chk5.pFY(chk5.BPf);
                    if (cHk.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) cHk.this.getParent()).setClipChildren(false);
                    }
                    cHk.this.setClipChildren(false);
                    cHk.this.BPf.setTag(2);
                    cHk chk6 = cHk.this;
                    chk6.gb((ViewGroup) chk6);
                    cHk chk7 = cHk.this;
                    chk7.addView(chk7.BPf, new FrameLayout.LayoutParams(-1, -1));
                    cHk.this.BPf.ax();
                }
            };
            this.gb = runnable;
            postDelayed(runnable, ((long) iBn) * 1000);
            if (this.Rct.cP() || iChH >= Integer.MAX_VALUE || iBn >= iChH) {
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk.5
                @Override // java.lang.Runnable
                public void run() {
                    cHk chk = cHk.this;
                    if (chk.BPf != null) {
                        chk.eo = false;
                        cHk.this.BPf.gq();
                        cHk.this.BPf.setVisibility(4);
                        cHk chk2 = cHk.this;
                        chk2.removeView(chk2.BPf);
                    }
                }
            };
            this.pFY = runnable2;
            postDelayed(runnable2, ((long) iChH) * 1000);
        }
    }
}
