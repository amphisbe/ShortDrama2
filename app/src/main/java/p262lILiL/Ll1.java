package p262lILiL;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* JADX INFO: renamed from: 丨l丨ILiL.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Ll1 implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public GestureDetector f20301I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public p262lILiL.ILil f20303ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public View.OnLongClickListener f20304I;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public View.OnClickListener f20308LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public ILL f33953iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ImageView f20309iI1iI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public iILLL1 f20311iiIIi11;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final p262lILiL.I1I f33955l1Lll;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public float f20316i11i;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Interpolator f20313ill = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f20317 = 200;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f20305L11 = 1.0f;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f20307LlIl = 1.75f;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f20302IIiI = 3.0f;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f20314lliiI1 = true;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f33951LLL = false;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final Matrix f20315li11 = new Matrix();

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final Matrix f33954iIilII1 = new Matrix();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final Matrix f33952i1 = new Matrix();

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final RectF f20312ili11 = new RectF();

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final float[] f20306LIl = new float[9];

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f20310iILilI = 2;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f33949I1 = 2;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f33950L1iI1 = true;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public ImageView.ScaleType f33956lL = ImageView.ScaleType.FIT_CENTER;

    /* JADX INFO: renamed from: 丨l丨ILiL.Ll丨1$I1I */
    public class I1I implements GestureDetector.OnDoubleTapListener {
        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fM16975IIi = Ll1.this.m16975IIi();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (fM16975IIi < Ll1.this.m16982L1l()) {
                    Ll1 ll1 = Ll1.this;
                    ll1.m16990li11(ll1.m16982L1l(), x, y, true);
                } else if (fM16975IIi < Ll1.this.m16982L1l() || fM16975IIi >= Ll1.this.m16987l1IIi1()) {
                    Ll1 ll12 = Ll1.this;
                    ll12.m16990li11(ll12.m16991iILLl(), x, y, true);
                } else {
                    Ll1 ll13 = Ll1.this;
                    ll13.m16990li11(ll13.m16987l1IIi1(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        public I1I() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (Ll1.this.f20308LlLiLL != null) {
                Ll1.this.f20308LlLiLL.onClick(Ll1.this.f20309iI1iI);
            }
            RectF rectFM16988lIII = Ll1.this.m16988lIII();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Ll1.this.f33953iI != null) {
                Ll1.this.f33953iI.IL1Iii(Ll1.this.f20309iI1iI, x, y);
            }
            if (rectFM16988lIII == null) {
                return false;
            }
            if (!rectFM16988lIII.contains(x, y)) {
                Ll1.m16963Ll1(Ll1.this);
                return false;
            }
            rectFM16988lIII.width();
            rectFM16988lIII.height();
            Ll1.ILL(Ll1.this);
            return true;
        }
    }

    /* JADX INFO: renamed from: 丨l丨ILiL.Ll丨1$IL1Iii */
    public class IL1Iii implements p262lILiL.I1I {
        @Override // p262lILiL.I1I
        public void I1I(float f, float f2, float f3) {
            mo16956IL(f, f2, f3, 0.0f, 0.0f);
        }

        public IL1Iii() {
        }

        @Override // p262lILiL.I1I
        public void IL1Iii(float f, float f2, float f3, float f4) {
            Ll1 ll1 = Ll1.this;
            ll1.f20311iiIIi11 = ll1.new iILLL1(ll1.f20309iI1iI.getContext());
            iILLL1 iilll1 = Ll1.this.f20311iiIIi11;
            Ll1 ll12 = Ll1.this;
            int iLlI = ll12.llI(ll12.f20309iI1iI);
            Ll1 ll13 = Ll1.this;
            iilll1.ILil(iLlI, ll13.m16993(ll13.f20309iI1iI), (int) f3, (int) f4);
            Ll1.this.f20309iI1iI.post(Ll1.this.f20311iiIIi11);
        }

        @Override // p262lILiL.I1I
        public void ILil(float f, float f2) {
            if (Ll1.this.f20303ILLIi.Ilil()) {
                return;
            }
            Ll1.ILil(Ll1.this);
            Ll1.this.f33952i1.postTranslate(f, f2);
            Ll1.this.m169951();
            ViewParent parent = Ll1.this.f20309iI1iI.getParent();
            if (!Ll1.this.f20314lliiI1 || Ll1.this.f20303ILLIi.Ilil() || Ll1.this.f33951LLL) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((Ll1.this.f20310iILilI == 2 || ((Ll1.this.f20310iILilI == 0 && f >= 1.0f) || ((Ll1.this.f20310iILilI == 1 && f <= -1.0f) || ((Ll1.this.f33949I1 == 0 && f2 >= 1.0f) || (Ll1.this.f33949I1 == 1 && f2 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // p262lILiL.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo16956IL(float f, float f2, float f3, float f4, float f5) {
            if (Ll1.this.m16975IIi() < Ll1.this.f20302IIiI || f < 1.0f) {
                Ll1.m16969lLi1LL(Ll1.this);
                Ll1.this.f33952i1.postScale(f, f, f2, f3);
                Ll1.this.f33952i1.postTranslate(f4, f5);
                Ll1.this.m169951();
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨ILiL.Ll丨1$ILil */
    public class ILil extends GestureDetector.SimpleOnGestureListener {
        public ILil() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Ll1.m16962IiL(Ll1.this);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (Ll1.this.f20304I != null) {
                Ll1.this.f20304I.onLongClick(Ll1.this.f20309iI1iI);
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨ILiL.Ll丨1$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f20320L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final OverScroller f20322ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f20323;

        public iILLL1(Context context) {
            this.f20322ill = new OverScroller(context);
        }

        public void IL1Iii() {
            this.f20322ill.forceFinished(true);
        }

        public void ILil(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF rectFM16988lIII = Ll1.this.m16988lIII();
            if (rectFM16988lIII == null) {
                return;
            }
            int iRound3 = Math.round(-rectFM16988lIII.left);
            float f = i;
            if (f < rectFM16988lIII.width()) {
                iRound = Math.round(rectFM16988lIII.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-rectFM16988lIII.top);
            float f2 = i2;
            if (f2 < rectFM16988lIII.height()) {
                iRound2 = Math.round(rectFM16988lIII.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.f20323 = iRound3;
            this.f20320L11 = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.f20322ill.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f20322ill.isFinished() && this.f20322ill.computeScrollOffset()) {
                int currX = this.f20322ill.getCurrX();
                int currY = this.f20322ill.getCurrY();
                Ll1.this.f33952i1.postTranslate(this.f20323 - currX, this.f20320L11 - currY);
                Ll1.this.m169951();
                this.f20323 = currX;
                this.f20320L11 = currY;
                p262lILiL.IL1Iii.IL1Iii(Ll1.this.f20309iI1iI, this);
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨ILiL.Ll丨1$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final float f20324IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final long f20325L11 = System.currentTimeMillis();

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final float f20326LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final float f20327ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final float f20329;

        public lLi1LL(float f, float f2, float f3, float f4) {
            this.f20327ill = f3;
            this.f20329 = f4;
            this.f20326LlIl = f;
            this.f20324IIiI = f2;
        }

        public final float IL1Iii() {
            return Ll1.this.f20313ill.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f20325L11) * 1.0f) / Ll1.this.f20317));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fIL1Iii = IL1Iii();
            float f = this.f20326LlIl;
            Ll1.this.f33955l1Lll.I1I((f + ((this.f20324IIiI - f) * fIL1Iii)) / Ll1.this.m16975IIi(), this.f20327ill, this.f20329);
            if (fIL1Iii < 1.0f) {
                p262lILiL.IL1Iii.IL1Iii(Ll1.this.f20309iI1iI, this);
            }
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m16974ILLIi(float f) {
        iIilII1(f, false);
    }

    public void setOnMatrixChangeListener(p262lILiL.IL il2) {
    }

    public void setOnOutsidePhotoTapListener(p262lILiL.lLi1LL lli1ll) {
    }

    public void setOnPhotoTapListener(p262lILiL.iILLL1 iilll1) {
    }

    public void setOnScaleChangeListener(IiL iiL) {
    }

    public void setOnSingleFlingListener(L11I l11i) {
    }

    public void setOnViewDragListener(InterfaceC3815il interfaceC3815il) {
    }

    /* JADX INFO: renamed from: 丨l丨ILiL.Ll丨1$I丨L, reason: invalid class name */
    public static /* synthetic */ class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f33958IL1Iii;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f33958IL1Iii = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33958IL1Iii[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33958IL1Iii[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33958IL1Iii[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m16972I1L11L(float f) {
        this.f33952i1.setRotate(f % 360.0f);
        m169951();
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m16973IIiI(float f) {
        lIiI.IL1Iii(this.f20305L11, this.f20307LlIl, f);
        this.f20302IIiI = f;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public float m16975IIi() {
        return (float) Math.sqrt(((float) Math.pow(m16986ill(this.f33952i1, 0), 2.0d)) + ((float) Math.pow(m16986ill(this.f33952i1, 3), 2.0d)));
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m16976L11(boolean z) {
        this.f20314lliiI1 = z;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final Matrix m16977L111() {
        this.f33954iIilII1.set(this.f20315li11);
        this.f33954iIilII1.postConcat(this.f33952i1);
        return this.f33954iIilII1;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public void m16978LIl(boolean z) {
        this.f33950L1iI1 = z;
        iI();
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public ImageView.ScaleType m16979LIll() {
        return this.f33956lL;
    }

    public final RectF LL1IL(Matrix matrix) {
        if (this.f20309iI1iI.getDrawable() == null) {
            return null;
        }
        this.f20312ili11.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        matrix.mapRect(this.f20312ili11);
        return this.f20312ili11;
    }

    public void LLL(float f) {
        lIiI.IL1Iii(f, this.f20307LlIl, this.f20302IIiI);
        this.f20305L11 = f;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m16980LlIl(Matrix matrix) {
        this.f20309iI1iI.setImageMatrix(matrix);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m16981LlLiLL(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fLlI = llI(this.f20309iI1iI);
        float fM16993 = m16993(this.f20309iI1iI);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f20315li11.reset();
        float f = intrinsicWidth;
        float f2 = fLlI / f;
        float f3 = intrinsicHeight;
        float f4 = fM16993 / f3;
        ImageView.ScaleType scaleType = this.f33956lL;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f20315li11.postTranslate((fLlI - f) / 2.0f, (fM16993 - f3) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f2, f4);
            this.f20315li11.postScale(fMax, fMax);
            this.f20315li11.postTranslate((fLlI - (f * fMax)) / 2.0f, (fM16993 - (f3 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f2, f4));
            this.f20315li11.postScale(fMin, fMin);
            this.f20315li11.postTranslate((fLlI - (f * fMin)) / 2.0f, (fM16993 - (f3 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, fLlI, fM16993);
            if (((int) this.f20316i11i) % SubsamplingScaleImageView.ORIENTATION_180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f3, f);
            }
            int i = IL.f33958IL1Iii[this.f33956lL.ordinal()];
            if (i == 1) {
                this.f20315li11.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i == 2) {
                this.f20315li11.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i == 3) {
                this.f20315li11.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i == 4) {
                this.f20315li11.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        m16996();
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public float m16982L1l() {
        return this.f20307LlIl;
    }

    public void iI() {
        if (this.f33950L1iI1) {
            m16981LlLiLL(this.f20309iI1iI.getDrawable());
        } else {
            m16996();
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m16984iI1iI(float f) {
        this.f33952i1.postRotate(f % 360.0f);
        m169951();
    }

    public void iIilII1(float f, boolean z) {
        m16990li11(f, this.f20309iI1iI.getRight() / 2, this.f20309iI1iI.getBottom() / 2, z);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public void m16985ili11(int i) {
        this.f20317 = i;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final float m16986ill(Matrix matrix, int i) {
        matrix.getValues(this.f20306LIl);
        return this.f20306LIl[i];
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public float m16987l1IIi1() {
        return this.f20302IIiI;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m16989lliiI1(float f) {
        lIiI.IL1Iii(this.f20305L11, f, this.f20302IIiI);
        this.f20307LlIl = f;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m16990li11(float f, float f2, float f3, boolean z) {
        if (f < this.f20305L11 || f > this.f20302IIiI) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.f20309iI1iI.post(new lLi1LL(m16975IIi(), f, f2, f3));
        } else {
            this.f33952i1.setScale(f, f, f2, f3);
            m169951();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        m16981LlLiLL(this.f20309iI1iI.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            boolean r0 = r8.f33950L1iI1
            r6 = 0
            if (r0 == 0) goto Lc4
            r0 = r9
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = p262lILiL.lIiI.I1I(r0)
            if (r0 == 0) goto Lc4
            int r0 = r10.getAction()
            r7 = 1
            if (r0 == 0) goto L75
            if (r0 == r7) goto L1c
            r2 = 3
            if (r0 == r2) goto L1c
            goto L81
        L1c:
            float r0 = r8.m16975IIi()
            float r2 = r8.f20305L11
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L48
            android.graphics.RectF r0 = r8.m16988lIII()
            if (r0 == 0) goto L81
            r2 = r0
            丨l丨ILiL.Ll丨1$l丨Li1LL r0 = new 丨l丨ILiL.Ll丨1$l丨Li1LL
            r3 = r2
            float r2 = r8.m16975IIi()
            r4 = r3
            float r3 = r8.f20305L11
            r5 = r4
            float r4 = r5.centerX()
            float r5 = r5.centerY()
            r1 = r8
            r0.<init>(r2, r3, r4, r5)
            r9.post(r0)
            goto L73
        L48:
            float r0 = r8.m16975IIi()
            float r2 = r8.f20302IIiI
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L81
            android.graphics.RectF r0 = r8.m16988lIII()
            if (r0 == 0) goto L81
            r2 = r0
            丨l丨ILiL.Ll丨1$l丨Li1LL r0 = new 丨l丨ILiL.Ll丨1$l丨Li1LL
            r3 = r2
            float r2 = r8.m16975IIi()
            r4 = r3
            float r3 = r8.f20302IIiI
            r5 = r4
            float r4 = r5.centerX()
            float r5 = r5.centerY()
            r1 = r8
            r0.<init>(r2, r3, r4, r5)
            r9.post(r0)
        L73:
            r0 = r7
            goto L82
        L75:
            android.view.ViewParent r0 = r9.getParent()
            if (r0 == 0) goto L7e
            r0.requestDisallowInterceptTouchEvent(r7)
        L7e:
            r8.m16992l()
        L81:
            r0 = r6
        L82:
            丨l丨ILiL.ILil r2 = r8.f20303ILLIi
            if (r2 == 0) goto Lb8
            boolean r0 = r2.Ilil()
            丨l丨ILiL.ILil r2 = r8.f20303ILLIi
            boolean r2 = r2.m16957IL()
            丨l丨ILiL.ILil r3 = r8.f20303ILLIi
            boolean r3 = r3.m16959lLi1LL(r10)
            if (r0 != 0) goto La2
            丨l丨ILiL.ILil r0 = r8.f20303ILLIi
            boolean r0 = r0.Ilil()
            if (r0 != 0) goto La2
            r0 = r7
            goto La3
        La2:
            r0 = r6
        La3:
            if (r2 != 0) goto Laf
            丨l丨ILiL.ILil r2 = r8.f20303ILLIi
            boolean r2 = r2.m16957IL()
            if (r2 != 0) goto Laf
            r2 = r7
            goto Lb0
        Laf:
            r2 = r6
        Lb0:
            if (r0 == 0) goto Lb5
            if (r2 == 0) goto Lb5
            r6 = r7
        Lb5:
            r8.f33951LLL = r6
            r0 = r3
        Lb8:
            android.view.GestureDetector r2 = r8.f20301I1L11L
            if (r2 == 0) goto Lc3
            boolean r2 = r2.onTouchEvent(r10)
            if (r2 == 0) goto Lc3
            return r7
        Lc3:
            return r0
        Lc4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p262lILiL.Ll1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f20308LlLiLL = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f20301I1L11L.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f20304I = onLongClickListener;
    }

    public void setOnViewTapListener(ILL ill) {
        this.f33953iI = ill;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public float m16991iILLl() {
        return this.f20305L11;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m16992l() {
        iILLL1 iilll1 = this.f20311iiIIi11;
        if (iilll1 != null) {
            iilll1.IL1Iii();
            this.f20311iiIIi11 = null;
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public Matrix m16994LLlI1() {
        return this.f33954iIilII1;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m16996() {
        this.f33952i1.reset();
        m16984iI1iI(this.f20316i11i);
        m16980LlIl(m16977L111());
        m16983LlLLL();
    }

    public Ll1(ImageView imageView) {
        IL1Iii iL1Iii = new IL1Iii();
        this.f33955l1Lll = iL1Iii;
        this.f20309iI1iI = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f20316i11i = 0.0f;
        this.f20303ILLIi = new p262lILiL.ILil(imageView.getContext(), iL1Iii);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new ILil());
        this.f20301I1L11L = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new I1I());
    }

    public static /* synthetic */ p262lILiL.iILLL1 ILL(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    public static /* synthetic */ InterfaceC3815il ILil(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ L11I m16962IiL(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static /* synthetic */ p262lILiL.lLi1LL m16963Ll1(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ IiL m16969lLi1LL(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final boolean m16983LlLLL() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF rectFLL1IL = LL1IL(m16977L111());
        if (rectFLL1IL == null) {
            return false;
        }
        float fHeight = rectFLL1IL.height();
        float fWidth = rectFLL1IL.width();
        float fM16993 = m16993(this.f20309iI1iI);
        float f6 = 0.0f;
        if (fHeight <= fM16993) {
            int i = IL.f33958IL1Iii[this.f33956lL.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f4 = (fM16993 - fHeight) / 2.0f;
                    f5 = rectFLL1IL.top;
                } else {
                    f4 = fM16993 - fHeight;
                    f5 = rectFLL1IL.top;
                }
                f = f4 - f5;
            } else {
                f = -rectFLL1IL.top;
            }
            this.f33949I1 = 2;
        } else {
            float f7 = rectFLL1IL.top;
            if (f7 > 0.0f) {
                this.f33949I1 = 0;
                f = -f7;
            } else {
                float f8 = rectFLL1IL.bottom;
                if (f8 < fM16993) {
                    this.f33949I1 = 1;
                    f = fM16993 - f8;
                } else {
                    this.f33949I1 = -1;
                    f = 0.0f;
                }
            }
        }
        float fLlI = llI(this.f20309iI1iI);
        if (fWidth <= fLlI) {
            int i2 = IL.f33958IL1Iii[this.f33956lL.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f2 = (fLlI - fWidth) / 2.0f;
                    f3 = rectFLL1IL.left;
                } else {
                    f2 = fLlI - fWidth;
                    f3 = rectFLL1IL.left;
                }
                f6 = f2 - f3;
            } else {
                f6 = -rectFLL1IL.left;
            }
            this.f20310iILilI = 2;
        } else {
            float f9 = rectFLL1IL.left;
            if (f9 > 0.0f) {
                this.f20310iILilI = 0;
                f6 = -f9;
            } else {
                float f10 = rectFLL1IL.right;
                if (f10 < fLlI) {
                    f6 = fLlI - f10;
                    this.f20310iILilI = 1;
                } else {
                    this.f20310iILilI = -1;
                }
            }
        }
        this.f33952i1.postTranslate(f6, f);
        return true;
    }

    public void i1(ImageView.ScaleType scaleType) {
        if (lIiI.m16997IL(scaleType) && scaleType != this.f33956lL) {
            this.f33956lL = scaleType;
            iI();
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public RectF m16988lIII() {
        m16983LlLLL();
        return LL1IL(m16977L111());
    }

    public final int llI(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final int m16993(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m169951() {
        if (m16983LlLLL()) {
            m16980LlIl(m16977L111());
        }
    }
}
