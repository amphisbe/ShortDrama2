package com.scwang.smart.refresh.classics;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import p118ilI1ILI.ILil;
import p258lilli.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract<?>> extends SimpleComponent implements RefreshComponent {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public IL1Iii f14009I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ImageView f14010IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f14011ILLIi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f14012LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public RefreshKernel f29233LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f14013LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f29234i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f29235iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IL1Iii f14014iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29236iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f14015ili11;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public ImageView f14016lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f14017li11;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final int f14007LlLiLL = R$id.srl_classics_title;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final int f14006I = R$id.srl_classics_arrow;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final int f14008iiIIi11 = R$id.srl_classics_progress;

    public ClassicsAbstract I1I(int i) {
        this.f14017li11 = true;
        this.f29236iIilII1 = i;
        RefreshKernel refreshKernel = this.f29233LLL;
        if (refreshKernel != null) {
            refreshKernel.requestDrawBackgroundFor(this, i);
        }
        return IL1Iii();
    }

    public ClassicsAbstract IL1Iii() {
        return this;
    }

    public ClassicsAbstract ILil(int i) {
        this.f14011ILLIi = true;
        this.f14013LlIl.setTextColor(i);
        IL1Iii iL1Iii = this.f14014iI1iI;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(i);
            this.f14010IIiI.invalidateDrawable(this.f14014iI1iI);
        }
        IL1Iii iL1Iii2 = this.f14009I1L11L;
        if (iL1Iii2 != null) {
            iL1Iii2.IL1Iii(i);
            this.f14016lliiI1.invalidateDrawable(this.f14009I1L11L);
        }
        return IL1Iii();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f14017li11) {
                I1I(iArr[0]);
                this.f14017li11 = false;
            }
            if (this.f14011ILLIi) {
                return;
            }
            if (iArr.length > 1) {
                ILil(iArr[1]);
            }
            this.f14011ILLIi = false;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public int onFinish(RefreshLayout refreshLayout, boolean z) {
        ImageView imageView = this.f14016lliiI1;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.f29234i1;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onInitialized(RefreshKernel refreshKernel, int i, int i2) {
        this.f29233LLL = refreshKernel;
        refreshKernel.requestDrawBackgroundFor(this, this.f29236iIilII1);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f29235iI == 0) {
            this.f14015ili11 = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f14012LIl = paddingBottom;
            if (this.f14015ili11 == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iI1I = this.f14015ili11;
                if (iI1I == 0) {
                    iI1I = ILil.I1I(20.0f);
                }
                this.f14015ili11 = iI1I;
                int iI1I2 = this.f14012LIl;
                if (iI1I2 == 0) {
                    iI1I2 = ILil.I1I(20.0f);
                }
                this.f14012LIl = iI1I2;
                setPadding(paddingLeft, this.f14015ili11, paddingRight, iI1I2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i3 = this.f29235iI;
            if (size < i3) {
                int i4 = (size - i3) / 2;
                setPadding(getPaddingLeft(), i4, getPaddingRight(), i4);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f14015ili11, getPaddingRight(), this.f14012LIl);
        }
        super.onMeasure(i, i2);
        if (this.f29235iI == 0) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                int measuredHeight = getChildAt(i5).getMeasuredHeight();
                if (this.f29235iI < measuredHeight) {
                    this.f29235iI = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onStartAnimator(RefreshLayout refreshLayout, int i, int i2) {
        ImageView imageView = this.f14016lliiI1;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f14016lliiI1.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US);
            }
        }
    }

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29234i1 = 500;
        this.f14015ili11 = 20;
        this.f14012LIl = 20;
        this.f29235iI = 0;
        this.f14080 = p223LL1L11.ILil.f19673IL;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f14010IIiI;
        ImageView imageView2 = this.f14016lliiI1;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f14016lliiI1.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onReleased(RefreshLayout refreshLayout, int i, int i2) {
        onStartAnimator(refreshLayout, i, i2);
    }
}
