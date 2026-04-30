package com.bytedance.adsdk.ugeno.Ofk;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax extends ViewGroup {
    private jK Ah;
    private int BPf;
    private EdgeEffect Bn;
    private float CJb;
    private boolean ChH;
    private int Cp;
    private final ArrayList<pFY> Czi;
    private Scroller Db;
    private int Dy;
    private int ED;
    private int HMo;
    private int HzY;
    private Parcelable Is;
    private int Kj;
    private int LQ;
    private VelocityTracker Lb;
    private int MW;
    private boolean OR;
    private final pFY Ofk;
    private int QLD;
    private ClassLoader Rct;
    private ArrayList<View> TXb;
    private float UF;
    private gq VsY;
    private boolean Wm;
    private float Xia;
    private int YM;
    private Drawable ZMn;
    com.bytedance.adsdk.ugeno.Ofk.pFY ax;
    private int bwT;
    private boolean cP;
    private float eo;
    private int fw;
    private int gb;
    int gq;
    private final Rect id;
    private int iwK;
    private boolean ixo;
    private int jnv;
    private List<gq> jtD;
    private cHk kf;
    private boolean lK;
    private boolean lw;
    private float nU;
    private int oD;
    private boolean pn;
    private int pst;
    private int rpe;
    private int sF;
    private List<Object> sNp;
    private gq tR;
    private EdgeEffect td;
    private float vA;
    private final Runnable wQM;
    private boolean we;
    private boolean xQf;
    static final int[] pFY = {R.attr.layout_gravity};
    private static final Comparator<pFY> jK = new Comparator<pFY>() { // from class: com.bytedance.adsdk.ugeno.Ofk.ax.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public int compare(pFY pfy, pFY pfy2) {
            return pfy.pFY - pfy2.pFY;
        }
    };
    private static final Interpolator cHk = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.Ofk.ax.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private static final Ofk FR = new Ofk();

    public static class Czi extends com.bytedance.adsdk.ugeno.Ofk.gb {
        public static final Parcelable.Creator<Czi> CREATOR = new Parcelable.ClassLoaderCreator<Czi>() { // from class: com.bytedance.adsdk.ugeno.Ofk.ax.Czi.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Czi createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new Czi(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Czi createFromParcel(Parcel parcel) {
                return new Czi(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Czi[] newArray(int i) {
                return new Czi[i];
            }
        };
        Parcelable ax;
        ClassLoader gq;
        int pFY;

        public Czi(Parcelable parcelable) {
            super(parcelable);
        }

        public Czi(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.pFY = parcel.readInt();
            this.ax = parcel.readParcelable(classLoader);
            this.gq = classLoader;
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.pFY + "}";
        }

        @Override // com.bytedance.adsdk.ugeno.Ofk.gb, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.pFY);
            parcel.writeParcelable(this.ax, i);
        }
    }

    public class cHk extends DataSetObserver {
        public cHk() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ax.this.pFY();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ax.this.pFY();
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface gb {
    }

    public interface gq {
        void Is(int i);

        void Rct(int i);

        void gb(int i, float f, int i2);
    }

    public interface jK {
        void gb(View view, float f);
    }

    public static class pFY {
        boolean ax;
        Object gb;
        float gq;
        float jK;
        int pFY;
    }

    private void LQ() {
        this.ixo = false;
        this.OR = false;
        VelocityTracker velocityTracker = this.Lb;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.Lb = null;
        }
    }

    private boolean Ofk() {
        this.iwK = -1;
        LQ();
        this.td.onRelease();
        this.Bn.onRelease();
        return this.td.isFinished() || this.Bn.isFinished();
    }

    private void cHk() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0194ax) getChildAt(i).getLayoutParams()).gb) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    private boolean gq(int i) {
        if (this.Czi.size() == 0) {
            if (this.ChH) {
                return false;
            }
            this.xQf = false;
            gb(0, 0.0f, 0);
            if (this.xQf) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        pFY pfyId = id();
        int clientWidth = getClientWidth();
        int i2 = this.YM;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = pfyId.pFY;
        float f2 = ((i / f) - pfyId.jK) / (pfyId.gq + (i2 / f));
        this.xQf = false;
        gb(i4, f2, (int) (i3 * f2));
        if (this.xQf) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private void jK(int i) {
        gq gqVar = this.VsY;
        if (gqVar != null) {
            gqVar.Is(i);
        }
        List<gq> list = this.jtD;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                gq gqVar2 = this.jtD.get(i2);
                if (gqVar2 != null) {
                    gqVar2.Is(i);
                }
            }
        }
        gq gqVar3 = this.tR;
        if (gqVar3 != null) {
            gqVar3.Is(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        pFY pfyGb;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (pfyGb = gb(childAt)) != null && pfyGb.pFY == this.gq) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    public void ax() {
        gb(this.gq);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.pn = true;
        if (this.Db.isFinished() || !this.Db.computeScrollOffset()) {
            gb(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.Db.getCurrX();
        int currY = this.Db.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!gq(currX)) {
                this.Db.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    public void gb() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.Db = new Scroller(context, cHk);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.MW = viewConfiguration.getScaledPagingTouchSlop();
        this.Dy = (int) (400.0f * f);
        this.HzY = viewConfiguration.getScaledMaximumFlingVelocity();
        this.td = new EdgeEffect(context);
        this.Bn = new EdgeEffect(context);
        this.jnv = (int) (25.0f * f);
        this.QLD = (int) (2.0f * f);
        this.pst = (int) (f * 16.0f);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C0194ax c0194ax;
        C0194ax c0194ax2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.oD = Math.min(measuredWidth / 10, this.pst);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c0194ax2 = (C0194ax) childAt.getLayoutParams()) != null && c0194ax2.gb) {
                int i6 = c0194ax2.pFY;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) c0194ax2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) c0194ax2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.ED = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.bwT = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.Wm = true;
        ax();
        this.Wm = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c0194ax = (C0194ax) childAt2.getLayoutParams()) == null || !c0194ax.gb)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0194ax.ax), 1073741824), this.bwT);
            }
        }
    }

    public void pFY(gq gqVar) {
        List<gq> list = this.jtD;
        if (list != null) {
            list.remove(gqVar);
        }
    }

    public void setCurrentItem(int i) {
        this.lK = false;
        gb(i, !this.ChH, false);
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.ZMn = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public static class Ofk implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C0194ax c0194ax = (C0194ax) view.getLayoutParams();
            C0194ax c0194ax2 = (C0194ax) view2.getLayoutParams();
            boolean z = c0194ax.gb;
            if (z != c0194ax2.gb) {
                if (z) {
                    return 1;
                }
                return -1;
            }
            return c0194ax.jK - c0194ax2.jK;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.Ofk.ax$ax, reason: collision with other inner class name */
    public static class C0194ax extends ViewGroup.LayoutParams {
        float ax;
        int cHk;
        public boolean gb;
        boolean gq;
        int jK;
        public int pFY;

        public C0194ax() {
            super(-1, -1);
            this.ax = 0.0f;
        }

        public C0194ax(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ax = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ax.pFY);
            this.pFY = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void Czi() {
        if (this.Cp != 0) {
            ArrayList<View> arrayList = this.TXb;
            if (arrayList == null) {
                this.TXb = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.TXb.add(getChildAt(i));
            }
            Collections.sort(this.TXb, FR);
        }
    }

    private static boolean ax(View view) {
        return view.getClass().getAnnotation(gb.class) != null;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.lw != z) {
            this.lw = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.ax == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.CJb)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.eo));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0194ax) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0194ax();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0194ax(getContext(), attributeSet);
    }

    public com.bytedance.adsdk.ugeno.Ofk.pFY getAdapter() {
        return this.ax;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.Cp == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0194ax) this.TXb.get(i2).getLayoutParams()).cHk;
    }

    public int getCurrentItem() {
        return this.gq;
    }

    public int getOffscreenPageLimit() {
        return this.rpe;
    }

    public int getPageMargin() {
        return this.YM;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.wQM);
        Scroller scroller = this.Db;
        if (scroller != null && !scroller.isFinished()) {
            this.Db.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        super.onDraw(canvas);
        if (this.YM <= 0 || this.ZMn == null || this.Czi.size() <= 0 || this.ax == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f2 = this.YM / width;
        int i3 = 0;
        pFY pfy = this.Czi.get(0);
        float f3 = pfy.jK;
        int size = this.Czi.size();
        int i4 = pfy.pFY;
        int i5 = this.Czi.get(size - 1).pFY;
        while (i4 < i5) {
            while (true) {
                i = pfy.pFY;
                if (i4 <= i || i3 >= size) {
                    break;
                }
                i3++;
                pfy = this.Czi.get(i3);
            }
            if (i4 == i) {
                float f4 = pfy.jK;
                float f5 = pfy.gq;
                f = (f4 + f5) * width;
                f3 = f4 + f5 + f2;
            } else {
                float fGb = this.ax.gb(i4);
                f = (f3 + fGb) * width;
                f3 += fGb + f2;
            }
            if (this.YM + f > scrollX) {
                i2 = scrollX;
                this.ZMn.setBounds(Math.round(f), this.fw, Math.round(this.YM + f), this.BPf);
                this.ZMn.draw(canvas);
            } else {
                i2 = scrollX;
            }
            if (f > i2 + r2) {
                return;
            }
            i4++;
            scrollX = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Ofk.ax.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Czi)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Czi czi = (Czi) parcelable;
        super.onRestoreInstanceState(czi.gb());
        if (this.ax != null) {
            gb(czi.pFY, false, true);
            return;
        }
        this.LQ = czi.pFY;
        this.Is = czi.ax;
        this.Rct = czi.gq;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.Ofk.pFY pfy;
        int iFindPointerIndex;
        if (this.we) {
            return true;
        }
        boolean zOfk = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pfy = this.ax) == null || pfy.gb() == 0) {
            return false;
        }
        if (this.Lb == null) {
            this.Lb = VelocityTracker.obtain();
        }
        this.Lb.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.Db.abortAnimation();
            this.lK = false;
            ax();
            float x = motionEvent.getX();
            this.UF = x;
            this.nU = x;
            float y = motionEvent.getY();
            this.Xia = y;
            this.vA = y;
            this.iwK = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex != -1) {
                            this.nU = motionEvent.getX(actionIndex);
                            this.iwK = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (action == 6) {
                        gb(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.iwK);
                        if (iFindPointerIndex2 != -1) {
                            this.nU = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.ixo) {
                    gb(this.gq, true, 0, false);
                    zOfk = Ofk();
                }
            } else if (!this.ixo) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.iwK);
                if (iFindPointerIndex3 == -1) {
                    zOfk = Ofk();
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x2 - this.nU);
                    float y2 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y2 - this.vA);
                    if (fAbs > this.MW && fAbs > fAbs2) {
                        this.ixo = true;
                        ax(true);
                        float f = this.UF;
                        this.nU = x2 - f > 0.0f ? f + this.MW : f - this.MW;
                        this.vA = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.ixo) {
                        zOfk = pFY(motionEvent.getX(iFindPointerIndex));
                    }
                }
            } else if (this.ixo && (iFindPointerIndex = motionEvent.findPointerIndex(this.iwK)) != -1) {
                zOfk = pFY(motionEvent.getX(iFindPointerIndex));
            }
        } else if (this.ixo) {
            VelocityTracker velocityTracker = this.Lb;
            velocityTracker.computeCurrentVelocity(1000, this.HzY);
            int xVelocity = (int) velocityTracker.getXVelocity(this.iwK);
            this.lK = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            pFY pfyId = id();
            float f2 = clientWidth;
            int i = pfyId.pFY;
            float f3 = ((scrollX / f2) - pfyId.jK) / (pfyId.gq + (this.YM / f2));
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.iwK);
            if (iFindPointerIndex4 != -1) {
                gb(gb(i, f3, xVelocity, (int) (motionEvent.getX(iFindPointerIndex4) - this.UF)), true, true, xVelocity);
                zOfk = Ofk();
            }
        }
        if (zOfk) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.Wm) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.Ofk.pFY pfy) {
        com.bytedance.adsdk.ugeno.Ofk.pFY pfy2 = this.ax;
        if (pfy2 != null) {
            pfy2.gb((DataSetObserver) null);
            for (int i = 0; i < this.Czi.size(); i++) {
                pFY pfy3 = this.Czi.get(i);
                this.ax.gb((ViewGroup) this, pfy3.pFY, pfy3.gb);
            }
            this.Czi.clear();
            cHk();
            this.gq = 0;
            scrollTo(0, 0);
        }
        this.ax = pfy;
        this.gb = 0;
        if (pfy != null) {
            if (this.kf == null) {
                this.kf = new cHk();
            }
            this.ax.gb((DataSetObserver) this.kf);
            this.lK = false;
            boolean z = this.ChH;
            this.ChH = true;
            this.gb = this.ax.gb();
            int i2 = this.LQ;
            if (i2 >= 0) {
                gb(i2, false, true);
                this.LQ = -1;
                this.Is = null;
                this.Rct = null;
            } else if (z) {
                requestLayout();
            } else {
                ax();
            }
        }
        List<Object> list = this.sNp;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.sNp.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.sNp.get(i3);
        }
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            i = 1;
        }
        if (i != this.rpe) {
            this.rpe = i;
            ax();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(gq gqVar) {
        this.VsY = gqVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.YM;
        this.YM = i;
        int width = getWidth();
        gb(width, width, i, i2);
        requestLayout();
    }

    public void setScrollState(int i) {
        if (this.Kj == i) {
            return;
        }
        this.Kj = i;
        if (this.Ah != null) {
            pFY(i != 0);
        }
        cHk(i);
    }

    public void setScroller(Scroller scroller) {
        this.Db = scroller;
    }

    public ax(Context context) {
        super(context);
        this.Czi = new ArrayList<>();
        this.Ofk = new pFY();
        this.id = new Rect();
        this.LQ = -1;
        this.Is = null;
        this.Rct = null;
        this.CJb = -3.4028235E38f;
        this.eo = Float.MAX_VALUE;
        this.rpe = 1;
        this.iwK = -1;
        this.ChH = true;
        this.cP = false;
        this.wQM = new Runnable() { // from class: com.bytedance.adsdk.ugeno.Ofk.ax.3
            @Override // java.lang.Runnable
            public void run() {
                ax.this.setScrollState(0);
                ax.this.ax();
            }
        };
        this.Kj = 0;
        gb();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private pFY id() {
        float scrollX;
        float f;
        int i;
        int clientWidth = getClientWidth();
        float f2 = 0.0f;
        if (clientWidth > 0) {
            scrollX = getScrollX() / clientWidth;
        } else {
            scrollX = 0.0f;
        }
        if (clientWidth > 0) {
            f = this.YM / clientWidth;
        } else {
            f = 0.0f;
        }
        int i2 = 0;
        boolean z = true;
        pFY pfy = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.Czi.size()) {
            pFY pfy2 = this.Czi.get(i2);
            if (!z && pfy2.pFY != (i = i3 + 1)) {
                pfy2 = this.Ofk;
                pfy2.jK = f2 + f3 + f;
                pfy2.pFY = i;
                pfy2.gq = this.ax.gb(i);
                i2--;
            }
            pFY pfy3 = pfy2;
            f2 = pfy3.jK;
            float f4 = pfy3.gq + f2 + f;
            if (!z && scrollX < f2) {
                break;
            }
            if (scrollX >= f4 && i2 != this.Czi.size() - 1) {
                int i4 = pfy3.pFY;
                float f5 = pfy3.gq;
                i2++;
                i3 = i4;
                f3 = f5;
                pfy = pfy3;
                z = false;
            } else {
                return pfy3;
            }
        }
        return pfy;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        pFY pfyGb;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (pfyGb = gb(childAt)) != null && pfyGb.pFY == this.gq) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0194ax c0194ax = (C0194ax) layoutParams;
        boolean zAx = c0194ax.gb | ax(view);
        c0194ax.gb = zAx;
        if (this.Wm) {
            if (!zAx) {
                c0194ax.gq = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !gb(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        pFY pfyGb;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (pfyGb = gb(childAt)) != null && pfyGb.pFY == this.gq && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.bytedance.adsdk.ugeno.Ofk.pFY pfy;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (pfy = this.ax) == null || pfy.gb() <= 1)) {
            this.td.finish();
            this.Bn.finish();
        } else {
            if (!this.td.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.CJb * width);
                this.td.setSize(height, width);
                zDraw = this.td.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.Bn.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.eo + 1.0f)) * width2);
                this.Bn.setSize(height2, width2);
                zDraw |= this.Bn.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.ZMn;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ChH = true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        float f;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.ixo) {
                    return true;
                }
                if (this.OR) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        gb(motionEvent);
                    }
                } else {
                    int i = this.iwK;
                    if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float f2 = x - this.nU;
                        float fAbs = Math.abs(f2);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float fAbs2 = Math.abs(y - this.Xia);
                        if (f2 != 0.0f && !gb(this.nU, f2) && gb(this, false, (int) f2, (int) x, (int) y)) {
                            this.nU = x;
                            this.vA = y;
                            this.OR = true;
                            return false;
                        }
                        int i2 = this.MW;
                        if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                            this.ixo = true;
                            ax(true);
                            setScrollState(1);
                            if (f2 > 0.0f) {
                                f = this.UF + this.MW;
                            } else {
                                f = this.UF - this.MW;
                            }
                            this.nU = f;
                            this.vA = y;
                            setScrollingCacheEnabled(true);
                        } else if (fAbs2 > i2) {
                            this.OR = true;
                        }
                        if (this.ixo && pFY(x)) {
                            postInvalidateOnAnimation();
                        }
                    }
                }
            } else {
                float x2 = motionEvent.getX();
                this.UF = x2;
                this.nU = x2;
                float y2 = motionEvent.getY();
                this.Xia = y2;
                this.vA = y2;
                this.iwK = motionEvent.getPointerId(0);
                this.OR = false;
                this.pn = true;
                this.Db.computeScrollOffset();
                if (this.Kj == 2 && Math.abs(this.Db.getFinalX() - this.Db.getCurrX()) > this.QLD) {
                    this.Db.abortAnimation();
                    this.lK = false;
                    ax();
                    this.ixo = true;
                    ax(true);
                    setScrollState(1);
                } else {
                    gb(false);
                    this.ixo = false;
                }
            }
            if (this.Lb == null) {
                this.Lb = VelocityTracker.obtain();
            }
            this.Lb.addMovement(motionEvent);
            return this.ixo;
        }
        Ofk();
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        pFY pfyGb;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (pfyGb = gb(childAt)) != null && pfyGb.pFY == this.gq && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Czi czi = new Czi(super.onSaveInstanceState());
        czi.pFY = this.gq;
        com.bytedance.adsdk.ugeno.Ofk.pFY pfy = this.ax;
        if (pfy != null) {
            czi.ax = pfy.pFY();
        }
        return czi;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.YM;
            gb(i, i3, i5, i5);
        }
    }

    public void pFY() {
        int iGb = this.ax.gb();
        this.gb = iGb;
        boolean z = this.Czi.size() < (this.rpe * 2) + 1 && this.Czi.size() < iGb;
        int iMax = this.gq;
        int i = 0;
        while (i < this.Czi.size()) {
            pFY pfy = this.Czi.get(i);
            int iGb2 = this.ax.gb(pfy.gb);
            if (iGb2 != -1) {
                if (iGb2 == -2) {
                    this.Czi.remove(i);
                    i--;
                    this.ax.gb((ViewGroup) this, pfy.pFY, pfy.gb);
                    int i2 = this.gq;
                    if (i2 == pfy.pFY) {
                        iMax = Math.max(0, Math.min(i2, iGb - 1));
                    }
                } else {
                    int i3 = pfy.pFY;
                    if (i3 != iGb2) {
                        if (i3 == this.gq) {
                            iMax = iGb2;
                        }
                        pfy.pFY = iGb2;
                    }
                }
                z = true;
            }
            i++;
        }
        Collections.sort(this.Czi, jK);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C0194ax c0194ax = (C0194ax) getChildAt(i4).getLayoutParams();
                if (!c0194ax.gb) {
                    c0194ax.ax = 0.0f;
                }
            }
            gb(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.ZMn) {
            return false;
        }
        return true;
    }

    private void ax(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    private void cHk(int i) {
        gq gqVar = this.VsY;
        if (gqVar != null) {
            gqVar.Rct(i);
        }
        List<gq> list = this.jtD;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                gq gqVar2 = this.jtD.get(i2);
                if (gqVar2 != null) {
                    gqVar2.Rct(i);
                }
            }
        }
        gq gqVar3 = this.tR;
        if (gqVar3 != null) {
            gqVar3.Rct(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ax(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L9
        L7:
            r0 = r1
            goto L48
        L9:
            if (r0 == 0) goto L48
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r4) goto L16
            goto L48
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L2f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L7
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L2f
        L48:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto L93
            if (r1 == r0) goto L93
            if (r5 != r3) goto L78
            android.graphics.Rect r2 = r4.id
            android.graphics.Rect r2 = r4.gb(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.id
            android.graphics.Rect r3 = r4.gb(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L73
            if (r2 < r3) goto L73
            boolean r0 = r4.gq()
            goto Laa
        L73:
            boolean r0 = r1.requestFocus()
            goto Laa
        L78:
            if (r5 != r2) goto L9f
            android.graphics.Rect r2 = r4.id
            android.graphics.Rect r2 = r4.gb(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.id
            android.graphics.Rect r3 = r4.gb(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L8e
            if (r2 <= r3) goto La1
        L8e:
            boolean r0 = r1.requestFocus()
            goto Laa
        L93:
            if (r5 == r3) goto La6
            r0 = 1
            if (r5 != r0) goto L99
            goto La6
        L99:
            if (r5 == r2) goto La1
            r0 = 2
            if (r5 != r0) goto L9f
            goto La1
        L9f:
            r0 = 0
            goto Laa
        La1:
            boolean r0 = r4.jK()
            goto Laa
        La6:
            boolean r0 = r4.gq()
        Laa:
            if (r0 == 0) goto Lb3
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        Lb3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Ofk.ax.ax(int):boolean");
    }

    public boolean jK() {
        com.bytedance.adsdk.ugeno.Ofk.pFY pfy = this.ax;
        if (pfy == null || this.gq >= pfy.gb() - 1) {
            return false;
        }
        gb(this.gq + 1, true);
        return true;
    }

    public void gb(int i, boolean z) {
        this.lK = false;
        gb(i, z, false);
    }

    public boolean gq() {
        int i = this.gq;
        if (i <= 0) {
            return false;
        }
        gb(i - 1, true);
        return true;
    }

    public void gb(int i, boolean z, boolean z2) {
        gb(i, z, z2, 0);
    }

    public void gb(int i, boolean z, boolean z2, int i2) {
        com.bytedance.adsdk.ugeno.Ofk.pFY pfy = this.ax;
        if (pfy != null && pfy.gb() > 0) {
            if (!z2 && this.gq == i && this.Czi.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.ax.gb()) {
                i = this.ax.gb() - 1;
            }
            int i3 = this.rpe;
            int i4 = this.gq;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.Czi.size(); i5++) {
                    this.Czi.get(i5).ax = true;
                }
            }
            boolean z3 = this.gq != i;
            if (this.ChH) {
                this.gq = i;
                if (z3) {
                    jK(i);
                }
                requestLayout();
                return;
            }
            gb(i);
            gb(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public pFY pFY(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return gb(view);
            }
        }
    }

    public pFY pFY(int i) {
        for (int i2 = 0; i2 < this.Czi.size(); i2++) {
            pFY pfy = this.Czi.get(i2);
            if (pfy.pFY == i) {
                return pfy;
            }
        }
        return null;
    }

    private void pFY(int i, float f, int i2) {
        gq gqVar = this.VsY;
        if (gqVar != null) {
            gqVar.gb(i, f, i2);
        }
        List<gq> list = this.jtD;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                gq gqVar2 = this.jtD.get(i3);
                if (gqVar2 != null) {
                    gqVar2.gb(i, f, i2);
                }
            }
        }
        gq gqVar3 = this.tR;
        if (gqVar3 != null) {
            gqVar3.gb(i, f, i2);
        }
    }

    private void gb(int i, boolean z, int i2, boolean z2) {
        pFY pFY2 = pFY(i);
        int clientWidth = pFY2 != null ? (int) (getClientWidth() * Math.max(this.CJb, Math.min(pFY2.jK, this.eo))) : 0;
        if (z) {
            gb(clientWidth, 0, i2);
            if (z2) {
                jK(i);
                return;
            }
            return;
        }
        if (z2) {
            jK(i);
        }
        gb(false);
        scrollTo(clientWidth, 0);
        gq(clientWidth);
    }

    private void pFY(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.sF : 0, null);
        }
    }

    private boolean pFY(float f) {
        boolean z;
        boolean z2;
        float f2 = this.nU - f;
        this.nU = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.CJb * clientWidth;
        float f4 = this.eo * clientWidth;
        boolean z3 = false;
        pFY pfy = this.Czi.get(0);
        ArrayList<pFY> arrayList = this.Czi;
        pFY pfy2 = arrayList.get(arrayList.size() - 1);
        if (pfy.pFY != 0) {
            f3 = pfy.jK * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (pfy2.pFY != this.ax.gb() - 1) {
            f4 = pfy2.jK * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.td.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.Bn.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.nU += scrollX - i;
        scrollTo(i, getScrollY());
        gq(i);
        return z3;
    }

    public void gb(gq gqVar) {
        if (this.jtD == null) {
            this.jtD = new ArrayList();
        }
        this.jtD.add(gqVar);
    }

    public void gb(boolean z, jK jKVar) {
        gb(z, jKVar, 2);
    }

    public void gb(boolean z, jK jKVar, int i) {
        boolean z2 = jKVar != null;
        boolean z3 = z2 != (this.Ah != null);
        this.Ah = jKVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.Cp = z ? 2 : 1;
            this.sF = i;
        } else {
            this.Cp = 0;
        }
        if (z3) {
            ax();
        }
    }

    public float gb(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public void gb(int i, int i2, int i3) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.Db;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.pn ? this.Db.getCurrX() : this.Db.getStartX();
            this.Db.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            gb(false);
            ax();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fGb = f2 + (gb(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fGb / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i5) / ((f * this.ax.gb(this.gq)) + this.YM)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.pn = false;
        this.Db.startScroll(i4, scrollY, i5, i6, iMin);
        postInvalidateOnAnimation();
    }

    public pFY gb(int i, int i2) {
        pFY pfy = new pFY();
        pfy.pFY = i;
        pfy.gb = this.ax.gb((ViewGroup) this, i);
        pfy.gq = this.ax.gb(i);
        if (i2 >= 0 && i2 < this.Czi.size()) {
            this.Czi.add(i2, pfy);
            return pfy;
        }
        this.Czi.add(pfy);
        return pfy;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c6 A[PHI: r7 r10 r15
  0x00c6: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:63:0x00ea, B:60:0x00d4, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:63:0x00ea, B:60:0x00d4, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:63:0x00ea, B:60:0x00d4, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(int r18) {
        /*
            Method dump skipped, instruction units count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Ofk.ax.gb(int):void");
    }

    private void gb(pFY pfy, int i, pFY pfy2) {
        int i2;
        int i3;
        pFY pfy3;
        pFY pfy4;
        int iGb = this.ax.gb();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.YM / clientWidth : 0.0f;
        if (pfy2 != null) {
            int i4 = pfy2.pFY;
            int i5 = pfy.pFY;
            if (i4 < i5) {
                float fGb = pfy2.jK + pfy2.gq + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= pfy.pFY && i7 < this.Czi.size()) {
                    pFY pfy5 = this.Czi.get(i7);
                    while (true) {
                        pfy4 = pfy5;
                        if (i6 <= pfy4.pFY || i7 >= this.Czi.size() - 1) {
                            break;
                        }
                        i7++;
                        pfy5 = this.Czi.get(i7);
                    }
                    while (i6 < pfy4.pFY) {
                        fGb += this.ax.gb(i6) + f;
                        i6++;
                    }
                    pfy4.jK = fGb;
                    fGb += pfy4.gq + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.Czi.size() - 1;
                float fGb2 = pfy2.jK;
                while (true) {
                    i4--;
                    if (i4 < pfy.pFY || size < 0) {
                        break;
                    }
                    pFY pfy6 = this.Czi.get(size);
                    while (true) {
                        pfy3 = pfy6;
                        if (i4 >= pfy3.pFY || size <= 0) {
                            break;
                        }
                        size--;
                        pfy6 = this.Czi.get(size);
                    }
                    while (i4 > pfy3.pFY) {
                        fGb2 -= this.ax.gb(i4) + f;
                        i4--;
                    }
                    fGb2 -= pfy3.gq + f;
                    pfy3.jK = fGb2;
                }
            }
        }
        int size2 = this.Czi.size();
        float fGb3 = pfy.jK;
        int i8 = pfy.pFY;
        int i9 = i8 - 1;
        this.CJb = i8 == 0 ? fGb3 : -3.4028235E38f;
        int i10 = iGb - 1;
        this.eo = i8 == i10 ? (pfy.gq + fGb3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            pFY pfy7 = this.Czi.get(i11);
            while (true) {
                i3 = pfy7.pFY;
                if (i9 <= i3) {
                    break;
                }
                fGb3 -= this.ax.gb(i9) + f;
                i9--;
            }
            fGb3 -= pfy7.gq + f;
            pfy7.jK = fGb3;
            if (i3 == 0) {
                this.CJb = fGb3;
            }
            i11--;
            i9--;
        }
        float fGb4 = pfy.jK + pfy.gq + f;
        int i12 = pfy.pFY + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            pFY pfy8 = this.Czi.get(i13);
            while (true) {
                i2 = pfy8.pFY;
                if (i12 >= i2) {
                    break;
                }
                fGb4 += this.ax.gb(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.eo = (pfy8.gq + fGb4) - 1.0f;
            }
            pfy8.jK = fGb4;
            fGb4 += pfy8.gq + f;
            i13++;
            i12++;
        }
        this.cP = false;
    }

    public pFY gb(View view) {
        for (int i = 0; i < this.Czi.size(); i++) {
            pFY pfy = this.Czi.get(i);
            if (this.ax.gb(view, pfy.gb)) {
                return pfy;
            }
        }
        return null;
    }

    private void gb(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.Czi.isEmpty()) {
            if (!this.Db.isFinished()) {
                this.Db.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        pFY pFY2 = pFY(this.gq);
        int iMin = (int) ((pFY2 != null ? Math.min(pFY2.jK, this.eo) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            gb(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.HMo
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.bytedance.adsdk.ugeno.Ofk.ax$ax r9 = (com.bytedance.adsdk.ugeno.Ofk.ax.C0194ax) r9
            boolean r10 = r9.gb
            if (r10 == 0) goto L68
            int r9 = r9.pFY
            r9 = r9 & 7
            if (r9 == r2) goto L4f
            r10 = 3
            if (r9 == r10) goto L49
            r10 = 5
            if (r9 == r10) goto L39
            r9 = r3
            goto L5c
        L39:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L45:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L5c
        L49:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5c
        L4f:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L45
        L5c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L67
            r8.offsetLeftAndRight(r3)
        L67:
            r3 = r9
        L68:
            int r7 = r7 + 1
            goto L1b
        L6b:
            r12.pFY(r13, r14, r15)
            com.bytedance.adsdk.ugeno.Ofk.ax$jK r13 = r12.Ah
            if (r13 == 0) goto L9e
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L7a:
            if (r1 >= r14) goto L9e
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.bytedance.adsdk.ugeno.Ofk.ax$ax r0 = (com.bytedance.adsdk.ugeno.Ofk.ax.C0194ax) r0
            boolean r0 = r0.gb
            if (r0 != 0) goto L9b
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            com.bytedance.adsdk.ugeno.Ofk.ax$jK r3 = r12.Ah
            r3.gb(r15, r0)
        L9b:
            int r1 = r1 + 1
            goto L7a
        L9e:
            r12.xQf = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Ofk.ax.gb(int, float, int):void");
    }

    private void gb(boolean z) {
        boolean z2 = this.Kj == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.Db.isFinished()) {
                this.Db.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.Db.getCurrX();
                int currY = this.Db.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        gq(currX);
                    }
                }
            }
        }
        this.lK = false;
        for (int i = 0; i < this.Czi.size(); i++) {
            pFY pfy = this.Czi.get(i);
            if (pfy.ax) {
                pfy.ax = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                postOnAnimation(this.wQM);
            } else {
                this.wQM.run();
            }
        }
    }

    private boolean gb(float f, float f2) {
        if (f >= this.oD || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.oD)) && f2 < 0.0f;
        }
        return true;
    }

    private int gb(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.jnv || Math.abs(i2) <= this.Dy) {
            i += (int) (f + (i >= this.gq ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.Czi.size() <= 0) {
            return i;
        }
        return Math.max(this.Czi.get(0).pFY, Math.min(i, this.Czi.get(r4.size() - 1).pFY));
    }

    private void gb(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.iwK) {
            int i = actionIndex == 0 ? 1 : 0;
            this.nU = motionEvent.getX(i);
            this.iwK = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.Lb;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean gb(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && gb(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public boolean gb(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            if (keyEvent.hasModifiers(2)) {
                return gq();
            }
            return ax(17);
        }
        if (keyCode == 22) {
            if (keyEvent.hasModifiers(2)) {
                return jK();
            }
            return ax(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return ax(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return ax(1);
        }
        return false;
    }

    private Rect gb(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
