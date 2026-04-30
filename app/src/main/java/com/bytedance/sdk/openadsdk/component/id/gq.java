package com.bytedance.sdk.openadsdk.component.id;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YM;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gq extends ax {
    private final com.bytedance.sdk.openadsdk.core.jK.ax Db;
    private final com.bytedance.sdk.openadsdk.core.jK.gq YM;
    private final com.bytedance.sdk.openadsdk.core.jK.jK ZMn;
    private final com.bytedance.sdk.openadsdk.core.jK.Ofk kf;
    private final YM pn;

    public static final class gb extends Drawable {
        private final boolean gq;
        private static final int jK = Color.parseColor("#b0000000");
        private static final int cHk = Color.parseColor("#40000000");
        private final RectF gb = new RectF();
        private final Paint pFY = new Paint();
        private final Path ax = new Path();

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.drawPath(this.ax, this.pFY);
        }

        public gb(Context context) {
            this.gq = com.bytedance.sdk.component.adexpress.gq.pFY.gb(context);
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(@NonNull Rect rect) {
            float[] fArr;
            int i;
            int i2;
            super.onBoundsChange(rect);
            this.gb.set(rect);
            this.ax.reset();
            int iHeight = rect.height() / 2;
            Path path = this.ax;
            RectF rectF = this.gb;
            if (this.gq) {
                float f = iHeight;
                fArr = new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
            } else {
                float f2 = iHeight;
                fArr = new float[]{0.0f, 0.0f, f2, f2, f2, f2, 0.0f, 0.0f};
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            float f3 = rect.right;
            boolean z = this.gq;
            if (z) {
                i = cHk;
            } else {
                i = jK;
            }
            if (z) {
                i2 = jK;
            } else {
                i2 = cHk;
            }
            this.pFY.setShader(new LinearGradient(0.0f, 0.0f, f3, 0.0f, new int[]{i, i2}, (float[]) null, Shader.TileMode.CLAMP));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax, com.bytedance.sdk.openadsdk.core.jK.Czi, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.component.id.ax, com.bytedance.sdk.openadsdk.core.jK.Czi, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public gq(Context context, bwT bwt) {
        super(context);
        setId(520093753);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        int iPFY = Lb.pFY(context, 8.0f);
        int iPFY2 = Lb.pFY(context, 9.0f);
        int iPFY3 = Lb.pFY(context, 10.0f);
        int iPFY4 = Lb.pFY(context, 40.0f);
        com.bytedance.sdk.openadsdk.core.widget.ax axVar = new com.bytedance.sdk.openadsdk.core.widget.ax(context);
        this.Rct = axVar;
        axVar.setPadding(iPFY2, 0, iPFY2, 0);
        this.Rct.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Lb.pFY(context, 32.0f), Lb.pFY(context, 14.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, iPFY3, iPFY3);
        this.Rct.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        this.Db = axVar2;
        axVar2.setBackgroundColor(-1);
        axVar2.setId(520093758);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, Lb.pFY(context, 107.0f));
        layoutParams2.addRule(12);
        axVar2.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setOrientation(0);
        jKVar.setGravity(16);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        jKVar.setLayoutParams(layoutParams3);
        axVar2.addView(jKVar);
        ZMn zMn = new ZMn(context);
        this.cHk = zMn;
        zMn.setId(520093759);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iPFY4, iPFY4);
        layoutParams4.rightMargin = iPFY;
        layoutParams4.setMarginEnd(iPFY);
        this.cHk.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.Czi = ofk;
        ofk.setId(520093761);
        this.Czi.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = this.Czi;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk2.setEllipsize(truncateAt);
        this.Czi.setMaxLines(2);
        this.Czi.setTextColor(Color.parseColor("#161823"));
        this.Czi.setTextSize(30.0f);
        jKVar.addView(this.cHk);
        jKVar.addView(this.Czi);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar3 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(2, axVar2.getId());
        layoutParams5.addRule(10);
        axVar3.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        this.gb = gqVar;
        gqVar.setId(520093754);
        this.gb.setScaleType(ImageView.ScaleType.CENTER_CROP);
        axVar3.addView(this.gb, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.ax axVar4 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        this.pFY = axVar4;
        axVar4.setId(520093755);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 17;
        axVar3.addView(this.pFY, layoutParams6);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        this.ax = gqVar2;
        gqVar2.setId(520093756);
        axVar3.addView(this.ax, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.jK = ofk3;
        ofk3.setId(520093717);
        this.jK.setBackground(Is.gb(context, Color.parseColor("#b3000000"), 24));
        this.jK.setEllipsize(truncateAt);
        this.jK.setGravity(17);
        this.jK.setSingleLine(true);
        this.jK.setText(com.bytedance.sdk.component.utils.bwT.gb(context, "tt_video_download_apk"));
        this.jK.setTextColor(-1);
        this.jK.setTextSize(1, 16.0f);
        this.jK.setTag("open_ad_click_button_tag");
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(Lb.pFY(context, 236.0f), Lb.pFY(context, 48.0f));
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = Lb.pFY(context, 32.0f);
        axVar3.addView(this.jK, layoutParams7);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        this.ZMn = jKVar2;
        jKVar2.setOrientation(0);
        jKVar2.setGravity(16);
        jKVar2.setBackground(new gb(context));
        jKVar2.setPadding(Lb.pFY(context, 16.0f), Lb.pFY(context, 8.0f), Lb.pFY(context, 16.0f), Lb.pFY(context, 8.0f));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(10);
        layoutParams8.topMargin = Lb.pFY(context, 90.0f);
        jKVar2.setLayoutParams(layoutParams8);
        ZMn zMn2 = new ZMn(context);
        this.YM = zMn2;
        jKVar2.addView(zMn2, new LinearLayout.LayoutParams(Lb.pFY(context, 36.0f), Lb.pFY(context, 36.0f)));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.leftMargin = Lb.pFY(context, 8.0f);
        jKVar2.addView(jKVar3, layoutParams9);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk4 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.kf = ofk4;
        ofk4.setTextColor(-1);
        jKVar3.addView(ofk4, new LinearLayout.LayoutParams(-2, -2));
        YM ym = new YM(context, true);
        this.pn = ym;
        jKVar3.addView(ym, new LinearLayout.LayoutParams(-2, -2));
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, bwt);
        this.gq = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-2, Lb.pFY(context, 14.0f));
        layoutParams10.gravity = 83;
        axVar3.addView(this.gq, layoutParams10);
        addView(axVar3);
        addView(this.Rct);
        addView(axVar2);
        addView(this.Ofk);
        addView(jKVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public com.bytedance.sdk.openadsdk.core.jK.gq getAdIconView() {
        return this.YM;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public com.bytedance.sdk.openadsdk.core.jK.Ofk getAdTitleTextView() {
        return this.kf;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public com.bytedance.sdk.openadsdk.core.jK.jK getOverlayLayout() {
        return this.ZMn;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public YM getScoreBar() {
        return this.pn;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public View getUserInfo() {
        return this.Db;
    }
}
