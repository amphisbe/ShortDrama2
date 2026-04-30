package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import com.scwang.smart.refresh.header.material.CircleImageView;
import com.scwang.smart.refresh.header.material.R$styleable;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import p223LL1L11.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class MaterialHeader extends SimpleComponent implements RefreshHeader {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f14023I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f14024IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Path f14025ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public p033IilL.IL1Iii f29248LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f14026LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f29249i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f14027iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public RefreshState f29250iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f14028ili11;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public ImageView f14029lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Paint f14030li11;

    public MaterialHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.f14030li11.setColor(iArr[0]);
        }
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f29251IL1Iii;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f29251IL1Iii = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29251IL1Iii[RefreshState.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29251IL1Iii[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29251IL1Iii[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f29249i1 = false;
        this.f14028ili11 = true;
        this.f14080 = ILil.f19674IiL;
        setMinimumHeight(p118ilI1ILI.ILil.I1I(100.0f));
        p033IilL.IL1Iii iL1Iii = new p033IilL.IL1Iii(this);
        this.f29248LLL = iL1Iii;
        iL1Iii.Ilil(-16737844, -48060, -10053376, -5609780, -30720);
        CircleImageView circleImageView = new CircleImageView(context, -328966);
        this.f14029lliiI1 = circleImageView;
        circleImageView.setImageDrawable(this.f29248LLL);
        this.f14029lliiI1.setAlpha(0.0f);
        addView(this.f14029lliiI1);
        this.f14024IIiI = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.f14025ILLIi = new Path();
        Paint paint = new Paint();
        this.f14030li11 = paint;
        paint.setAntiAlias(true);
        this.f14030li11.setStyle(Paint.Style.FILL);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialHeader);
        this.f29249i1 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialHeader_srlShowBezierWave, this.f29249i1);
        this.f14028ili11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialHeader_srlScrollableWhenRefreshing, this.f14028ili11);
        this.f14030li11.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialHeader_srlPrimaryColor, -15614977));
        int i = R$styleable.MaterialHeader_srlShadowRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i)) {
            this.f14030li11.setShadowLayer(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i, 0), 0.0f, 0.0f, typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialHeader_mhShadowColor, ViewCompat.MEASURED_STATE_MASK));
            setLayerType(1, null);
        }
        this.f29249i1 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialHeader_mhShowBezierWave, this.f29249i1);
        this.f14028ili11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialHeader_mhScrollableWhenRefreshing, this.f14028ili11);
        int i2 = R$styleable.MaterialHeader_mhPrimaryColor;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            this.f14030li11.setColor(typedArrayObtainStyledAttributes.getColor(i2, -15614977));
        }
        int i3 = R$styleable.MaterialHeader_mhShadowRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            this.f14030li11.setShadowLayer(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i3, 0), 0.0f, 0.0f, typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialHeader_mhShadowColor, ViewCompat.MEASURED_STATE_MASK));
            setLayerType(1, null);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f29249i1) {
            this.f14025ILLIi.reset();
            this.f14025ILLIi.lineTo(0.0f, this.f14023I1L11L);
            this.f14025ILLIi.quadTo(getMeasuredWidth() / 2.0f, this.f14023I1L11L + (this.f14027iI1iI * 1.9f), getMeasuredWidth(), this.f14023I1L11L);
            this.f14025ILLIi.lineTo(getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.f14025ILLIi, this.f14030li11);
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public int onFinish(RefreshLayout refreshLayout, boolean z) {
        ImageView imageView = this.f14029lliiI1;
        this.f29248LLL.stop();
        imageView.animate().scaleX(0.0f).scaleY(0.0f);
        this.f14026LlIl = true;
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onInitialized(RefreshKernel refreshKernel, int i, int i2) {
        if (!this.f29249i1) {
            refreshKernel.requestDefaultTranslationContentFor(this, false);
        }
        if (isInEditMode()) {
            int i3 = i / 2;
            this.f14023I1L11L = i3;
            this.f14027iI1iI = i3;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        RefreshState refreshState = this.f29250iIilII1;
        RefreshState refreshState2 = RefreshState.Refreshing;
        if (refreshState == refreshState2) {
            return;
        }
        if (this.f29249i1) {
            this.f14023I1L11L = Math.min(i, i2);
            this.f14027iI1iI = Math.max(0, i - i2);
            postInvalidate();
        }
        if (z || !(this.f29248LLL.isRunning() || this.f14026LlIl)) {
            if (this.f29250iIilII1 != refreshState2) {
                float f2 = i2;
                float fMax = (((float) Math.max(((double) Math.min(1.0f, Math.abs((i * 1.0f) / f2))) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                double dMax = Math.max(0.0f, Math.min(Math.abs(i) - i2, f2 * 2.0f) / f2) / 4.0f;
                float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
                this.f29248LLL.ILL(true);
                this.f29248LLL.m1171L11I(0.0f, Math.min(0.8f, fMax * 0.8f));
                this.f29248LLL.m1168IL(Math.min(1.0f, fMax));
                this.f29248LLL.m1174lLi1LL((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
            }
            ImageView imageView = this.f14029lliiI1;
            float f3 = i;
            imageView.setTranslationY(Math.min(f3, (f3 / 2.0f) + (this.f14024IIiI / 2.0f)));
            imageView.setAlpha(Math.min(1.0f, (f3 * 4.0f) / this.f14024IIiI));
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onReleased(RefreshLayout refreshLayout, int i, int i2) {
        this.f29248LLL.start();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent, p001I1ILII1.InterfaceC1155il
    public void onStateChanged(RefreshLayout refreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        ImageView imageView = this.f14029lliiI1;
        this.f29250iIilII1 = refreshState2;
        if (IL1Iii.f29251IL1Iii[refreshState2.ordinal()] != 4) {
            return;
        }
        this.f14026LlIl = false;
        imageView.setVisibility(0);
        imageView.setTranslationY(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (getChildCount() == 0) {
            return;
        }
        ImageView imageView = this.f14029lliiI1;
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        if (isInEditMode() && (i5 = this.f14023I1L11L) > 0) {
            int i6 = i5 - (measuredHeight / 2);
            int i7 = measuredWidth / 2;
            int i8 = measuredWidth2 / 2;
            imageView.layout(i7 - i8, i6, i7 + i8, measuredHeight + i6);
            this.f29248LLL.ILL(true);
            this.f29248LLL.m1171L11I(0.0f, 0.8f);
            this.f29248LLL.m1168IL(1.0f);
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
            return;
        }
        int i9 = measuredWidth / 2;
        int i10 = measuredWidth2 / 2;
        imageView.layout(i9 - i10, -measuredHeight, i9 + i10, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.f14029lliiI1.measure(View.MeasureSpec.makeMeasureSpec(this.f14024IIiI, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f14024IIiI, 1073741824));
    }
}
