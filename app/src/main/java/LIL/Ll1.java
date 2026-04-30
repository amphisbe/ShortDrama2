package LIL;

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

/* JADX INFO: renamed from: LIL.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Ll1 implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public static float f22459LL = 4.0f;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static float f1333iI1LI = 1.0f;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public static float f1334i1I1I1l = 2.5f;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public static int f13351 = 200;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public float f22460I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public boolean f22461I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public GestureDetector f1336I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public LIL.ILil f1338ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public iILLL1 f1339I;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f22462L1iI1;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public float f22465LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public float f22466Liil1L1l;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public View.OnLongClickListener f1343LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public View.OnClickListener f22468iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ImageView f1344iI1iI;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f22470ill1LI1l;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f22472lL;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f1353i11i;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Interpolator f1349ill = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f1355 = f13351;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f1340L11 = f1333iI1LI;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f1342LlIl = f1334i1I1I1l;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f1337IIiI = f22459LL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f1351lliiI1 = true;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f22464LLL = false;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final Matrix f1352li11 = new Matrix();

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final Matrix f22469iIilII1 = new Matrix();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final Matrix f22467i1 = new Matrix();

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final RectF f1348ili11 = new RectF();

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final float[] f1341LIl = new float[9];

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f1347iiIIi11 = 2;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f1346iILilI = 2;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public boolean f22471l1Lll = false;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean f1350lIIiIlL = true;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean f1354i11LL = false;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public ImageView.ScaleType f1345iIl1il = ImageView.ScaleType.FIT_CENTER;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public LIL.I1I f22463LI11 = new IL1Iii();

    /* JADX INFO: renamed from: LIL.Ll丨1$I1I */
    public class I1I implements GestureDetector.OnDoubleTapListener {
        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fM2008LIll = Ll1.this.m2008LIll();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (fM2008LIll < Ll1.this.m2020iILLl()) {
                    Ll1 ll1 = Ll1.this;
                    ll1.iIilII1(ll1.m2020iILLl(), x, y, true);
                } else if (fM2008LIll < Ll1.this.m2020iILLl() || fM2008LIll >= Ll1.this.m2011L1l()) {
                    Ll1 ll12 = Ll1.this;
                    ll12.iIilII1(ll12.m2004IIi(), x, y, true);
                } else {
                    Ll1 ll13 = Ll1.this;
                    ll13.iIilII1(ll13.m2011L1l(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return true;
        }

        public I1I() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (Ll1.this.f22468iI != null) {
                Ll1.this.f22468iI.onClick(Ll1.this.f1344iI1iI);
            }
            RectF rectFLL1IL = Ll1.this.LL1IL();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Ll1.m1993lIiI(Ll1.this);
            if (rectFLL1IL == null) {
                return false;
            }
            if (!rectFLL1IL.contains(x, y)) {
                Ll1.Lil(Ll1.this);
                return false;
            }
            rectFLL1IL.width();
            rectFLL1IL.height();
            Ll1.m1987ILl(Ll1.this);
            return true;
        }
    }

    /* JADX INFO: renamed from: LIL.Ll丨1$IL1Iii */
    public class IL1Iii implements LIL.I1I {
        public IL1Iii() {
        }

        @Override // LIL.I1I
        public void I1I(float f, float f2, float f3) {
            if (Ll1.this.m2008LIll() < Ll1.this.f1337IIiI || f < 1.0f) {
                Ll1.m1989IiL(Ll1.this);
                Ll1.this.f22467i1.postScale(f, f, f2, f3);
                Ll1.this.m2012LlLLL();
            }
        }

        @Override // LIL.I1I
        public void IL1Iii(float f, float f2, float f3, float f4) {
            Ll1 ll1 = Ll1.this;
            ll1.f1339I = ll1.new iILLL1(ll1.f1344iI1iI.getContext());
            iILLL1 iilll1 = Ll1.this.f1339I;
            Ll1 ll12 = Ll1.this;
            int iM2016l1IIi1 = ll12.m2016l1IIi1(ll12.f1344iI1iI);
            Ll1 ll13 = Ll1.this;
            iilll1.ILil(iM2016l1IIi1, ll13.llI(ll13.f1344iI1iI), (int) f3, (int) f4);
            Ll1.this.f1344iI1iI.post(Ll1.this.f1339I);
        }

        @Override // LIL.I1I
        public void ILil(float f, float f2) {
            if (Ll1.this.f1338ILLIi.Ilil()) {
                return;
            }
            Ll1.ILil(Ll1.this);
            Ll1.this.f22467i1.postTranslate(f, f2);
            Ll1.this.m2012LlLLL();
            Ll1 ll1 = Ll1.this;
            ll1.f1353i11i = ll1.f1346iILilI == 0 && Ll1.this.m2008LIll() != 1.0f;
            Ll1 ll12 = Ll1.this;
            ll12.f22462L1iI1 = ll12.f1346iILilI == 1 && Ll1.this.m2008LIll() != 1.0f;
            Ll1 ll13 = Ll1.this;
            ll13.f22472lL = ll13.f1347iiIIi11 == 0 && Ll1.this.m2008LIll() != 1.0f;
            Ll1 ll14 = Ll1.this;
            ll14.f22471l1Lll = ll14.f1347iiIIi11 == 1 && Ll1.this.m2008LIll() != 1.0f;
            ViewParent parent = Ll1.this.f1344iI1iI.getParent();
            if (parent == null) {
                return;
            }
            if (!Ll1.this.f1351lliiI1 || Ll1.this.f1338ILLIi.Ilil() || Ll1.this.f22464LLL) {
                if (Ll1.this.f1347iiIIi11 == 2 && Ll1.this.f1354i11LL && Ll1.this.f22470ill1LI1l) {
                    parent.requestDisallowInterceptTouchEvent(false);
                    return;
                }
                if ((Ll1.this.f1347iiIIi11 != 1 && Ll1.this.f1347iiIIi11 != 0) || Ll1.this.f1354i11LL || Ll1.this.f22470ill1LI1l) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                } else {
                    parent.requestDisallowInterceptTouchEvent(false);
                    return;
                }
            }
            if ((Ll1.this.f1347iiIIi11 == 2 && !Ll1.this.f1354i11LL) || ((Ll1.this.f1347iiIIi11 == 0 && f >= 0.0f && Ll1.this.f22470ill1LI1l) || (Ll1.this.f1347iiIIi11 == 1 && f <= -0.0f && Ll1.this.f22470ill1LI1l))) {
                parent.requestDisallowInterceptTouchEvent(false);
                return;
            }
            if (Ll1.this.f1346iILilI != 2 || !Ll1.this.f22461I1IILIIL) {
                Ll1 ll15 = Ll1.this;
                if ((!ll15.f1353i11i || f2 <= 0.0f || !ll15.f22461I1IILIIL) && (!ll15.f22462L1iI1 || f2 >= 0.0f || !ll15.f22461I1IILIIL)) {
                    if (ll15.f1354i11LL) {
                        if ((Ll1.this.f1346iILilI == 0 && f2 > 0.0f && Ll1.this.f22461I1IILIIL) || (Ll1.this.f1346iILilI == 1 && f2 < 0.0f && Ll1.this.f22461I1IILIIL)) {
                            parent.requestDisallowInterceptTouchEvent(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    /* JADX INFO: renamed from: LIL.Ll丨1$ILil */
    public class ILil extends GestureDetector.SimpleOnGestureListener {
        public ILil() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Ll1.m1997il(Ll1.this);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (Ll1.this.f1343LlLiLL != null) {
                Ll1.this.f1343LlLiLL.onLongClick(Ll1.this.f1344iI1iI);
            }
        }
    }

    /* JADX INFO: renamed from: LIL.Ll丨1$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f1358L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final OverScroller f1360ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f1361;

        public iILLL1(Context context) {
            this.f1360ill = new OverScroller(context);
        }

        public void IL1Iii() {
            this.f1360ill.forceFinished(true);
        }

        public void ILil(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF rectFLL1IL = Ll1.this.LL1IL();
            if (rectFLL1IL == null) {
                return;
            }
            int iRound3 = Math.round(-rectFLL1IL.left);
            float f = i;
            if (f < rectFLL1IL.width()) {
                iRound = Math.round(rectFLL1IL.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-rectFLL1IL.top);
            float f2 = i2;
            if (f2 < rectFLL1IL.height()) {
                iRound2 = Math.round(rectFLL1IL.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.f1361 = iRound3;
            this.f1358L11 = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.f1360ill.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f1360ill.isFinished() && this.f1360ill.computeScrollOffset()) {
                int currX = this.f1360ill.getCurrX();
                int currY = this.f1360ill.getCurrY();
                Ll1.this.f22467i1.postTranslate(this.f1361 - currX, this.f1358L11 - currY);
                Ll1.this.m2012LlLLL();
                this.f1361 = currX;
                this.f1358L11 = currY;
                LIL.IL1Iii.IL1Iii(Ll1.this.f1344iI1iI, this);
            }
        }
    }

    /* JADX INFO: renamed from: LIL.Ll丨1$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final float f1362IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final long f1363L11 = System.currentTimeMillis();

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final float f1364LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final float f1365ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final float f1367;

        public lLi1LL(float f, float f2, float f3, float f4) {
            this.f1365ill = f3;
            this.f1367 = f4;
            this.f1364LlIl = f;
            this.f1362IIiI = f2;
        }

        public final float IL1Iii() {
            return Ll1.this.f1349ill.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f1363L11) * 1.0f) / Ll1.this.f1355));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fIL1Iii = IL1Iii();
            float f = this.f1364LlIl;
            Ll1.this.f22463LI11.I1I((f + ((this.f1362IIiI - f) * fIL1Iii)) / Ll1.this.m2008LIll(), this.f1365ill, this.f1367);
            if (fIL1Iii < 1.0f) {
                LIL.IL1Iii.IL1Iii(Ll1.this.f1344iI1iI, this);
            }
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m2019li11(float f) {
        i1(f, false);
    }

    public void setOnMatrixChangeListener(LIL.IL il2) {
    }

    public void setOnOutsidePhotoTapListener(LIL.lLi1LL lli1ll) {
    }

    public void setOnPhotoTapListener(LIL.iILLL1 iilll1) {
    }

    public void setOnScaleChangeListener(IiL iiL) {
    }

    public void setOnSingleFlingListener(L11I l11i) {
    }

    public void setOnViewDragListener(InterfaceC1256il interfaceC1256il) {
    }

    public void setOnViewTapListener(ILL ill) {
    }

    /* JADX INFO: renamed from: LIL.Ll丨1$I丨L, reason: invalid class name */
    public static /* synthetic */ class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f22474IL1Iii;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f22474IL1Iii = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22474IL1Iii[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22474IL1Iii[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22474IL1Iii[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m2000I1L11L(float f) {
        this.f22467i1.postRotate(f % 360.0f);
        m2012LlLLL();
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m2001IIiI(Matrix matrix) {
        this.f1344iI1iI.setImageMatrix(matrix);
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m2002ILLIi(float f) {
        this.f22467i1.setRotate(f % 360.0f);
        m2012LlLLL();
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final void m2003I(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fM2016l1IIi1 = m2016l1IIi1(this.f1344iI1iI);
        float fLlI = llI(this.f1344iI1iI);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f1352li11.reset();
        float f = intrinsicWidth;
        float f2 = fM2016l1IIi1 / f;
        float f3 = intrinsicHeight;
        float f4 = fLlI / f3;
        ImageView.ScaleType scaleType = this.f1345iIl1il;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f1352li11.postTranslate((fM2016l1IIi1 - f) / 2.0f, (fLlI - f3) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f2, f4);
            this.f1352li11.postScale(fMax, fMax);
            this.f1352li11.postTranslate((fM2016l1IIi1 - (f * fMax)) / 2.0f, (fLlI - (f3 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f2, f4));
            this.f1352li11.postScale(fMin, fMin);
            this.f1352li11.postTranslate((fM2016l1IIi1 - (f * fMin)) / 2.0f, (fLlI - (f3 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, fM2016l1IIi1, fLlI);
            if (((int) this.f22460I1) % SubsamplingScaleImageView.ORIENTATION_180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f3, f);
            }
            int i = IL.f22474IL1Iii[this.f1345iIl1il.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.f1352li11.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i == 3) {
                    this.f1352li11.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i == 4) {
                    this.f1352li11.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            } else if ((f3 * 1.0f) / f > (fLlI * 1.0f) / fM2016l1IIi1) {
                this.f1354i11LL = true;
                this.f1352li11.setRectToRect(rectF, new RectF(0.0f, 0.0f, fM2016l1IIi1, f3 * f2), Matrix.ScaleToFit.START);
            } else {
                this.f1352li11.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            }
        }
        m2005L11();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public float m2004IIi() {
        return this.f1340L11;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m2005L11() {
        this.f22467i1.reset();
        m2000I1L11L(this.f22460I1);
        m2001IIiI(m2022LLlI1());
        m2017lIII();
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final RectF m2006L111(Matrix matrix) {
        if (this.f1344iI1iI.getDrawable() == null) {
            return null;
        }
        this.f1348ili11.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        matrix.mapRect(this.f1348ili11);
        return this.f1348ili11;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public void m2007LIl(int i) {
        this.f1355 = i;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public float m2008LIll() {
        return (float) Math.sqrt(((float) Math.pow(m2024(this.f22467i1, 0), 2.0d)) + ((float) Math.pow(m2024(this.f22467i1, 3), 2.0d)));
    }

    public void LLL(float f) {
        lIiI.IL1Iii(this.f1340L11, f, this.f1337IIiI);
        this.f1342LlIl = f;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m2009LlIl(boolean z) {
        this.f1351lliiI1 = z;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m2010LlLiLL() {
        if (this.f1350lIIiIlL) {
            m2003I(this.f1344iI1iI.getDrawable());
        } else {
            m2005L11();
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public float m2011L1l() {
        return this.f1337IIiI;
    }

    public void i1(float f, boolean z) {
        iIilII1(f, this.f1344iI1iI.getRight() / 2, this.f1344iI1iI.getBottom() / 2, z);
    }

    public void iI(boolean z) {
        this.f1350lIIiIlL = z;
        m2010LlLiLL();
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m2013iI1iI(float f) {
        lIiI.IL1Iii(f, this.f1342LlIl, this.f1337IIiI);
        this.f1340L11 = f;
    }

    public void iIilII1(float f, float f2, float f3, boolean z) {
        if (z) {
            this.f1344iI1iI.post(new lLi1LL(m2008LIll(), f, f2, f3));
        } else {
            this.f22467i1.setScale(f, f, f2, f3);
            m2012LlLLL();
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ImageView.ScaleType m2015ill() {
        return this.f1345iIl1il;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m2018lliiI1(float f) {
        lIiI.IL1Iii(this.f1340L11, this.f1342LlIl, f);
        this.f1337IIiI = f;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        m2003I(this.f1344iI1iI.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: LIL.Ll1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f22468iI = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f1336I1L11L.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f1343LlLiLL = onLongClickListener;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public float m2020iILLl() {
        return this.f1342LlIl;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public Matrix m2021() {
        return this.f22469iIilII1;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final Matrix m2022LLlI1() {
        this.f22469iIilII1.set(this.f1352li11);
        this.f22469iIilII1.postConcat(this.f22467i1);
        return this.f22469iIilII1;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m20231() {
        iILLL1 iilll1 = this.f1339I;
        if (iilll1 != null) {
            iilll1.IL1Iii();
            this.f1339I = null;
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float m2024(Matrix matrix, int i) {
        matrix.getValues(this.f1341LIl);
        return this.f1341LIl[i];
    }

    public Ll1(ImageView imageView) {
        this.f1344iI1iI = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f22460I1 = 0.0f;
        this.f1338ILLIi = new LIL.ILil(imageView.getContext(), this.f22463LI11);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new ILil());
        this.f1336I1L11L = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new I1I());
    }

    public static /* synthetic */ InterfaceC1256il ILil(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static /* synthetic */ LIL.iILLL1 m1987ILl(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ IiL m1989IiL(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    public static /* synthetic */ LIL.lLi1LL Lil(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ ILL m1993lIiI(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static /* synthetic */ L11I m1997il(Ll1 ll1) {
        ll1.getClass();
        return null;
    }

    public RectF LL1IL() {
        m2017lIII();
        return m2006L111(m2022LLlI1());
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m2012LlLLL() {
        if (m2017lIII()) {
            m2001IIiI(m2022LLlI1());
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public void m2014ili11(ImageView.ScaleType scaleType) {
        if (lIiI.m2025IL(scaleType) && scaleType != this.f1345iIl1il) {
            this.f1345iIl1il = scaleType;
            m2010LlLiLL();
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final int m2016l1IIi1(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingStart()) - imageView.getPaddingEnd();
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final boolean m2017lIII() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF rectFM2006L111 = m2006L111(m2022LLlI1());
        if (rectFM2006L111 == null) {
            return false;
        }
        float fHeight = rectFM2006L111.height();
        float fWidth = rectFM2006L111.width();
        float fLlI = llI(this.f1344iI1iI);
        float f6 = 0.0f;
        if (fHeight <= fLlI && rectFM2006L111.top >= 0.0f) {
            int i = IL.f22474IL1Iii[this.f1345iIl1il.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f4 = (fLlI - fHeight) / 2.0f;
                    f5 = rectFM2006L111.top;
                } else {
                    f4 = fLlI - fHeight;
                    f5 = rectFM2006L111.top;
                }
                f = f4 - f5;
            } else {
                f = -rectFM2006L111.top;
            }
            this.f1346iILilI = 2;
        } else {
            float f7 = rectFM2006L111.top;
            if (f7 >= 0.0f) {
                this.f1346iILilI = 0;
                f = -f7;
            } else {
                float f8 = rectFM2006L111.bottom;
                if (f8 <= fLlI) {
                    this.f1346iILilI = 1;
                    f = fLlI - f8;
                } else {
                    this.f1346iILilI = -1;
                    f = 0.0f;
                }
            }
        }
        float fM2016l1IIi1 = m2016l1IIi1(this.f1344iI1iI);
        if (fWidth <= fM2016l1IIi1 && rectFM2006L111.left >= 0.0f) {
            int i2 = IL.f22474IL1Iii[this.f1345iIl1il.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f2 = (fM2016l1IIi1 - fWidth) / 2.0f;
                    f3 = rectFM2006L111.left;
                } else {
                    f2 = fM2016l1IIi1 - fWidth;
                    f3 = rectFM2006L111.left;
                }
                f6 = f2 - f3;
            } else {
                f6 = -rectFM2006L111.left;
            }
            this.f1347iiIIi11 = 2;
        } else {
            float f9 = rectFM2006L111.left;
            if (f9 >= 0.0f) {
                this.f1347iiIIi11 = 0;
                f6 = -f9;
            } else {
                float f10 = rectFM2006L111.right;
                if (f10 <= fM2016l1IIi1) {
                    f6 = fM2016l1IIi1 - f10;
                    this.f1347iiIIi11 = 1;
                } else {
                    this.f1347iiIIi11 = -1;
                }
            }
        }
        this.f22467i1.postTranslate(f6, f);
        return true;
    }

    public final int llI(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }
}
