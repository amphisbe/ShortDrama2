package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.scwang.smart.refresh.footer.classics.R$layout;
import com.scwang.smart.refresh.footer.classics.R$string;
import com.scwang.smart.refresh.footer.classics.R$styleable;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import p118ilI1ILI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements RefreshFooter {

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public static String f29237LI11;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public static String f29238LL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public static String f29239LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public static String f29240Liil1L1l;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public static String f14018iIl1il;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static String f14019lIIiIlL;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static String f14020i11LL;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public String f29241I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public String f29242I1IILIIL;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public String f29243L1iI1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public String f14021iILilI;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f29244ill1LI1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public String f29245l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public String f29246lL;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public String f14022i11i;

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f29247IL1Iii;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f29247IL1Iii = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29247IL1Iii[RefreshState.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29247IL1Iii[RefreshState.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29247IL1Iii[RefreshState.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29247IL1Iii[RefreshState.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29247IL1Iii[RefreshState.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f29244ill1LI1l = false;
        View.inflate(context, R$layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.f14010IIiI = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.f14016lliiI1 = imageView2;
        this.f14013LlIl = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlDrawableMarginRight, ILil.I1I(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        int i = R$styleable.ClassicsFooter_srlDrawableArrowSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(i, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(i, layoutParams.height);
        int i2 = R$styleable.ClassicsFooter_srlDrawableProgressSize;
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(i2, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(i2, layoutParams2.height);
        int i3 = R$styleable.ClassicsFooter_srlDrawableSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams2.height);
        this.f29234i1 = typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlFinishDuration, this.f29234i1);
        this.f14080 = p223LL1L11.ILil.f19675L11I[typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f14080.f33421IL1Iii)];
        int i4 = R$styleable.ClassicsFooter_srlDrawableArrow;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            this.f14010IIiI.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(i4));
        } else if (this.f14010IIiI.getDrawable() == null) {
            LIii1II.IL1Iii iL1Iii = new LIii1II.IL1Iii();
            this.f14014iI1iI = iL1Iii;
            iL1Iii.IL1Iii(-10066330);
            this.f14010IIiI.setImageDrawable(this.f14014iI1iI);
        }
        int i5 = R$styleable.ClassicsFooter_srlDrawableProgress;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            this.f14016lliiI1.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(i5));
        } else if (this.f14016lliiI1.getDrawable() == null) {
            p258lilli.ILil iLil = new p258lilli.ILil();
            this.f14009I1L11L = iLil;
            iLil.IL1Iii(-10066330);
            this.f14016lliiI1.setImageDrawable(this.f14009I1L11L);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f14013LlIl.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(r3, ILil.I1I(16.0f)));
        }
        int i6 = R$styleable.ClassicsFooter_srlPrimaryColor;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            super.I1I(typedArrayObtainStyledAttributes.getColor(i6, 0));
        }
        int i7 = R$styleable.ClassicsFooter_srlAccentColor;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            super.ILil(typedArrayObtainStyledAttributes.getColor(i7, 0));
        }
        int i8 = R$styleable.ClassicsFooter_srlTextPulling;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            this.f14021iILilI = typedArrayObtainStyledAttributes.getString(i8);
        } else {
            String str = f14019lIIiIlL;
            if (str != null) {
                this.f14021iILilI = str;
            } else {
                this.f14021iILilI = context.getString(R$string.srl_footer_pulling);
            }
        }
        int i9 = R$styleable.ClassicsFooter_srlTextRelease;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            this.f29241I1 = typedArrayObtainStyledAttributes.getString(i9);
        } else {
            String str2 = f14020i11LL;
            if (str2 != null) {
                this.f29241I1 = str2;
            } else {
                this.f29241I1 = context.getString(R$string.srl_footer_release);
            }
        }
        int i10 = R$styleable.ClassicsFooter_srlTextLoading;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            this.f14022i11i = typedArrayObtainStyledAttributes.getString(i10);
        } else {
            String str3 = f14018iIl1il;
            if (str3 != null) {
                this.f14022i11i = str3;
            } else {
                this.f14022i11i = context.getString(R$string.srl_footer_loading);
            }
        }
        int i11 = R$styleable.ClassicsFooter_srlTextRefreshing;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f29243L1iI1 = typedArrayObtainStyledAttributes.getString(i11);
        } else {
            String str4 = f29237LI11;
            if (str4 != null) {
                this.f29243L1iI1 = str4;
            } else {
                this.f29243L1iI1 = context.getString(R$string.srl_footer_refreshing);
            }
        }
        int i12 = R$styleable.ClassicsFooter_srlTextFinish;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.f29246lL = typedArrayObtainStyledAttributes.getString(i12);
        } else {
            String str5 = f29239LiL1;
            if (str5 != null) {
                this.f29246lL = str5;
            } else {
                this.f29246lL = context.getString(R$string.srl_footer_finish);
            }
        }
        int i13 = R$styleable.ClassicsFooter_srlTextFailed;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.f29245l1Lll = typedArrayObtainStyledAttributes.getString(i13);
        } else {
            String str6 = f29240Liil1L1l;
            if (str6 != null) {
                this.f29245l1Lll = str6;
            } else {
                this.f29245l1Lll = context.getString(R$string.srl_footer_failed);
            }
        }
        int i14 = R$styleable.ClassicsFooter_srlTextNothing;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.f29242I1IILIIL = typedArrayObtainStyledAttributes.getString(i14);
        } else {
            String str7 = f29238LL;
            if (str7 != null) {
                this.f29242I1IILIIL = str7;
            } else {
                this.f29242I1IILIIL = context.getString(R$string.srl_footer_nothing);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f14013LlIl.setText(isInEditMode() ? this.f14022i11i : this.f14021iILilI);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent, p001I1ILII1.InterfaceC1155il
    public void onStateChanged(RefreshLayout refreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        ImageView imageView = this.f14010IIiI;
        if (this.f29244ill1LI1l) {
            return;
        }
        switch (IL1Iii.f29247IL1Iii[refreshState2.ordinal()]) {
            case 1:
                imageView.setVisibility(0);
                break;
            case 2:
                break;
            case 3:
            case 4:
                imageView.setVisibility(8);
                this.f14013LlIl.setText(this.f14022i11i);
                return;
            case 5:
                this.f14013LlIl.setText(this.f29241I1);
                imageView.animate().rotation(0.0f);
                return;
            case 6:
                this.f14013LlIl.setText(this.f29243L1iI1);
                imageView.setVisibility(8);
                return;
            default:
                return;
        }
        this.f14013LlIl.setText(this.f14021iILilI);
        imageView.animate().rotation(180.0f);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshFooter
    public boolean setNoMoreData(boolean z) {
        if (this.f29244ill1LI1l == z) {
            return true;
        }
        this.f29244ill1LI1l = z;
        ImageView imageView = this.f14010IIiI;
        if (z) {
            this.f14013LlIl.setText(this.f29242I1IILIIL);
            imageView.setVisibility(8);
            return true;
        }
        this.f14013LlIl.setText(this.f14021iILilI);
        imageView.setVisibility(0);
        return true;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.f14080 == p223LL1L11.ILil.f19677lLi1LL) {
            super.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public int onFinish(RefreshLayout refreshLayout, boolean z) {
        String str;
        super.onFinish(refreshLayout, z);
        if (!this.f29244ill1LI1l) {
            TextView textView = this.f14013LlIl;
            if (z) {
                str = this.f29246lL;
            } else {
                str = this.f29245l1Lll;
            }
            textView.setText(str);
            return this.f29234i1;
        }
        return 0;
    }
}
