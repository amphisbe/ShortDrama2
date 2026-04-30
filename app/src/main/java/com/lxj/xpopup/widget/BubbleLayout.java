package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class BubbleLayout extends FrameLayout {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f27740I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public int f27741I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f8266I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f8267IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f8268ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int f8269I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Look f8270L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f27742L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public Rect f27743LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f8271LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public int f27744LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f27745LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public Paint f27746LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public Paint f27747Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f8272LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f8273LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f27748i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f27749iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f8274iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f27750iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public RectF f8275iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public Paint f8276iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f8277iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f8278iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f8279ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public int f27751ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Paint f8280ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public int f8281i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public boolean f8282iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public int f27752l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public int f8283lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f27753lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f8284lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f8285li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public int f82861;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f8287i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public Bitmap f8288i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Path f8289;

    public enum Look {
        LEFT(1),
        TOP(2),
        RIGHT(3),
        BOTTOM(4);

        int value;

        public static Look getType(int i) {
            return i != 1 ? i != 2 ? i != 3 ? BOTTOM : RIGHT : TOP : LEFT;
        }

        Look(int i) {
            this.value = i;
        }
    }

    public BubbleLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27754IL1Iii;

        static {
            int[] iArr = new int[Look.values().length];
            f27754IL1Iii = iArr;
            try {
                iArr[Look.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27754IL1Iii[Look.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27754IL1Iii[Look.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27754IL1Iii[Look.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public BubbleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void I1I() {
        int i = this.f8272LlIl + this.f8271LIl;
        int i2 = IL1Iii.f27754IL1Iii[this.f8270L11.ordinal()];
        if (i2 == 1) {
            setPadding(i, i, this.f27749iI + i, this.f27748i1 + i + this.f8273LlLiLL);
            return;
        }
        if (i2 == 2) {
            setPadding(i, this.f27748i1 + i, this.f27749iI + i, this.f8273LlLiLL + i);
        } else if (i2 == 3) {
            setPadding(this.f27748i1 + i, i, this.f27749iI + i, this.f8273LlLiLL + i);
        } else {
            if (i2 != 4) {
                return;
            }
            setPadding(i, i, this.f27748i1 + i + this.f27749iI, this.f8273LlLiLL + i);
        }
    }

    public final void IL1Iii() {
        this.f8270L11 = Look.BOTTOM;
        this.f8285li11 = 0;
        this.f27750iIilII1 = lLi1LL.ILL(getContext(), 10.0f);
        this.f27748i1 = lLi1LL.ILL(getContext(), 9.0f);
        this.f27749iI = 0;
        this.f8273LlLiLL = 0;
        this.f8269I = lLi1LL.ILL(getContext(), 8.0f);
        this.f8277iILilI = -1;
        this.f27740I1 = -1;
        this.f8287i11i = -1;
        this.f27742L1iI1 = -1;
        this.f27753lL = lLi1LL.ILL(getContext(), 1.0f);
        this.f27752l1Lll = lLi1LL.ILL(getContext(), 1.0f);
        this.f27741I1IILIIL = lLi1LL.ILL(getContext(), 1.0f);
        this.f27751ill1LI1l = lLi1LL.ILL(getContext(), 1.0f);
        this.f8272LlIl = lLi1LL.ILL(getContext(), 0.0f);
        this.f8279ili11 = -12303292;
        this.f8278iiIIi11 = Color.parseColor("#3b3c3d");
        this.f27744LL = 0;
        this.f8281i1I1I1l = 0;
    }

    public int getArrowDownLeftRadius() {
        return this.f27741I1IILIIL;
    }

    public int getArrowDownRightRadius() {
        return this.f27751ill1LI1l;
    }

    public int getArrowTopLeftRadius() {
        return this.f27753lL;
    }

    public int getArrowTopRightRadius() {
        return this.f27752l1Lll;
    }

    public int getBubbleColor() {
        return this.f8278iiIIi11;
    }

    public int getBubbleRadius() {
        return this.f8269I;
    }

    public int getLDR() {
        int i = this.f27742L1iI1;
        return i == -1 ? this.f8269I : i;
    }

    public int getLTR() {
        int i = this.f8277iILilI;
        return i == -1 ? this.f8269I : i;
    }

    public Look getLook() {
        return this.f8270L11;
    }

    public int getLookLength() {
        return this.f27748i1;
    }

    public int getLookPosition() {
        return this.f8285li11;
    }

    public int getLookWidth() {
        return this.f27750iIilII1;
    }

    public Paint getPaint() {
        return this.f8280ill;
    }

    public Path getPath() {
        return this.f8289;
    }

    public int getRDR() {
        int i = this.f8287i11i;
        return i == -1 ? this.f8269I : i;
    }

    public int getRTR() {
        int i = this.f27740I1;
        return i == -1 ? this.f8269I : i;
    }

    public int getShadowColor() {
        return this.f8279ili11;
    }

    public int getShadowRadius() {
        return this.f8271LIl;
    }

    public int getShadowX() {
        return this.f27749iI;
    }

    public int getShadowY() {
        return this.f8273LlLiLL;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f8285li11 = bundle.getInt("mLookPosition");
        this.f27750iIilII1 = bundle.getInt("mLookWidth");
        this.f27748i1 = bundle.getInt("mLookLength");
        this.f8279ili11 = bundle.getInt("mShadowColor");
        this.f8271LIl = bundle.getInt("mShadowRadius");
        this.f27749iI = bundle.getInt("mShadowX");
        this.f8273LlLiLL = bundle.getInt("mShadowY");
        this.f8269I = bundle.getInt("mBubbleRadius");
        this.f8277iILilI = bundle.getInt("mLTR");
        this.f27740I1 = bundle.getInt("mRTR");
        this.f8287i11i = bundle.getInt("mRDR");
        this.f27742L1iI1 = bundle.getInt("mLDR");
        this.f8272LlIl = bundle.getInt("mBubblePadding");
        this.f27753lL = bundle.getInt("mArrowTopLeftRadius");
        this.f27752l1Lll = bundle.getInt("mArrowTopRightRadius");
        this.f27741I1IILIIL = bundle.getInt("mArrowDownLeftRadius");
        this.f27751ill1LI1l = bundle.getInt("mArrowDownRightRadius");
        this.f8267IIiI = bundle.getInt("mWidth");
        this.f8284lliiI1 = bundle.getInt("mHeight");
        this.f27745LLL = bundle.getInt("mLeft");
        this.f8274iI1iI = bundle.getInt("mTop");
        this.f8266I1L11L = bundle.getInt("mRight");
        this.f8268ILLIi = bundle.getInt("mBottom");
        int i = bundle.getInt("mBubbleBgRes");
        this.f8283lIIiIlL = i;
        if (i != -1) {
            this.f8288i11LL = BitmapFactory.decodeResource(getResources(), this.f8283lIIiIlL);
        }
        this.f8281i1I1I1l = bundle.getInt("mBubbleBorderSize");
        this.f27744LL = bundle.getInt("mBubbleBorderColor");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mLookPosition", this.f8285li11);
        bundle.putInt("mLookWidth", this.f27750iIilII1);
        bundle.putInt("mLookLength", this.f27748i1);
        bundle.putInt("mShadowColor", this.f8279ili11);
        bundle.putInt("mShadowRadius", this.f8271LIl);
        bundle.putInt("mShadowX", this.f27749iI);
        bundle.putInt("mShadowY", this.f8273LlLiLL);
        bundle.putInt("mBubbleRadius", this.f8269I);
        bundle.putInt("mLTR", this.f8277iILilI);
        bundle.putInt("mRTR", this.f27740I1);
        bundle.putInt("mRDR", this.f8287i11i);
        bundle.putInt("mLDR", this.f27742L1iI1);
        bundle.putInt("mBubblePadding", this.f8272LlIl);
        bundle.putInt("mArrowTopLeftRadius", this.f27753lL);
        bundle.putInt("mArrowTopRightRadius", this.f27752l1Lll);
        bundle.putInt("mArrowDownLeftRadius", this.f27741I1IILIIL);
        bundle.putInt("mArrowDownRightRadius", this.f27751ill1LI1l);
        bundle.putInt("mWidth", this.f8267IIiI);
        bundle.putInt("mHeight", this.f8284lliiI1);
        bundle.putInt("mLeft", this.f27745LLL);
        bundle.putInt("mTop", this.f8274iI1iI);
        bundle.putInt("mRight", this.f8266I1L11L);
        bundle.putInt("mBottom", this.f8268ILLIi);
        bundle.putInt("mBubbleBgRes", this.f8283lIIiIlL);
        bundle.putInt("mBubbleBorderColor", this.f27744LL);
        bundle.putInt("mBubbleBorderSize", this.f8281i1I1I1l);
        return bundle;
    }

    public void setArrowDownLeftRadius(int i) {
        this.f27741I1IILIIL = i;
    }

    public void setArrowDownRightRadius(int i) {
        this.f27751ill1LI1l = i;
    }

    public void setArrowTopLeftRadius(int i) {
        this.f27753lL = i;
    }

    public void setArrowTopRightRadius(int i) {
        this.f27752l1Lll = i;
    }

    public void setBubbleBorderColor(int i) {
        this.f27744LL = i;
    }

    public void setBubbleBorderSize(int i) {
        this.f8281i1I1I1l = i;
    }

    public void setBubbleColor(int i) {
        this.f8278iiIIi11 = i;
    }

    public void setBubbleImageBg(Bitmap bitmap) {
        this.f8288i11LL = bitmap;
    }

    public void setBubblePadding(int i) {
        this.f8272LlIl = i;
    }

    public void setBubbleRadius(int i) {
        this.f8269I = i;
    }

    public void setLDR(int i) {
        this.f27742L1iI1 = i;
    }

    public void setLTR(int i) {
        this.f8277iILilI = i;
    }

    public void setLook(Look look) {
        this.f8270L11 = look;
        I1I();
    }

    public void setLookLength(int i) {
        this.f27748i1 = i;
        I1I();
    }

    public void setLookPosition(int i) {
        this.f8285li11 = i;
    }

    public void setLookPositionCenter(boolean z) {
        this.f8282iILiiLl = z;
    }

    public void setLookWidth(int i) {
        this.f27750iIilII1 = i;
    }

    public void setRDR(int i) {
        this.f8287i11i = i;
    }

    public void setRTR(int i) {
        this.f27740I1 = i;
    }

    public void setShadowColor(int i) {
        this.f8279ili11 = i;
    }

    public void setShadowRadius(int i) {
        this.f8271LIl = i;
    }

    public void setShadowX(int i) {
        this.f27749iI = i;
    }

    public void setShadowY(int i) {
        this.f8273LlLiLL = i;
    }

    public BubbleLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27742L1iI1 = -1;
        this.f8283lIIiIlL = -1;
        this.f8288i11LL = null;
        this.f8275iIl1il = new RectF();
        this.f27743LI11 = new Rect();
        this.f27746LiL1 = new Paint(5);
        this.f27747Liil1L1l = new Paint(5);
        this.f27744LL = ViewCompat.MEASURED_STATE_MASK;
        this.f8281i1I1I1l = 0;
        this.f8276iI1LI = new Paint(5);
        this.f82861 = 0;
        setLayerType(1, null);
        setWillNotDraw(false);
        IL1Iii();
        Paint paint = new Paint(5);
        this.f8280ill = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f8289 = new Path();
        this.f27746LiL1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public final void ILil() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        I1I();
        if (this.f8282iILiiLl) {
            Look look = this.f8270L11;
            if (look != Look.LEFT && look != Look.RIGHT) {
                i8 = this.f8267IIiI / 2;
                i9 = this.f27750iIilII1;
            } else {
                i8 = this.f8284lliiI1 / 2;
                i9 = this.f27748i1;
            }
            this.f8285li11 = i8 - (i9 / 2);
        }
        this.f8285li11 += this.f82861;
        this.f8280ill.setShadowLayer(this.f8271LIl, this.f27749iI, this.f8273LlLiLL, this.f8279ili11);
        this.f8276iI1LI.setColor(this.f27744LL);
        this.f8276iI1LI.setStrokeWidth(this.f8281i1I1I1l);
        this.f8276iI1LI.setStyle(Paint.Style.STROKE);
        int i10 = this.f8271LIl;
        int i11 = this.f27749iI;
        int i12 = 0;
        if (i11 < 0) {
            i = -i11;
        } else {
            i = 0;
        }
        int i13 = i + i10;
        Look look2 = this.f8270L11;
        if (look2 == Look.LEFT) {
            i2 = this.f27748i1;
        } else {
            i2 = 0;
        }
        this.f27745LLL = i13 + i2;
        int i14 = this.f8273LlLiLL;
        if (i14 < 0) {
            i3 = -i14;
        } else {
            i3 = 0;
        }
        int i15 = i3 + i10;
        if (look2 == Look.TOP) {
            i4 = this.f27748i1;
        } else {
            i4 = 0;
        }
        this.f8274iI1iI = i15 + i4;
        int i16 = this.f8267IIiI - i10;
        if (i11 > 0) {
            i5 = -i11;
        } else {
            i5 = 0;
        }
        int i17 = i16 + i5;
        if (look2 == Look.RIGHT) {
            i6 = this.f27748i1;
        } else {
            i6 = 0;
        }
        this.f8266I1L11L = i17 - i6;
        int i18 = this.f8284lliiI1 - i10;
        if (i14 > 0) {
            i7 = -i14;
        } else {
            i7 = 0;
        }
        int i19 = i18 + i7;
        if (look2 == Look.BOTTOM) {
            i12 = this.f27748i1;
        }
        this.f8268ILLIi = i19 - i12;
        this.f8280ill.setColor(this.f8278iiIIi11);
        this.f8289.reset();
        int i20 = this.f8285li11;
        int i21 = this.f27748i1 + i20;
        int i22 = this.f8268ILLIi;
        if (i21 > i22) {
            i20 = i22 - this.f27750iIilII1;
        }
        int iMax = Math.max(i20, this.f8271LIl);
        int i23 = this.f8285li11;
        int i24 = this.f27748i1 + i23;
        int i25 = this.f8266I1L11L;
        if (i24 > i25) {
            i23 = i25 - this.f27750iIilII1;
        }
        int iMax2 = Math.max(i23, this.f8271LIl);
        int i26 = IL1Iii.f27754IL1Iii[this.f8270L11.ordinal()];
        if (i26 != 1) {
            if (i26 != 2) {
                if (i26 != 3) {
                    if (i26 == 4) {
                        if (iMax >= getRTR() + this.f27741I1IILIIL) {
                            this.f8289.moveTo(this.f8266I1L11L, iMax - r2);
                            Path path = this.f8289;
                            int i27 = this.f27741I1IILIIL;
                            int i28 = this.f27748i1;
                            int i29 = this.f27750iIilII1;
                            path.rCubicTo(0.0f, i27, i28, ((i29 / 2.0f) - this.f27753lL) + i27, i28, (i29 / 2.0f) + i27);
                        } else {
                            this.f8289.moveTo(this.f8266I1L11L + this.f27748i1, iMax + (this.f27750iIilII1 / 2.0f));
                        }
                        int i30 = this.f27750iIilII1 + iMax;
                        int rdr = this.f8268ILLIi - getRDR();
                        int i31 = this.f27751ill1LI1l;
                        if (i30 < rdr - i31) {
                            Path path2 = this.f8289;
                            float f = this.f27752l1Lll;
                            int i32 = this.f27748i1;
                            int i33 = this.f27750iIilII1;
                            path2.rCubicTo(0.0f, f, -i32, i33 / 2.0f, -i32, (i33 / 2.0f) + i31);
                            this.f8289.lineTo(this.f8266I1L11L, this.f8268ILLIi - getRDR());
                        }
                        this.f8289.quadTo(this.f8266I1L11L, this.f8268ILLIi, r2 - getRDR(), this.f8268ILLIi);
                        this.f8289.lineTo(this.f27745LLL + getLDR(), this.f8268ILLIi);
                        Path path3 = this.f8289;
                        int i34 = this.f27745LLL;
                        path3.quadTo(i34, this.f8268ILLIi, i34, r4 - getLDR());
                        this.f8289.lineTo(this.f27745LLL, this.f8274iI1iI + getLTR());
                        this.f8289.quadTo(this.f27745LLL, this.f8274iI1iI, r2 + getLTR(), this.f8274iI1iI);
                        this.f8289.lineTo(this.f8266I1L11L - getRTR(), this.f8274iI1iI);
                        if (iMax >= getRTR() + this.f27741I1IILIIL) {
                            Path path4 = this.f8289;
                            int i35 = this.f8266I1L11L;
                            path4.quadTo(i35, this.f8274iI1iI, i35, r3 + getRTR());
                        } else {
                            this.f8289.quadTo(this.f8266I1L11L, this.f8274iI1iI, r2 + this.f27748i1, iMax + (this.f27750iIilII1 / 2.0f));
                        }
                    }
                } else {
                    if (iMax >= getLTR() + this.f27751ill1LI1l) {
                        this.f8289.moveTo(this.f27745LLL, iMax - r2);
                        Path path5 = this.f8289;
                        int i36 = this.f27751ill1LI1l;
                        int i37 = this.f27748i1;
                        int i38 = this.f27750iIilII1;
                        path5.rCubicTo(0.0f, i36, -i37, ((i38 / 2.0f) - this.f27752l1Lll) + i36, -i37, (i38 / 2.0f) + i36);
                    } else {
                        this.f8289.moveTo(this.f27745LLL - this.f27748i1, iMax + (this.f27750iIilII1 / 2.0f));
                    }
                    int i39 = this.f27750iIilII1 + iMax;
                    int ldr = this.f8268ILLIi - getLDR();
                    int i40 = this.f27741I1IILIIL;
                    if (i39 < ldr - i40) {
                        Path path6 = this.f8289;
                        float f2 = this.f27753lL;
                        int i41 = this.f27748i1;
                        int i42 = this.f27750iIilII1;
                        path6.rCubicTo(0.0f, f2, i41, i42 / 2.0f, i41, (i42 / 2.0f) + i40);
                        this.f8289.lineTo(this.f27745LLL, this.f8268ILLIi - getLDR());
                    }
                    this.f8289.quadTo(this.f27745LLL, this.f8268ILLIi, r2 + getLDR(), this.f8268ILLIi);
                    this.f8289.lineTo(this.f8266I1L11L - getRDR(), this.f8268ILLIi);
                    Path path7 = this.f8289;
                    int i43 = this.f8266I1L11L;
                    path7.quadTo(i43, this.f8268ILLIi, i43, r4 - getRDR());
                    this.f8289.lineTo(this.f8266I1L11L, this.f8274iI1iI + getRTR());
                    this.f8289.quadTo(this.f8266I1L11L, this.f8274iI1iI, r2 - getRTR(), this.f8274iI1iI);
                    this.f8289.lineTo(this.f27745LLL + getLTR(), this.f8274iI1iI);
                    if (iMax >= getLTR() + this.f27751ill1LI1l) {
                        Path path8 = this.f8289;
                        int i44 = this.f27745LLL;
                        path8.quadTo(i44, this.f8274iI1iI, i44, r3 + getLTR());
                    } else {
                        this.f8289.quadTo(this.f27745LLL, this.f8274iI1iI, r2 - this.f27748i1, iMax + (this.f27750iIilII1 / 2.0f));
                    }
                }
            } else {
                if (iMax2 >= getLTR() + this.f27741I1IILIIL) {
                    this.f8289.moveTo(iMax2 - r1, this.f8274iI1iI);
                    Path path9 = this.f8289;
                    int i45 = this.f27741I1IILIIL;
                    int i46 = this.f27750iIilII1;
                    int i47 = this.f27748i1;
                    path9.rCubicTo(i45, 0.0f, ((i46 / 2.0f) - this.f27753lL) + i45, -i47, (i46 / 2.0f) + i45, -i47);
                } else {
                    this.f8289.moveTo(iMax2 + (this.f27750iIilII1 / 2.0f), this.f8274iI1iI - this.f27748i1);
                }
                int i48 = this.f27750iIilII1 + iMax2;
                int rtr = this.f8266I1L11L - getRTR();
                int i49 = this.f27751ill1LI1l;
                if (i48 < rtr - i49) {
                    Path path10 = this.f8289;
                    float f3 = this.f27752l1Lll;
                    int i50 = this.f27750iIilII1;
                    int i51 = this.f27748i1;
                    path10.rCubicTo(f3, 0.0f, i50 / 2.0f, i51, (i50 / 2.0f) + i49, i51);
                    this.f8289.lineTo(this.f8266I1L11L - getRTR(), this.f8274iI1iI);
                }
                Path path11 = this.f8289;
                int i52 = this.f8266I1L11L;
                path11.quadTo(i52, this.f8274iI1iI, i52, r4 + getRTR());
                this.f8289.lineTo(this.f8266I1L11L, this.f8268ILLIi - getRDR());
                this.f8289.quadTo(this.f8266I1L11L, this.f8268ILLIi, r1 - getRDR(), this.f8268ILLIi);
                this.f8289.lineTo(this.f27745LLL + getLDR(), this.f8268ILLIi);
                Path path12 = this.f8289;
                int i53 = this.f27745LLL;
                path12.quadTo(i53, this.f8268ILLIi, i53, r4 - getLDR());
                this.f8289.lineTo(this.f27745LLL, this.f8274iI1iI + getLTR());
                if (iMax2 >= getLTR() + this.f27741I1IILIIL) {
                    this.f8289.quadTo(this.f27745LLL, this.f8274iI1iI, r1 + getLTR(), this.f8274iI1iI);
                } else {
                    this.f8289.quadTo(this.f27745LLL, this.f8274iI1iI, iMax2 + (this.f27750iIilII1 / 2.0f), r3 - this.f27748i1);
                }
            }
        } else {
            if (iMax2 >= getLDR() + this.f27751ill1LI1l) {
                this.f8289.moveTo(iMax2 - r1, this.f8268ILLIi);
                Path path13 = this.f8289;
                int i54 = this.f27751ill1LI1l;
                int i55 = this.f27750iIilII1;
                int i56 = this.f27748i1;
                path13.rCubicTo(i54, 0.0f, ((i55 / 2.0f) - this.f27752l1Lll) + i54, i56, (i55 / 2.0f) + i54, i56);
            } else {
                this.f8289.moveTo(iMax2 + (this.f27750iIilII1 / 2.0f), this.f8268ILLIi + this.f27748i1);
            }
            int i57 = this.f27750iIilII1 + iMax2;
            int rdr2 = this.f8266I1L11L - getRDR();
            int i58 = this.f27741I1IILIIL;
            if (i57 < rdr2 - i58) {
                Path path14 = this.f8289;
                float f4 = this.f27753lL;
                int i59 = this.f27750iIilII1;
                int i60 = this.f27748i1;
                path14.rCubicTo(f4, 0.0f, i59 / 2.0f, -i60, (i59 / 2.0f) + i58, -i60);
                this.f8289.lineTo(this.f8266I1L11L - getRDR(), this.f8268ILLIi);
            }
            Path path15 = this.f8289;
            int i61 = this.f8266I1L11L;
            path15.quadTo(i61, this.f8268ILLIi, i61, r4 - getRDR());
            this.f8289.lineTo(this.f8266I1L11L, this.f8274iI1iI + getRTR());
            this.f8289.quadTo(this.f8266I1L11L, this.f8274iI1iI, r1 - getRTR(), this.f8274iI1iI);
            this.f8289.lineTo(this.f27745LLL + getLTR(), this.f8274iI1iI);
            Path path16 = this.f8289;
            int i62 = this.f27745LLL;
            path16.quadTo(i62, this.f8274iI1iI, i62, r4 + getLTR());
            this.f8289.lineTo(this.f27745LLL, this.f8268ILLIi - getLDR());
            if (iMax2 >= getLDR() + this.f27751ill1LI1l) {
                this.f8289.quadTo(this.f27745LLL, this.f8268ILLIi, r1 + getLDR(), this.f8268ILLIi);
            } else {
                this.f8289.quadTo(this.f27745LLL, this.f8268ILLIi, iMax2 + (this.f27750iIilII1 / 2.0f), r3 + this.f27748i1);
            }
        }
        this.f8289.close();
    }

    @Override // android.view.View
    public void invalidate() {
        ILil();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f8289, this.f8280ill);
        if (this.f8288i11LL != null) {
            this.f8289.computeBounds(this.f8275iIl1il, true);
            int iSaveLayer = canvas.saveLayer(this.f8275iIl1il, null, 31);
            canvas.drawPath(this.f8289, this.f27747Liil1L1l);
            float fWidth = this.f8275iIl1il.width() / this.f8275iIl1il.height();
            if (fWidth > (this.f8288i11LL.getWidth() * 1.0f) / this.f8288i11LL.getHeight()) {
                int height = (int) ((this.f8288i11LL.getHeight() - (this.f8288i11LL.getWidth() / fWidth)) / 2.0f);
                this.f27743LI11.set(0, height, this.f8288i11LL.getWidth(), ((int) (this.f8288i11LL.getWidth() / fWidth)) + height);
            } else {
                int width = (int) ((this.f8288i11LL.getWidth() - (this.f8288i11LL.getHeight() * fWidth)) / 2.0f);
                this.f27743LI11.set(width, 0, ((int) (this.f8288i11LL.getHeight() * fWidth)) + width, this.f8288i11LL.getHeight());
            }
            canvas.drawBitmap(this.f8288i11LL, this.f27743LI11, this.f8275iIl1il, this.f27746LiL1);
            canvas.restoreToCount(iSaveLayer);
        }
        if (this.f8281i1I1I1l != 0) {
            canvas.drawPath(this.f8289, this.f8276iI1LI);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8267IIiI = i;
        this.f8284lliiI1 = i2;
        ILil();
    }

    @Override // android.view.View
    public void postInvalidate() {
        ILil();
        super.postInvalidate();
    }

    public void setArrowRadius(int i) {
        setArrowDownLeftRadius(i);
        setArrowDownRightRadius(i);
        setArrowTopLeftRadius(i);
        setArrowTopRightRadius(i);
    }

    public void setBubbleImageBgRes(int i) {
        this.f8288i11LL = BitmapFactory.decodeResource(getResources(), i);
    }
}
